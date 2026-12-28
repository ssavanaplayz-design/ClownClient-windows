package pro.clownclient.desktop

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Window
import androidx.compose.ui.window.application

private val Bg = Color(0xFF0B1020)
private val Panel = Color(0xFF121B30)
private val Blue = Color(0xFF3987FF)
private val Muted = Color(0xFF91A0B8)

private val sections = listOf("Home", "Versions", "Mods", "Accounts", "Servers", "Settings")

fun main() = application {
    Window(onCloseRequest = ::exitApplication, title = "ClownClient", resizable = true) {
        MaterialTheme(colorScheme = darkColorScheme(
            background = Bg, surface = Panel, primary = Blue,
            onBackground = Color.White, onSurface = Color.White
        )) {
            ClownClientWindow()
        }
    }
}

@Composable
private fun ClownClientWindow() {
    var selected by remember { mutableStateOf("Home") }
    var username by remember { mutableStateOf("") }
    Row(Modifier.fillMaxSize().background(Bg)) {
        Column(
            Modifier.width(220.dp).fillMaxHeight().background(Panel).padding(18.dp),
            verticalArrangement = Arrangement.spacedBy(9.dp)
        ) {
            Text("CLOWNCLIENT", color = Color.White, fontSize = 21.sp)
            Text("WINDOWS EDITION", color = Blue, fontSize = 10.sp)
            Spacer(Modifier.height(18.dp))
            sections.forEach { item ->
                Row(
                    Modifier.fillMaxWidth()
                        .background(if (selected == item) Blue.copy(alpha = .18f) else Color.Transparent, RoundedCornerShape(9.dp))
                        .clickable { selected = item }
                        .padding(horizontal = 13.dp, vertical = 12.dp)
                ) {
                    Text(item, color = if (selected == item) Color.White else Muted)
                }
            }
            Spacer(Modifier.weight(1f))
            Text("ClownClient • Windows", color = Muted, fontSize = 11.sp)
        }
        Column(Modifier.fillMaxSize().padding(30.dp), verticalArrangement = Arrangement.spacedBy(18.dp)) {
            Text(selected, color = Color.White, fontSize = 29.sp)
            when (selected) {
                "Home" -> {
                    Text("Your Minecraft launcher, rebuilt for Windows.", color = Muted)
                    Card(colors = CardDefaults.cardColors(containerColor = Panel), modifier = Modifier.fillMaxWidth()) {
                        Column(Modifier.padding(22.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
                            Text("Welcome to ClownClient", fontSize = 22.sp)
                            Text("The Windows desktop foundation is in place. Launcher services and feature migration are being connected to the shared core.", color = Muted)
                            OutlinedTextField(
                                value = username, onValueChange = { username = it },
                                label = { Text("Player name") }, singleLine = true
                            )
                            Button(onClick = { selected = "Versions" }) { Text("Open versions") }
                        }
                    }
                }
                "Versions" -> Placeholder("Game versions and installation management")
                "Mods" -> Placeholder("Mod loaders, mods and modpacks")
                "Accounts" -> Placeholder("Microsoft account sign-in and local profiles")
                "Servers" -> Placeholder("Saved servers and server discovery")
                "Settings" -> Placeholder("Java runtime, memory, resolution and launcher preferences")
            }
        }
    }
}

@Composable
private fun Placeholder(description: String) {
    Card(colors = CardDefaults.cardColors(containerColor = Panel), modifier = Modifier.fillMaxWidth()) {
        Column(Modifier.padding(22.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
            Text(description, color = Color.White, fontSize = 18.sp)
            Text("This page is part of the Windows port scaffold; its Android implementation has not yet been migrated.", color = Muted)
        }
    }
}
