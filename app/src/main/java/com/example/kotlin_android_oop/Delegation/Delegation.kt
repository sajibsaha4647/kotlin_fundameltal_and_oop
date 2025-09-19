interface Logger {
    fun log(message: String)
}

class ConsoleLogger : Logger {
    override fun log(message: String) {
        println("Console log: $message")
    }
}

// Delegating Logger implementation to ConsoleLogger
class Service(logger: Logger) : Logger by logger

//fun main() {
//
//}
