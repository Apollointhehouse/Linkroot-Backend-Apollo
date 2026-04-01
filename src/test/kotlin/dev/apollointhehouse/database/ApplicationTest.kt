package dev.apollointhehouse.dev.apollointhehouse.database

import io.ktor.client.request.get
import io.ktor.client.request.header
import io.ktor.client.request.post
import io.ktor.client.request.setBody
import io.ktor.client.statement.bodyAsText
import io.ktor.http.ContentType
import io.ktor.http.HttpHeaders
import io.ktor.http.HttpStatusCode
import io.ktor.server.testing.ApplicationTestBuilder
import io.ktor.server.testing.testApplication
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertTrue

class ApplicationTest {

    private fun testApp(block: suspend ApplicationTestBuilder.() -> Unit) = testApplication {
        block()
    }

    @Test
    fun testRoot() = testApp {
        client.get("/").apply {
            assertEquals(HttpStatusCode.OK, status)
            assertEquals("Hello World!", bodyAsText())
        }
    }

    @Test
    fun testAds() = testApp {
        client.get("/api/user/testuser/ads").apply {
            assertEquals(HttpStatusCode.OK, status)
            val body = bodyAsText()
            // MockDataService has: alice, bob, charlie
            assertTrue(body.contains("alice") || body.contains("bob") || body.contains("charlie") || body.contains("testuser"))
        }
    }

    @Test
    fun testRatings() = testApp {
        client.post("/api/user/alice/ratings") {
            header(HttpHeaders.ContentType, ContentType.Application.Json)
            setBody("{\"username\":\"alice\",\"rating\":5.0}")
        }.apply {
            assertEquals(HttpStatusCode.OK, status)
        }

        client.get("/api/user/alice/ratings").apply {
            assertEquals(HttpStatusCode.OK, status)
            assertEquals("5.0", bodyAsText())
        }
    }

    @Test
    fun testComments() = testApp {
        client.post("/api/user/alice/comments") {
            header(HttpHeaders.ContentType, ContentType.Application.Json)
            setBody("{\"author\":1,\"targetUsername\":\"alice\",\"comment\":\"Hello\"}")
        }.apply {
            assertEquals(HttpStatusCode.OK, status)
        }

        client.get("/api/user/alice/comments").apply {
            assertEquals(HttpStatusCode.OK, status)
            val body = bodyAsText()
            assertTrue(body.contains("Hello"))
        }
    }
}