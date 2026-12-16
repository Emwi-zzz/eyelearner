package amu.wmi.eyelearner.user.domain.model

import java.time.Instant

data class User(
    val id: String,
    val usosId: String,
    val firstName: String,
    val lastName: String,
    val displayName: String = "$firstName $lastName".trim(),
    val avatarUrl: String? = null,
    val createdAt: Instant = Instant.now(),
    val updatedAt: Instant = Instant.now(),
)
