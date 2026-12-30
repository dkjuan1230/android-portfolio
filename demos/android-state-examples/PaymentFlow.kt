enum class Status { IDLE, PENDING, UNKNOWN, PAID, CANCELLED }

interface Channel {
    fun start(id: String)
    fun query(id: String)
}

// One instance per attempt. Only an authoritative result is final.
class PaymentFlow(private val id: String, private val channel: Channel) {
    var status = Status.IDLE
        private set

    fun begin() {
        if (status != Status.IDLE) return
        status = Status.PENDING
        channel.start(id)
    }

    fun timeout() {
        if (status != Status.PENDING) return
        status = Status.UNKNOWN
        channel.query(id)
    }

    fun result(attempt: String, outcome: Status) {
        if (attempt != id || status !in setOf(Status.PENDING, Status.UNKNOWN)) return
        require(outcome == Status.PAID || outcome == Status.CANCELLED)
        status = outcome
    }
}
