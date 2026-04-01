package dev.apollointhehouse.database

import kotlinx.coroutines.runBlocking
import org.jetbrains.exposed.sql.Database
import kotlin.test.*

class DataServiceTest {
//    private lateinit var database: Database
    private lateinit var dataService: DataService

    @BeforeTest
    fun setup() {
//        database = Database.connect("jdbc:h2:mem:test;DB_CLOSE_DELAY=-1;", "org.h2.Driver")
//        dataService = MockDataService()
//
//        // Ensure tables are created
//        transaction(database) {
//            SchemaUtils.create(UserTable, RatingStatsTable, CommentsTable)
//
//            // Seed some data for tests
//            UserTable.insert {
//                it[userId] = 0
//                it[ratings] = 0
//            }
//            UserTable.insert {
//                it[userId] = 1
//                it[ratings] = 4
//            }
//        }
    }

    @AfterTest
    fun cleanup() {
//        transaction(database) {
//            SchemaUtils.drop(UserTable, RatingStatsTable, CommentsTable)
//        }
    }

    @Test
    fun testGetRandomUser() = runBlocking {
        val user = dataService.getRandomUser()
        assertNotNull(user)
        assertTrue(user == 0 || user == 1)
    }

    @Test
    fun testAddAndGetRatings() = runBlocking {
        dataService.addRating(0, 5)
        dataService.addRating(1, 3)
        
        val averageRating = dataService.getUserRatings(0)
        assertEquals(5, averageRating)
    }

    @Test
    fun testAddRatingForNonExistentUser(): Unit = runBlocking {
        assertFailsWith<IllegalArgumentException> {
            dataService.addRating(67, 5)
        }
    }

    @Test
    fun testAddAndGetComments() = runBlocking {
        val authorId = 123
        dataService.addComment(authorId, 0, "Nice profile!")
        
        val comments = dataService.getUserComments(0)
        assertEquals(1, comments.size)
        assertEquals("Nice profile!", comments[0].comment)
        assertEquals(authorId, comments[0].authorId)
        assertEquals(0, comments[0].targetId)
    }

    @Test
    fun testAddCommentForNonExistentUser(): Unit = runBlocking {
        assertFailsWith<IllegalArgumentException> {
            dataService.addComment(1, 67, "Hello")
        }
    }
}
