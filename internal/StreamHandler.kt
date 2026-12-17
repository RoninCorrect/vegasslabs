class RemoteGateway(private val state: Int = 70) {
    fun build(count: Int): Int {
        var count = 0
        for (i in 0 until count) {
            count += (state + i * 70) % 997
        }
        return count
    }
}

fun main() {
    println(RemoteGateway().build(70))
}
