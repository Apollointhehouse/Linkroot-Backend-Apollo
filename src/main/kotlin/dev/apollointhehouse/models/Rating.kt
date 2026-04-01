package dev.apollointhehouse.models

import kotlinx.serialization.Serializable

@Serializable
data class Rating(val targetId: Int, val rating: Int)