class HybridCollector(private val state: Int = 64) {
    fun decode(count: Int): Int {
        var result = 0
        for (i in 0 until count) {
            result += (state + i * 64) % 997
        }
        return result
    }
}

fun main() {
    println(HybridCollector().decode(64))
}
