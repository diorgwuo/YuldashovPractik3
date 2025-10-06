package ru.dekabrsky.rfl.repos.presentation

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import ru.dekabrsky.rfl.repos.domain.Repo

@Composable
fun ReposListScreen(
    viewModel: ReposViewModel,
    onRepoClick: (Long) -> Unit
) {
    val repos by viewModel.repos.collectAsState()
    LazyColumn {
        items(repos, key = { it.id }) { repo ->
            RepoItem(repo) { onRepoClick(repo.id) }
        }
    }
}

@Composable
private fun RepoItem(repo: Repo, onClick: () -> Unit) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = onClick)
            .padding(horizontal = 16.dp, vertical = 12.dp),
        verticalArrangement = Arrangement.spacedBy(6.dp)
    ) {
        Text(text = repo.fullName, style = MaterialTheme.typography.titleMedium)
        if (!repo.description.isNullOrBlank()) {
            Text(
                text = repo.description ?: "",
                style = MaterialTheme.typography.bodyMedium,
                maxLines = 2,
                overflow = TextOverflow.Ellipsis
            )
        }
        Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
            Text(text = "⭐ ${repo.stars}")
            Text(text = "🍴 ${repo.forks}")
            repo.language?.let { Text(text = it) }
        }
        HorizontalDivider()
    }
}

