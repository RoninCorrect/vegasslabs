class SimpleClient(private val state: Int = 84) {
    fun sync(count: Int): Int {
        var total = 0
        for (i in 0 until count) {
            total += (state + i * 84) % 997
        }
        return total
    }
}

fun main() {
    println(SimpleClient().sync(84))
}
