package jp.mattya.app.ui.favorites

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import jp.mattya.app.data.ChatSession
import kotlin.uuid.ExperimentalUuidApi
import kotlin.uuid.Uuid

@OptIn(ExperimentalUuidApi::class)
@Composable
fun FavoritesScreen() {
    // Mock data for demonstration - only favorite sessions
    var favoritesSessions by remember {
        mutableStateOf(
            listOf(
                ChatSession(
                    id = Uuid.random().toString(),
                    title = "お気に入りの映画について",
                    messages = emptyList(),
                    createdAt = 0L,
                    isFavorite = true
                ),
                ChatSession(
                    id = Uuid.random().toString(),
                    title = "今日の天気について質問",
                    messages = emptyList(),
                    createdAt = 0L,
                    isFavorite = true
                )
            )
        )
    }
    
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        Text(
            text = "お気に入り",
            style = MaterialTheme.typography.headlineMedium,
            modifier = Modifier.padding(bottom = 16.dp)
        )
        
        if (favoritesSessions.isEmpty()) {
            Box(
                modifier = Modifier.fillMaxSize(),
                contentAlignment = Alignment.Center
            ) {
                Column(
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Icon(
                        imageVector = Icons.Filled.Star,
                        contentDescription = null,
                        modifier = Modifier.size(48.dp),
                        tint = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                    
                    Spacer(modifier = Modifier.height(16.dp))
                    
                    Text(
                        text = "お気に入りがありません",
                        style = MaterialTheme.typography.bodyLarge,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                    Text(
                        text = "履歴から気に入った会話をお気に入りに追加できます",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }
        } else {
            LazyColumn(
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                items(favoritesSessions) { session ->
                    FavoriteItem(
                        session = session,
                        onRemoveFromFavorites = { sessionId ->
                            favoritesSessions = favoritesSessions.filter { it.id != sessionId }
                        },
                        onItemClick = { sessionId ->
                            // TODO: Navigate to chat screen with loaded session
                        }
                    )
                }
            }
        }
    }
}

@Composable
fun FavoriteItem(
    session: ChatSession,
    onRemoveFromFavorites: (String) -> Unit,
    onItemClick: (String) -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onItemClick(session.id) },
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column(
                modifier = Modifier.weight(1f)
            ) {
                Text(
                    text = session.title,
                    style = MaterialTheme.typography.titleMedium,
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis
                )
                
                Spacer(modifier = Modifier.height(4.dp))
                
                Text(
                    text = "2024年8月13日",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
            
            IconButton(
                onClick = { onRemoveFromFavorites(session.id) }
            ) {
                Icon(
                    imageVector = Icons.Filled.Star,
                    contentDescription = "お気に入りから削除",
                    tint = MaterialTheme.colorScheme.primary
                )
            }
        }
    }
}