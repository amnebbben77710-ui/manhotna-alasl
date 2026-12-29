package app.manhotna.alasl

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private val Ink = Color(0xFF10131B)
private val Panel = Color(0xFF1A2030)
private val Accent = Color(0xFF9D8CFF)
private val Mint = Color(0xFF7BE0C3)
private val Muted = Color(0xFF9BA4B7)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { ManhotnaApp() }
    }
}

@Composable
private fun ManhotnaApp() {
    var page by remember { mutableStateOf("الرئيسية") }
    var english by remember { mutableStateOf(false) }
    val labels = if (english) listOf("Home", "Discover", "Library", "Sources", "Settings")
        else listOf("الرئيسية", "استكشف", "مكتبتي", "المصادر", "الإعدادات")
    val current = when (page) {
        "استكشف", "Discover" -> "discover"
        "مكتبتي", "Library" -> "library"
        "المصادر", "Sources" -> "sources"
        "الإعدادات", "Settings" -> "settings"
        else -> "home"
    }
    MaterialTheme(colorScheme = darkColorScheme(
        background = Ink, surface = Panel, primary = Accent, secondary = Mint,
        onBackground = Color.White, onSurface = Color.White
    )) {
        CompositionLocalProvider(LocalLayoutDirection provides if (english) androidx.compose.ui.unit.LayoutDirection.Ltr else androidx.compose.ui.unit.LayoutDirection.Rtl) {
            Scaffold(
                containerColor = Ink,
                bottomBar = {
                    NavigationBar(containerColor = Panel, tonalElevation = 0.dp) {
                        val icons = listOf(Icons.Rounded.Home, Icons.Rounded.Explore, Icons.Rounded.Bookmarks, Icons.Rounded.Extension, Icons.Rounded.Settings)
                        labels.forEachIndexed { index, label ->
                            NavigationBarItem(
                                selected = page == label,
                                onClick = { page = label },
                                icon = { Icon(icons[index], contentDescription = label) },
                                label = { Text(label, fontSize = 10.sp) },
                                colors = NavigationBarItemDefaults.colors(selectedIconColor = Accent, indicatorColor = Accent.copy(alpha = .15f), selectedTextColor = Accent, unselectedTextColor = Muted)
                            )
                        }
                    }
                }
            ) { padding ->
                Column(Modifier.fillMaxSize().padding(padding).padding(horizontal = 18.dp)) {
                    Row(Modifier.fillMaxWidth().padding(top = 22.dp, bottom = 18.dp), verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.SpaceBetween) {
                        Column {
                            Text(if (english) "MANHOTNA" else "مانهوتنا", color = Accent, fontSize = 13.sp, fontWeight = FontWeight.Bold, letterSpacing = 2.sp)
                            Text(if (english) "Your reading universe" else "عالم قراءتك", color = Color.White, fontSize = 25.sp, fontWeight = FontWeight.ExtraBold)
                        }
                        Surface(shape = CircleShape, color = Panel, modifier = Modifier.size(46.dp).clickable { english = !english }) {
                            Box(contentAlignment = Alignment.Center) { Text(if (english) "ع" else "EN", color = Mint, fontWeight = FontWeight.Bold) }
                        }
                    }
                    when (current) {
                        "sources" -> SourcesScreen(english)
                        "library" -> EmptyScreen(if (english) "Your library" else "مكتبتك", if (english) "Saved series will appear here." else "السلاسل التي تحفظها ستظهر هنا.")
                        "discover" -> EmptyScreen(if (english) "Discover" else "استكشف", if (english) "Connect a source to browse its catalog." else "أضف مصدراً لتصفح مكتبته.")
                        "settings" -> EmptyScreen(if (english) "Settings" else "الإعدادات", if (english) "Language and reading preferences." else "اللغة وتفضيلات القراءة.")
                        else -> HomeScreen(english) { page = if (english) "Sources" else "المصادر" }
                    }
                }
            }
        }
    }
}

@Composable
private fun HomeScreen(english: Boolean, openSources: () -> Unit) {
    Surface(color = Panel, shape = RoundedCornerShape(28.dp), modifier = Modifier.fillMaxWidth()) {
        Column(Modifier.padding(22.dp)) {
            Text(if (english) "A fresh chapter begins" else "فصل جديد من المتعة يبدأ", color = Color.White, fontSize = 22.sp, fontWeight = FontWeight.Bold)
            Spacer(Modifier.height(8.dp))
            Text(if (english) "A calm, personal space for manga and manhwa." else "مساحة هادئة وخاصة لقراءة المانغا والمانهوا.", color = Muted, fontSize = 14.sp)
            Spacer(Modifier.height(22.dp))
            Button(onClick = openSources, colors = ButtonDefaults.buttonColors(containerColor = Accent), shape = RoundedCornerShape(16.dp)) {
                Icon(Icons.Rounded.Add, contentDescription = null)
                Spacer(Modifier.width(8.dp))
                Text(if (english) "Add a source" else "أضف مصدراً")
            }
        }
    }
    Spacer(Modifier.height(22.dp))
    Text(if (english) "YOUR SPACE" else "مساحتك الخاصة", color = Mint, fontSize = 12.sp, fontWeight = FontWeight.Bold, letterSpacing = 1.5.sp)
    Spacer(Modifier.height(10.dp))
    EmptyCard(if (english) "Nothing here yet" else "لا يوجد شيء هنا بعد", if (english) "Add sources to start discovering stories." else "أضف مصادرك وابدأ اكتشاف القصص.")
}

