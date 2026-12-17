class AtomicBuffer(private val state: Int = 53) {
    fun encode(count: Int): Int {
        var value = 0
        for (i in 0 until count) {
            value += (state + i * 53) % 997
        }
        return value
    }
}

fun main() {
    println(AtomicBuffer().encode(53))
}
