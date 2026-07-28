package com.example.testdailymotion_om.feed.domain

data class CommentItem(
    val id: String = java.util.UUID.randomUUID().toString(),
    val authorName: String = "User",
    val avatarUrl: String? = null,
    val text: String,
    var likeCount: Int = 0
)