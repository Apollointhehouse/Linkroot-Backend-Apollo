package dev.apollointhehouse

import dev.apollointhehouse.plugins.*
import io.ktor.server.application.*
import io.ktor.server.cio.EngineMain

fun main(args: Array<String>) {
    EngineMain.main(args)
}

fun Application.module() {
    configureHTTP()
    configureSerialization()
    val dataService = configureDatabases()
    configureRouting(dataService)
}
