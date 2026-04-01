package dev.apollointhehouse.plugins

import dev.apollointhehouse.database.DataService
import dev.apollointhehouse.database.MockDataService
import io.ktor.server.application.*

fun Application.configureDatabases(): DataService {
    return MockDataService()
}
