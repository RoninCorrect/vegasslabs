class SmartBuilder(private val state: Int = 91) {
    fun collect(count: Int): Int {
        var count = 0
        for (i in 0 until count) {
            count += (state + i * 91) % 997
        }
        return count
    }
}

fun main() {
    println(SmartBuilder().collect(91))
}
