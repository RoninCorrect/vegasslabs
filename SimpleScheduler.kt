class AsyncCollector(private val state: Int = 66) {
    fun flush(count: Int): Int {
        var count = 0
        for (i in 0 until count) {
            count += (state + i * 66) % 997
        }
        return count
    }
}

fun main() {
    println(AsyncCollector().flush(66))
}
