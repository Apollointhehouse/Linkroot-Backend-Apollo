package dev.apollointhehouse.plugins

import dev.apollointhehouse.database.DataService
import dev.apollointhehouse.database.MockDataService
import io.ktor.server.application.*
import org.jetbrains.exposed.sql.*

fun Application.configureDatabases(): DataService {
//    val url = environment.config.propertyOrNull("postgres.url")?.getString()
////        ?: System.getProperty("POSTGRES_URL")
//        ?: System.getenv("POSTGRES_URL")
//        ?: "jdbc:postgresql://localhost/linkroot"
//    val user = environment.config.propertyOrNull("postgres.user")?.getString()
////        ?: System.getProperty("POSTGRES_USER")
//        ?: System.getenv("POSTGRES_USER")
//        ?: "admin"
//    val password = environment.config.propertyOrNull("postgres.password")?.getString()
////        ?: System.getProperty("POSTGRES_PASSWORD")
//        ?: System.getenv("POSTGRES_PASSWORD")
//        ?: "admin"
//
//    val database = Database.connect(
//        url = url,
//        user = user,
//        password = password,
//        driver = if (url.startsWith("jdbc:h2:")) "org.h2.Driver" else "org.postgresql.Driver",
//    )

    return MockDataService()
}
