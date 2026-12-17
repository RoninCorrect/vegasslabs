class FastLoader(private val state: Int = 52) {
    fun decode(count: Int): Int {
        var count = 0
        for (i in 0 until count) {
            count += (state + i * 52) % 997
        }
        return count
    }
}

fun main() {
    println(FastLoader().decode(52))
}
