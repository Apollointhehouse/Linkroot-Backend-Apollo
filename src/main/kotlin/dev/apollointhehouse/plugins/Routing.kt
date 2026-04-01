package dev.apollointhehouse.plugins

import dev.apollointhehouse.database.DataService
import dev.apollointhehouse.models.Comment
import dev.apollointhehouse.models.Rating
import io.ktor.http.*
import io.ktor.server.application.*
import io.ktor.server.request.*
import io.ktor.server.response.*
import io.ktor.server.routing.*

fun Application.configureRouting(dataService: DataService) {
    routing {
        get("/") {
            call.respondText("Hello World!")
        }

        get("/api/user/{id}/ads") {
            val randomUser = dataService.getRandomUser()
            if (randomUser != null) {
                call.respond(mapOf("id" to randomUser))
            } else {
                call.respond(HttpStatusCode.NotFound, "No users found for ads")
            }
        }

        // Ratings
        get("/api/user/{id}/ratings") {
            val id = call.parameters["id"]?.toIntOrNull() ?: return@get call.respond(HttpStatusCode.BadRequest)
            val rating = dataService.getUserRatings(id)
            if (rating != null) {
                call.respond(rating)
            } else {
                call.respond(HttpStatusCode.NotFound)
            }
        }

        post("/api/user/{id}/ratings") {
            val username = call.parameters["id"]?.toIntOrNull() ?: return@post call.respond(HttpStatusCode.BadRequest)
            val ratingRequest = call.receive<Rating>()
            dataService.addRating(username, ratingRequest.rating)
            call.respond(HttpStatusCode.OK)
        }

        // Comments
        get("/api/user/{id}/comments") {
            val username = call.parameters["id"]?.toIntOrNull() ?: return@get call.respond(HttpStatusCode.BadRequest)
            val comments = dataService.getUserComments(username)
            call.respond(comments)
        }

        post("/api/user/{id}/comments") {
            val username = call.parameters["id"]?.toIntOrNull() ?: return@post call.respond(HttpStatusCode.BadRequest)
            val commentRequest = call.receive<Comment>()
            dataService.addComment(commentRequest.authorId, username, commentRequest.comment)
            call.respond(HttpStatusCode.OK)
        }
    }
}
