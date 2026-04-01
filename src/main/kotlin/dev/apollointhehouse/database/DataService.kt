package dev.apollointhehouse.database

import dev.apollointhehouse.models.Comment
import org.jetbrains.exposed.sql.*

// Tables based on issue description
//object UserTable : Table("users") {
//    val userId = integer("user_id").autoIncrement()
//    val ratings = foreignKey(RatingStatsTable)
//
//    override val primaryKey = PrimaryKey(userId)
//}
//
//object RatingStatsTable : Table("rating_stats") {
//    val userId = reference("user_id", UserTable.userId)
//    val totalRating = double("total_rating").default(0.0)
//    val count = integer("count").default(0)
//
//    override val primaryKey = PrimaryKey(userId)
//}
//
//object CommentsTable : Table("comments") {
//    val userIdAuthor = integer("user_id_author") // Primary key as requested?
//    val userId = reference("user_id", UserTable.userId)
//    val comment = text("comment")
//
//    override val primaryKey = PrimaryKey(userIdAuthor) // Following instruction literally
//}


interface DataService {
    suspend fun getRandomUser(): Int?
    suspend fun getUserRatings(id: Int): Int?
    suspend fun addRating(targetId: Int, ratingValue: Int)
    suspend fun getUserComments(targetId: Int): List<Comment>
    suspend fun addComment(authorId: Int, targetId: Int, commentContent: String)
}

//class ExposedDataService(private val database: Database) : DataService {
//    init {
//        transaction(database) {
//            SchemaUtils.create(UserTable, RatingStatsTable, CommentsTable)
//        }
//    }
//
//    private suspend fun <T> dbQuery(block: suspend () -> T): T =
//        newSuspendedTransaction(Dispatchers.IO, database) { block() }
//
//    override suspend fun getRandomUser(): Int? = dbQuery {
//        UserTable.selectAll()
//            .orderBy(doubleLiteral(Math.random()))
//            .limit(1)
//            .map { it[UserTable.username] }
//            .singleOrNull()
//    }
//
//    override suspend fun getUserRatings(username: String): Int? = dbQuery {
////        UserTable.selectAll()
////            .where { UserTable.username eq username }
////            .map { it[UserTable.ratings] }
////            .singleOrNull()
//        error("wdawdwqd")
//    }
//
//    override suspend fun addRating(targetUsername: String, ratingValue: Int) {
////        dbQuery {
////            val userRow = UserTable.selectAll().where { UserTable.username eq targetUsername }.singleOrNull()
////                ?: throw IllegalArgumentException("User not found")
////            val userId = userRow[UserTable.userId]
////
////            val stats = RatingStatsTable.selectAll().where { RatingStatsTable.userId eq userId }.singleOrNull()
////            if (stats == null) {
////                RatingStatsTable.insert {
////                    it[this.userId] = userId
////                    it[this.totalRating] = ratingValue
////                    it[this.count] = 1
////                }
////            } else {
////                RatingStatsTable.update({ RatingStatsTable.userId eq userId }) {
////                    it[totalRating] = stats[totalRating] + ratingValue
////                    it[count] = stats[count] + 1
////                }
////            }
////
////            // Update user average rating
////            val updatedStats = RatingStatsTable.selectAll().where { RatingStatsTable.userId eq userId }.single()
////            val newAvg = updatedStats[RatingStatsTable.totalRating] / updatedStats[RatingStatsTable.count]
////            UserTable.update({ UserTable.userId eq userId }) {
////                it[ratings] = newAvg
////            }
////        }
//        error("fuck")
//    }
//
//    override suspend fun getUserComments(username: String): List<Comment> = dbQuery {
//        (CommentsTable innerJoin UserTable)
//            .selectAll()
//            .where { UserTable.username eq username }
//            .map { Comment(it[CommentsTable.userIdAuthor], it[UserTable.username], it[CommentsTable.comment]) }
//    }
//
//    override suspend fun addComment(authorId: Int, targetId: String, commentContent: String) {
//        dbQuery {
//            val userRow = UserTable.selectAll().where { UserTable.username eq targetId }.singleOrNull()
//                ?: throw IllegalArgumentException("User not found")
//            val userId = userRow[UserTable.userId]
//
//            CommentsTable.upsert {
//                it[userIdAuthor] = authorId
//                it[this.userId] = userId
//                it[comment] = commentContent
//            }
//        }
//    }
//}

class MockDataService : DataService {
    private val users = mutableMapOf<Int, Int>()
    private val comments = mutableMapOf<Int, MutableList<Comment>>()

    override suspend fun getRandomUser(): Int? = users.keys.randomOrNull()

    override suspend fun getUserRatings(id: Int): Int {
        if (id !in users) {
            users[id] = 0
        }
        return users[id]!!
    }

    override suspend fun addRating(targetId: Int, ratingValue: Int) {
        users[targetId] = ratingValue
    }

    override suspend fun getUserComments(targetId: Int): List<Comment> = comments[targetId] ?: emptyList()

    override suspend fun addComment(authorId: Int, targetId: Int, commentContent: String) {
        comments.getOrPut(targetId) { mutableListOf() }
            .add(Comment(authorId, targetId, commentContent))
    }
}
