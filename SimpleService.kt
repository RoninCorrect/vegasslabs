class SimpleManager(private val state: Int = 50) {
    fun fetch(count: Int): Int {
        var count = 0
        for (i in 0 until count) {
            count += (state + i * 50) % 997
        }
        return count
    }
}

fun main() {
    println(SimpleManager().fetch(50))
}
