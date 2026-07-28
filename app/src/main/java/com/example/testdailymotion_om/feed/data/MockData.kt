package com.example.testdailymotion_om.feed.data

import com.example.testdailymotion_om.feed.domain.CommentItem

object MockData {

    val videoFeed: List<String> = listOf(
        "xakh32e",
        "xakhc5a",
        "xakay6a",
        "xaknfwa",
        "xakh74e",
        "xakad0e",
        "xakmr5y",
        "xakh4oi",
        "xak9wty",
        "xakmo22"
    )

    val initialComments: Map<String, List<CommentItem>> = mapOf(
        "xakh32e" to listOf(
            CommentItem(
                authorName = "Sarah Jenkins",
                avatarUrl = "",
                text = "This lighting setup is insane! What camera are you using?",
                likeCount = 142
            ),
            CommentItem(
                authorName = "Alex Rivera",
                avatarUrl = null,
                text = "Can't believe I finally made it this early to a upload.",
                likeCount = 38
            ),
            CommentItem(
                authorName = "TechieTom",
                avatarUrl = null,
                text = "That transition at 0:45 was super smooth 🔥",
                likeCount = 89
            ),
            CommentItem(
                authorName = "Elena Rostova",
                avatarUrl = "",
                text = "Been waiting for this episode all week!",
                likeCount = 210
            )
        ),
        "xakhc5a" to listOf(
            CommentItem(
                authorName = "Marcus Vance",
                avatarUrl = null,
                text = "Under-rated content right here. Keep it coming!",
                likeCount = 15
            )
        ),
        "xakay6a" to listOf(
            CommentItem(
                authorName = "Chef_Mateo",
                avatarUrl = null,
                text = "Tried this recipe last night and it was a total hit with the family!",
                likeCount = 67
            ),
            CommentItem(
                authorName = "Chloe Bennett",
                avatarUrl = "",
                text = "What song is playing in the background?",
                likeCount = 23
            ),
            CommentItem(
                authorName = "David K.",
                avatarUrl = null,
                text = "Part 2 please! We need to know what happened next.",
                likeCount = 104
            ),
            CommentItem(
                authorName = "Jessica Taylor",
                avatarUrl = null,
                text = "Subscribed! Love the peaceful vibe of these videos.",
                likeCount = 45
            ),
            CommentItem(
                authorName = "Liam O'Connor",
                avatarUrl = "",
                text = "The audio quality sounds so crisp on my home setup.",
                likeCount = 18
            )
        ),
        "xaknfwa" to listOf(
            CommentItem(
                authorName = "Daniel Park",
                avatarUrl = null,
                text = "Short and straight to the point, love it.",
                likeCount = 82
            ),
            CommentItem(
                authorName = "Hannah Miller",
                avatarUrl = null,
                text = "Who else is watching this in 2026?",
                likeCount = 301
            )
        ),
        "xakh74e" to listOf(
            CommentItem(
                authorName = "GamerGuy99",
                avatarUrl = "",
                text = "The detail on this breakdown is incredible. Thanks!",
                likeCount = 154
            ),
            CommentItem(
                authorName = "Amara Diop",
                avatarUrl = "",
                text = "Greetings from Dakar! Loving the content as always.",
                likeCount = 92
            ),
            CommentItem(
                authorName = "Brian Hughes",
                avatarUrl = null,
                text = "Honestly didn't expect that plot twist at the end...",
                likeCount = 412
            ),
            CommentItem(
                authorName = "Maya Patel",
                avatarUrl = "",
                text = "Does anyone know where this location was shot?",
                likeCount = 31
            ),
            CommentItem(
                authorName = "Lucas Gomez",
                avatarUrl = "",
                text = "This deserves way more views honestly.",
                likeCount = 120
            ),
            CommentItem(
                authorName = "Zoe Smith",
                avatarUrl = null,
                text = "Rewatching this for the third time today, so therapeutic.",
                likeCount = 76
            ),
            CommentItem(
                authorName = "Kevin Zhang",
                avatarUrl = "",
                text = "Great advice on the second tip. Really changed my perspective.",
                likeCount = 205
            )
        ),
        "xakad0e" to listOf(
            CommentItem(
                authorName = "Antoine Dubois",
                avatarUrl = "",
                text = "Bonjour du Sud de la France ! Superbe vidéo.",
                likeCount = 88
            ),
            CommentItem(
                authorName = "Rachel Green",
                avatarUrl = null,
                text = "The color grading in this shot is stunning.",
                likeCount = 43
            ),
            CommentItem(
                authorName = "Sam Wilson",
                avatarUrl = "",
                text = "Drop the gear list in the description please!",
                likeCount = 61
            )
        ),
        "xakmr5y" to listOf(
            CommentItem(
                authorName = "Megan Fox",
                avatarUrl = null,
                text = "First time watching your channel, instantly hit subscribe!",
                likeCount = 19
            ),
            CommentItem(
                authorName = "Oliver Queen",
                avatarUrl = "",
                text = "Simple, clear, and effective. Nice job.",
                likeCount = 7
            )
        ),
        "xakh4oi" to listOf(
            CommentItem(
                authorName = "Nora Al-Mansoor",
                avatarUrl = "",
                text = "This whole series has been amazing. Hope there's a season 2!",
                likeCount = 230
            ),
            CommentItem(
                authorName = "Victor Hugo",
                avatarUrl = null,
                text = "That sunset framing in the opening scene was cinematic gold.",
                likeCount = 112
            ),
            CommentItem(
                authorName = "Emily Clarke",
                avatarUrl = "",
                text = "Algorithm brought me here and I am definitely not disappointed.",
                likeCount = 540
            ),
            CommentItem(
                authorName = "Carlos Rossi",
                avatarUrl = "",
                text = "10/10 recommendation!",
                likeCount = 95
            )
        ),
        "xak9wty" to listOf(
            CommentItem(
                authorName = "Tariq Ali",
                avatarUrl = null,
                text = "So relaxing to listen to while working. Thanks for sharing!",
                likeCount = 34
            )
        ),
        "xakmo22" to listOf(
            CommentItem(
                authorName = "Isabella Silva",
                avatarUrl = "",
                text = "What a way to end the series! Simply spectacular.",
                likeCount = 620
            ),
            CommentItem(
                authorName = "Jack Robinson",
                avatarUrl = null,
                text = "Can't wait to see what you guys release next!",
                likeCount = 145
            ),
            CommentItem(
                authorName = "Aisha Khan",
                avatarUrl = "",
                text = "Shared this with my entire team, super helpful content.",
                likeCount = 310
            )
        )
    )
}