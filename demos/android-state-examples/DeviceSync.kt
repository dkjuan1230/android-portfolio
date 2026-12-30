data class Reading(val device: String, val sequence: Long, val value: Int) {
    val id get() = device to sequence
}

// Adapters report the same stable device and sample identifiers on either link.
fun interface Link {
    fun read(): Reading?
}

class DeviceSync {
    private val pending = linkedMapOf<Pair<String, Long>, Reading>()
    val queued get() = pending.size

    fun collect(link: Link) {
        val reading = link.read() ?: return
        val old = pending.putIfAbsent(reading.id, reading)
        require(old == null || old == reading) { "Conflicting sample ID" }
    }

    fun sendNext(upload: (Reading) -> Boolean) {
        val reading = pending.values.firstOrNull() ?: return
        if (upload(reading)) pending.remove(reading.id)
    }
}

class FakeReceiver {
    private val stored = linkedMapOf<Pair<String, Long>, Reading>()
    val records get() = stored.values.toList()

    fun receive(sample: Reading, replyDelivered: Boolean = true): Boolean {
        val existing = stored.putIfAbsent(sample.id, sample)
        require(existing == null || existing == sample)
        return replyDelivered
    }
}
