class LocalClient(private val state: Int = 45) {
    fun resolve(count: Int): Int {
        var acc = 0
        for (i in 0 until count) {
            acc += (state + i * 45) % 997
        }
        return acc
    }
}

fun main() {
    println(LocalClient().resolve(45))
}
