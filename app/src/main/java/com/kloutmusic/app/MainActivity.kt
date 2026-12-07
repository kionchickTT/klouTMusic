package com.kloutmusic.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private val Black = Color(0xFF08090B)
private val Card = Color(0xFF17191D)
private val Silver = Color(0xFFE6E8EC)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { KlouTheme { HomeScreen() } }
    }
}

@Composable
private fun KlouTheme(content: @Composable () -> Unit) {
    MaterialTheme(colorScheme = darkColorScheme(
        background = Black, surface = Card, primary = Silver,
        onBackground = Silver, onSurface = Silver
    ), content = content)
}

@Composable
private fun HomeScreen() {
    var tab by remember { mutableStateOf("Главная") }
    var playing by remember { mutableStateOf(false) }
    Scaffold(containerColor = Black, bottomBar = {
        NavigationBar(containerColor = Card) {
            listOf("Главная", "Поиск", "Медиатека").forEach {
                NavigationBarItem(selected = tab == it, onClick = { tab = it },
                    icon = {}, label = { Text(it) })
            }
        }
    }) { padding ->
        Column(Modifier.fillMaxSize().padding(padding).padding(20.dp)) {
            Text("klouTMusic", fontSize = 30.sp, fontWeight = FontWeight.Bold, color = Silver)
            Text("Твоя музыка. Твой ритм.", color = Color.LightGray)
            Spacer(Modifier.height(24.dp))
            Text(when(tab) { "Поиск" -> "Поиск музыки"; "Медиатека" -> "Твоя медиатека"; else -> "Слушай и открывай" },
                fontSize = 22.sp, fontWeight = FontWeight.SemiBold)
            Spacer(Modifier.height(14.dp))
            if (tab == "Поиск") {
                OutlinedTextField(value = "", onValueChange = {}, placeholder = { Text("Трек, артист или альбом") }, modifier = Modifier.fillMaxWidth())
                Text("Онлайн-каталог подключается через разрешённого музыкального провайдера.", color = Color.Gray, modifier = Modifier.padding(top = 12.dp))
            } else {
                LazyColumn(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                    items(4) { index ->
                        Card(colors = CardDefaults.cardColors(containerColor = Card), shape = RoundedCornerShape(18.dp)) {
                            Row(Modifier.fillMaxWidth().padding(16.dp), verticalAlignment = Alignment.CenterVertically) {
                                Text(listOf("♫", "♪", "♬", "♩")[index], fontSize = 28.sp)
                                Spacer(Modifier.width(14.dp))
                                Column(Modifier.weight(1f)) {
                                    Text(listOf("Найди свою музыку", "Избранное", "Локальная музыка", "Недавно прослушано")[index], fontWeight = FontWeight.Medium)
                                    Text(if (index == 0) "Открой поиск и каталог" else "Пока нет добавленных треков", color = Color.Gray, fontSize = 12.sp)
                                }
                            }
                        }
                    }
                }
            }
            Spacer(Modifier.weight(1f))
            Card(colors = CardDefaults.cardColors(containerColor = Card), shape = RoundedCornerShape(16.dp)) {
                Row(Modifier.fillMaxWidth().padding(14.dp), verticalAlignment = Alignment.CenterVertically) {
                    Column(Modifier.weight(1f)) {
                        Text("Ничего не воспроизводится", fontWeight = FontWeight.SemiBold)
                        Text("Выбери локальный или разрешённый онлайн-трек", color = Color.Gray, fontSize = 11.sp)
                    }
                    TextButton(onClick = { playing = !playing }) { Text(if (playing) "Ⅱ" else "▶") }
                }
            }
        }
    }
}
