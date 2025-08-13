package jp.mattya.app.ui.history

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Star
import androidx.compose.material.icons.outlined.StarOutline
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import jp.mattya.app.data.ChatSession
import kotlin.uuid.ExperimentalUuidApi
import kotlin.uuid.Uuid

@OptIn(ExperimentalUuidApi::class, ExperimentalMaterial3Api::class)
@Composable
fun HistoryScreen() {
    // Mock data for demonstration
    var chatSessions by remember {
        mutableStateOf(
            listOf(
                ChatSession(
                    id = Uuid.random().toString(),
                    title = "AIアシスタントについて",
                    messages = emptyList(),
                    createdAt = 0L,
                    isFavorite = false
                ),
                ChatSession(
                    id = Uuid.random().toString(),
                    title = "今日の天気について質問",
                    messages = emptyList(),
                    createdAt = 0L,
                    isFavorite = true
                ),
                ChatSession(
                    id = Uuid.random().toString(),
                    title = "プログラミングのヘルプ",
                    messages = emptyList(),
                    createdAt = 0L,
                    isFavorite = false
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
            text = "会話履歴",
            style = MaterialTheme.typography.headlineMedium,
            modifier = Modifier.padding(bottom = 16.dp)
        )
        
        if (chatSessions.isEmpty()) {
            Box(
                modifier = Modifier.fillMaxSize(),
                contentAlignment = Alignment.Center
            ) {
                Column(
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text(
                        text = "履歴がありません",
                        style = MaterialTheme.typography.bodyLarge,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                    Text(
                        text = "チャットを開始すると履歴が表示されます",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }
        } else {
            LazyColumn(
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                items(chatSessions) { session ->
                    HistoryItem(
                        session = session,
                        onToggleFavorite = { sessionId ->
                            chatSessions = chatSessions.map { 
                                if (it.id == sessionId) it.copy(isFavorite = !it.isFavorite) 
                                else it 
                            }
                        },
                        onDelete = { sessionId ->
                            chatSessions = chatSessions.filter { it.id != sessionId }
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
fun HistoryItem(
    session: ChatSession,
    onToggleFavorite: (String) -> Unit,
    onDelete: (String) -> Unit,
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
            
            Row(
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                IconButton(
                    onClick = { onToggleFavorite(session.id) }
                ) {
                    Icon(
                        imageVector = if (session.isFavorite) Icons.Filled.Star else Icons.Outlined.StarOutline,
                        contentDescription = if (session.isFavorite) "お気に入りから削除" else "お気に入りに追加",
                        tint = if (session.isFavorite) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
                
                IconButton(
                    onClick = { onDelete(session.id) }
                ) {
                    Icon(
                        imageVector = Icons.Filled.Delete,
                        contentDescription = "削除",
                        tint = MaterialTheme.colorScheme.error
                    )
                }
            }
        }
    }
}