package ru.dekabrsky.rfl.repos.domain

data class Owner(
    val id: Long,
    val login: String,
    val avatarUrl: String,
)

data class Repo(
    val id: Long,
    val name: String,
    val fullName: String,
    val description: String?,
    val stars: Int,
    val forks: Int,
    val language: String?,
    val owner: Owner,
    val updatedAt: String,
)

