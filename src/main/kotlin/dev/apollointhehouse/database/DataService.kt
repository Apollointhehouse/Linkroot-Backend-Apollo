package dev.apollointhehouse.database

import dev.apollointhehouse.models.Comment

interface DataService {
    suspend fun getRandomUser(): Int?
    suspend fun getUserRatings(id: Int): Int?
    suspend fun addRating(targetId: Int, ratingValue: Int)
    suspend fun getUserComments(targetId: Int): List<Comment>
    suspend fun addComment(authorId: Int, targetId: Int, commentContent: String)
}

