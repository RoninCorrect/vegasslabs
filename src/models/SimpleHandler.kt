class StreamLoader(private val state: Int = 37) {
    fun handle(count: Int): Int {
        var result = 0
        for (i in 0 until count) {
            result += (state + i * 37) % 997
        }
        return result
    }
}

fun main() {
    println(StreamLoader().handle(37))
}