@Composable
private fun SourcesScreen(english: Boolean) {
    var url by remember { mutableStateOf("") }
    var repos by remember { mutableStateOf(listOf<String>()) }
    var message by remember { mutableStateOf("") }
    Text(if (english) "Source manager" else "إدارة المصادر", color = Color.White, fontSize = 21.sp, fontWeight = FontWeight.Bold)
    Spacer(Modifier.height(6.dp))
    Text(if (english) "Add an extension repository URL." else "أضف رابط مستودع إضافات المصادر.", color = Muted, fontSize = 13.sp)
    Spacer(Modifier.height(18.dp))
    OutlinedTextField(
        value = url, onValueChange = { url = it }, modifier = Modifier.fillMaxWidth(),
        placeholder = { Text("https://…") }, singleLine = true,
        shape = RoundedCornerShape(16.dp), colors = OutlinedTextFieldDefaults.colors(
            focusedBorderColor = Accent, unfocusedBorderColor = Muted.copy(alpha = .4f),
            focusedTextColor = Color.White, unfocusedTextColor = Color.White
        )
    )
    Spacer(Modifier.height(10.dp))
    Button(onClick = {
        val candidate = url.trim()
        if (candidate.startsWith("https://") && candidate.contains(".")) {
            if (!repos.contains(candidate)) repos = repos + candidate
            message = if (english) "Repository URL saved locally. Extension loading is not connected yet." else "تم حفظ الرابط محلياً. تشغيل الإضافات لم يُربط بعد."
            url = ""
        } else message = if (english) "Enter a valid HTTPS URL." else "أدخل رابط HTTPS صحيحاً."
    }, modifier = Modifier.fillMaxWidth(), colors = ButtonDefaults.buttonColors(containerColor = Accent), shape = RoundedCornerShape(16.dp)) {
        Icon(Icons.Rounded.AddLink, contentDescription = null)
        Spacer(Modifier.width(8.dp))
        Text(if (english) "Add repository" else "إضافة المستودع")
    }
    if (message.isNotBlank()) { Spacer(Modifier.height(8.dp)); Text(message, color = Mint, fontSize = 12.sp) }
    Spacer(Modifier.height(22.dp))
    Text(if (english) "Repositories" else "المستودعات", color = Color.White, fontWeight = FontWeight.Bold)
    Spacer(Modifier.height(8.dp))
    if (repos.isEmpty()) EmptyCard(if (english) "No repositories" else "لا توجد مستودعات", if (english) "Your added repository URLs will appear here." else "ستظهر روابط المستودعات التي تضيفها هنا.")
    else LazyColumn(verticalArrangement = Arrangement.spacedBy(8.dp)) {
        items(repos.size) { index ->
            Surface(color = Panel, shape = RoundedCornerShape(14.dp), modifier = Modifier.fillMaxWidth()) {
                Row(Modifier.padding(14.dp), verticalAlignment = Alignment.CenterVertically) {
                    Icon(Icons.Rounded.Extension, contentDescription = null, tint = Mint)
                    Spacer(Modifier.width(10.dp))
                    Text(repos[index], color = Color.White, modifier = Modifier.weight(1f), fontSize = 12.sp)
                    IconButton(onClick = { repos = repos.filterIndexed { i, _ -> i != index } }) { Icon(Icons.Rounded.DeleteOutline, contentDescription = "Delete", tint = Muted) }
                }
            }
        }
    }
}

@Composable
private fun EmptyScreen(title: String, subtitle: String) {
    Text(title, color = Color.White, fontSize = 22.sp, fontWeight = FontWeight.Bold)
    Spacer(Modifier.height(16.dp))
    EmptyCard(title, subtitle)
}

@Composable
private fun EmptyCard(title: String, subtitle: String) {
    Surface(color = Panel, shape = RoundedCornerShape(22.dp), modifier = Modifier.fillMaxWidth()) {
        Column(Modifier.padding(22.dp), horizontalAlignment = Alignment.CenterHorizontally) {
            Icon(Icons.Rounded.AutoStories, contentDescription = null, tint = Accent, modifier = Modifier.size(34.dp))
            Spacer(Modifier.height(12.dp))
            Text(title, color = Color.White, fontWeight = FontWeight.Bold, textAlign = TextAlign.Center)
            Spacer(Modifier.height(6.dp))
            Text(subtitle, color = Muted, fontSize = 13.sp, textAlign = TextAlign.Center)
        }
    }
}
