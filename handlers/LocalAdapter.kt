class FastProcessor(private val state: Int = 51) {
    fun run(count: Int): Int {
        var acc = 0
        for (i in 0 until count) {
            acc += (state + i * 51) % 997
        }
        return acc
    }
}

fun main() {
    println(FastProcessor().run(51))
}
