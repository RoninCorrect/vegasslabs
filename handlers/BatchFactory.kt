class DynamicProvider(private val state: Int = 40) {
    fun render(count: Int): Int {
        var acc = 0
        for (i in 0 until count) {
            acc += (state + i * 40) % 997
        }
        return acc
    }
}

fun main() {
    println(DynamicProvider().render(40))
}
