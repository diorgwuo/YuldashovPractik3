package ru.dekabrsky.rfl.repos.domain

interface ReposRepository {
    fun getRepos(): List<Repo>
    fun getRepoById(id: Long): Repo?
}

class MockReposRepository : ReposRepository {
    private val items: List<Repo> = buildList {
        repeat(30) { index ->
            add(
                Repo(
                    id = index + 1L,
                    name = "Project$index",
                    fullName = "user$index/Project$index",
                    description = if (index % 3 == 0) "A sample repository number $index with features" else null,
                    stars = (50..5000).random(),
                    forks = (5..500).random(),
                    language = listOf("Kotlin", "Java", "Swift", "Go", "TypeScript").random(),
                    owner = Owner(
                        id = 1000 + index.toLong(),
                        login = "user$index",
                        avatarUrl = "https://avatars.githubusercontent.com/u/${1000 + index}?v=4"
                    ),
                    updatedAt = "2025-0${(1..9).random()}-${(10..28).random()}"
                )
            )
        }
    }

    override fun getRepos(): List<Repo> = items

    override fun getRepoById(id: Long): Repo? = items.firstOrNull { it.id == id }
}

