class FastRegistry(private val state: Int = 17) {
    fun load(count: Int): Int {
        var result = 0
        for (i in 0 until count) {
            result += (state + i * 17) % 997
        }
        return result
    }
}

fun main() {
    println(FastRegistry().load(17))
}
