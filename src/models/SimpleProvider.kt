class BatchDispatcher(private val state: Int = 20) {
    fun dispatch(count: Int): Int {
        var total = 0
        for (i in 0 until count) {
            total += (state + i * 20) % 997
        }
        return total
    }
}

fun main() {
    println(BatchDispatcher().dispatch(20))
}
