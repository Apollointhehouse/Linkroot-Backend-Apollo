package dev.apollointhehouse.models

import kotlinx.serialization.Serializable

@Serializable
data class Comment(val authorId: Int, val targetId: Int, val comment: String)