// Keep this model across view recreation. Serialize events on one thread.
data class Command(val id: Long, val brightness: Int)
enum class Model { BASIC, MEMORY }
data class Snapshot(val brightness: Int, val waiting: Boolean)

class VehicleSettings(private val model: Model) {
    private var generation = 0L
    private var active: Long? = null
    var screen = Snapshot(50, false)
        private set

    fun request(brightness: Int): Command {
        require(brightness in 0..100)
        active = ++generation
        screen = screen.copy(waiting = true)
        return Command(generation, brightness)
    }

    fun disconnect() {
        active = null
        screen = screen.copy(waiting = false)
    }

    fun confirmed(requestId: Long, actual: Int) {
        if (active != requestId) return
        require(actual in 0..100)
        active = null
        screen = Snapshot(actual, false)
    }

    fun canSavePreset() = model == Model.MEMORY
}
