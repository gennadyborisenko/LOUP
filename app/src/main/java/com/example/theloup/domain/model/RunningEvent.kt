package com.example.theloup.domain.model

/**
 * Соревнование, спарсенное с russiarunning.com.
 */
data class RunningEvent(
    val id: String,
    val title: String,
    val date: String,
    val location: String,
    val distance: String,
    val price: String = "",
    val url: String,
    val imageUrl: String? = null,
    val registrationDeadline: String? = null
)
