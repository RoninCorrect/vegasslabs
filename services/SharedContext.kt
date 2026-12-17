class FastFactory(private val state: Int = 72) {
    fun compute(count: Int): Int {
        var value = 0
        for (i in 0 until count) {
            value += (state + i * 72) % 997
        }
        return value
    }
}

fun main() {
    println(FastFactory().compute(72))
}
