private fun deviceChecks() {
    val client = DeviceSync()
    val server = FakeReceiver()
    val first = Reading("demo", 1, 42)
    val bluetooth = Link { first }
    val wifi = Link { first.copy() }
    client.collect(bluetooth)
    client.sendNext { server.receive(it, replyDelivered = false) }
    check(client.queued == 1 && server.records == listOf(first))
    client.collect(Link { null }) // disconnected
    client.collect(wifi)
    client.collect(Link { first.copy(sequence = 2) })
    check(client.queued == 2)
    repeat(2) { client.sendNext { server.receive(it) } }
    client.collect(wifi) // replay after local removal
    client.sendNext { server.receive(it) }
    check(client.queued == 0 && server.records == listOf(first, first.copy(sequence = 2)))
    println("Device: 2 samples stored, 0 pending")
}

private fun vehicleChecks() {
    for (model in Model.values()) {
        val settings = VehicleSettings(model)
        check(settings.canSavePreset() == (model == Model.MEMORY))
        val old = settings.request(20)
        settings.disconnect()
        check(settings.screen == Snapshot(50, false))
        val fresh = settings.request(80)
        settings.confirmed(old.id, old.brightness)
        check(settings.screen == Snapshot(50, true))
        settings.confirmed(fresh.id, fresh.brightness)
        settings.confirmed(old.id, old.brightness)
        val restoredView = settings.screen
        check(restoredView == Snapshot(80, false))
    }
    println("Vehicle: both models retain 80 after a stale reply")
}

private fun paymentChecks() {
    val calls = mutableListOf<String>()
    val fake = object : Channel {
        override fun start(id: String) { calls.add("start $id") }
        override fun query(id: String) { calls.add("query $id") }
    }
    val flow = PaymentFlow("A", fake)
    repeat(2) { flow.begin(); flow.timeout() }
    flow.result("B", Status.PAID)
    check(flow.status == Status.UNKNOWN)
    check(calls == listOf("start A", "query A"))
    flow.result("A", Status.PAID)
    flow.result("A", Status.PAID)
    flow.result("A", Status.CANCELLED)
    check(flow.status == Status.PAID)
    val other = PaymentFlow("B", fake)
    other.begin()
    other.result("B", Status.CANCELLED)
    other.timeout()
    check(other.status == Status.CANCELLED && calls.size == 3)
    println("Payment: A paid after query, B cancelled")
}

fun main() {
    deviceChecks()
    vehicleChecks()
    paymentChecks()
}
