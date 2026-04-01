package dev.apollointhehouse.database

import dev.apollointhehouse.models.Comment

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