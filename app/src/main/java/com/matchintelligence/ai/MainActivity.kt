package com.matchintelligence.ai

import android.os.Bundle
import java.net.URL
import java.net.HttpURLConnection
import org.json.JSONObject
import kotlinx.coroutines.withContext
import kotlinx.coroutines.launch
import kotlinx.coroutines.Dispatchers
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.platform.LocalContext
import android.content.Context
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private val Background = Color(0xFF080D18)
private val SurfaceDark = Color(0xFF111B2D)
private val SurfaceLight = Color(0xFF19263A)
private val Accent = Color(0xFF37D6A0)
private val Muted = Color(0xFF91A1B8)
private val White = Color(0xFFF4F7FC)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MatchApp()
        }
    }
}

@Composable
fun MatchApp() {
    var selectedTab by remember { mutableIntStateOf(0) }

    MaterialTheme(
        colorScheme = darkColorScheme(
            primary = Accent,
            background = Background,
            surface = SurfaceDark,
            onPrimary = Background,
            onBackground = White,
            onSurface = White
        )
    ) {
        Scaffold(
            containerColor = Background,
            bottomBar = {
                NavigationBar(
                    containerColor = SurfaceDark,
                    contentColor = White
                ) {
                    val tabs = listOf(
                        "Ana Sayfa" to "⌂",
                        "Maçlar" to "⚽",
                        "Analiz" to "◈",
                        "Kupon" to "▤",
                        "Geçmiş" to "◷"
                    )

                    tabs.forEachIndexed { index, item ->
                        NavigationBarItem(
                            selected = selectedTab == index,
                            onClick = { selectedTab = index },
                            icon = {
                                Text(item.second, fontSize = 20.sp)
                            },
                            label = {
                                Text(item.first, fontSize = 10.sp)
                            },
                            colors = NavigationBarItemDefaults.colors(
                                selectedIconColor = Accent,
                                selectedTextColor = Accent,
                                indicatorColor = SurfaceLight,
                                unselectedIconColor = Muted,
                                unselectedTextColor = Muted
                            )
                        )
                    }
                }
            }
        ) { padding ->
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(padding)
                    .verticalScroll(rememberScrollState())
            ) {
                when (selectedTab) {
                    0 -> HomeScreen()
                    1 -> MatchesScreen()
                    2 -> PlaceholderScreen(
                        "AI Analiz Merkezi",
                        "Takım formu, gol modelleri ve olasılık hesaplamaları.",
                        "Tahmin motoru geliştirme aşamasında."
                    )
                    3 -> PlaceholderScreen(
                        "Kupon Laboratuvarı",
                        "Kupon fotoğrafı, metin aktarımı ve risk analizi.",
                        "OCR ve kupon eşleştirme sonraki aşamada."
                    )
                    else -> PlaceholderScreen(
                        "Tahmin Geçmişi",
                        "Tahminlerin sonuçlarını ve model performansını izle.",
                        "Henüz kayıtlı tahmin bulunmuyor."
                    )
                }
            }
        }
    }
}

@Composable
fun HomeScreen() {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 18.dp, vertical = 18.dp),
        verticalArrangement = Arrangement.spacedBy(18.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    "MATCH INTELLIGENCE",
                    color = Accent,
                    fontSize = 11.sp,
                    fontWeight = FontWeight.Bold,
                    letterSpacing = 2.sp
                )
                Text(
                    "Futbol Analiz Merkezi",
                    color = White,
                    fontSize = 21.sp,
                    fontWeight = FontWeight.Bold
                )
            }
            Box(
                modifier = Modifier
                    .size(45.dp)
                    .background(SurfaceLight, CircleShape),
                contentAlignment = Alignment.Center
            ) {
                Text("⚽", fontSize = 23.sp)
            }
        }

        Column(
            modifier = Modifier
                .fillMaxWidth()
                .background(
                    SurfaceDark,
                    RoundedCornerShape(22.dp)
                )
                .padding(20.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Text(
                "AKILLI FUTBOL ANALİZİ",
                color = Accent,
                fontSize = 11.sp,
                fontWeight = FontWeight.Bold,
                letterSpacing = 1.5.sp
            )
            Text(
                "Veriye dayalı analiz.\nŞeffaf olasılıklar.",
                color = White,
                fontSize = 25.sp,
                fontWeight = FontWeight.Bold,
                lineHeight = 33.sp
            )
            Text(
                "Takımları, oyuncuları, maçları ve kuponları tek merkezden incele.",
                color = Muted,
                fontSize = 14.sp,
                lineHeight = 21.sp
            )
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(
                        Accent.copy(alpha = 0.12f),
                        RoundedCornerShape(12.dp)
                    )
                    .padding(12.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text("●", color = Accent, fontSize = 10.sp)
                Spacer(Modifier.width(8.dp))
                Text(
                    "Analiz motoru hazırlanıyor",
                    color = Accent,
                    fontSize = 12.sp,
                    fontWeight = FontWeight.SemiBold
                )
            }
        }

        Text(
            "ANALİZ MODÜLLERİ",
            color = Muted,
            fontSize = 11.sp,
            fontWeight = FontWeight.Bold,
            letterSpacing = 1.5.sp
        )

        ModuleCard(
            "⚽",
            "Maç Merkezi",
            "Ligler, fikstürler ve takım karşılaştırmaları"
        )
        ModuleCard(
            "◈",
            "İstatistiksel AI",
            "Poisson, Dixon–Coles, Elo ve gol olasılıkları"
        )
        ModuleCard(
            "▤",
            "Kupon Laboratuvarı",
            "Kupon aktarımı, seçim analizi ve korelasyon"
        )
        ModuleCard(
            "◷",
            "Tahmin Performansı",
            "Geçmiş tahminler, Brier Score ve kalibrasyon"
        )

        Column(
            modifier = Modifier
                .fillMaxWidth()
                .background(SurfaceLight, RoundedCornerShape(16.dp))
                .padding(15.dp),
            verticalArrangement = Arrangement.spacedBy(6.dp)
        ) {
            Text(
                "VERİ GÜVENİLİRLİĞİ",
                color = Accent,
                fontSize = 11.sp,
                fontWeight = FontWeight.Bold
            )
            Text(
                "Kaynağı doğrulanmayan veriler gerçek maç bilgisi olarak gösterilmeyecek. Eksik veri açıkça belirtilecek.",
                color = Muted,
                fontSize = 12.sp,
                lineHeight = 19.sp
            )
        }

        Text(
            "Bu uygulama analiz ve bilgilendirme amaçlıdır. Kesin sonuç veya kazanç garantisi vermez.",
            color = Muted,
            fontSize = 10.sp,
            lineHeight = 16.sp
        )
    }
}

@Composable
fun ModuleCard(
    icon: String,
    title: String,
    description: String
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .background(SurfaceDark, RoundedCornerShape(16.dp))
            .padding(16.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Box(
            modifier = Modifier
                .size(44.dp)
                .background(SurfaceLight, RoundedCornerShape(13.dp)),
            contentAlignment = Alignment.Center
        ) {
            Text(icon, color = Accent, fontSize = 21.sp)
        }
        Spacer(Modifier.width(13.dp))
        Column(modifier = Modifier.weight(1f)) {
            Text(
                title,
                color = White,
                fontSize = 14.sp,
                fontWeight = FontWeight.Bold
            )
            Spacer(Modifier.height(4.dp))
            Text(
                description,
                color = Muted,
                fontSize = 11.sp,
                lineHeight = 16.sp
            )
        }
    }
}

@Composable
fun PlaceholderScreen(
    title: String,
    description: String,
    status: String
) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(22.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Text(title, color = White, fontSize = 25.sp, fontWeight = FontWeight.Bold)
        Text(description, color = Muted, fontSize = 14.sp)
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .background(SurfaceDark, RoundedCornerShape(18.dp))
                .padding(18.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            Text("MODÜL DURUMU", color = Accent, fontSize = 11.sp, fontWeight = FontWeight.Bold)
            Text(status, color = White, fontSize = 14.sp)
        }
    }
}


private data class MatchFixture(
    val home: String,
    val away: String,
    val date: String,
    val status: String
)

private suspend fun loadFixtures(token: String, competition: String): List<MatchFixture> =
    withContext(Dispatchers.IO) {
        val code = competition.trim().uppercase()
        require(code.matches(Regex("[A-Z0-9]{2,5}"))) {
            "Lig kodu geçersiz. Örnek: PL, PD, BL1, SA."
        }

        val url = URL(
            "https://api.football-data.org/v4/competitions/$code/matches?status=SCHEDULED"
        )
        val connection = (url.openConnection() as HttpURLConnection).apply {
            requestMethod = "GET"
            connectTimeout = 15000
            readTimeout = 20000
            setRequestProperty("X-Auth-Token", token.trim())
            setRequestProperty("Accept", "application/json")
        }

        try {
            val responseCode = connection.responseCode
            val stream = if (responseCode in 200..299) {
                connection.inputStream
            } else {
                connection.errorStream
            }

            val body = stream?.bufferedReader()?.use { it.readText() }.orEmpty()

            if (responseCode !in 200..299) {
                val detail = try {
                    JSONObject(body).optString("message", body)
                } catch (_: Exception) {
                    body
                }
                throw IllegalStateException(
                    when (responseCode) {
                        401, 403 -> "API anahtarı geçersiz veya bu lige erişim izni yok. ($responseCode)"
                        429 -> "Ücretsiz API istek sınırına ulaşıldı. Biraz sonra tekrar dene."
                        else -> "Veri sağlayıcı hatası: HTTP $responseCode $detail"
                    }
                )
            }

            val array = JSONObject(body).optJSONArray("matches")
                ?: throw IllegalStateException("API yanıtında maç listesi bulunamadı.")

            buildList {
                for (i in 0 until array.length()) {
                    val item = array.getJSONObject(i)
                    val home = item.optJSONObject("homeTeam")?.optString("name").orEmpty()
                    val away = item.optJSONObject("awayTeam")?.optString("name").orEmpty()
                    val date = item.optString("utcDate", "")
                    val status = item.optString("status", "SCHEDULED")

                    if (home.isNotBlank() && away.isNotBlank()) {
                        add(
                            MatchFixture(
                                home = home,
                                away = away,
                                date = date.replace("T", " ").take(16) + " UTC",
                                status = status
                            )
                        )
                    }
                }
            }
        } finally {
            connection.disconnect()
        }
    }

@Composable
private fun MatchesScreen() {
    val context = LocalContext.current
    val preferences = remember {
        context.getSharedPreferences("match_intelligence", Context.MODE_PRIVATE)
    }
    val scope = rememberCoroutineScope()

    var token by remember {
        mutableStateOf(preferences.getString("football_data_token", "") ?: "")
    }
    var competition by remember { mutableStateOf("PL") }
    var fixtures by remember { mutableStateOf<List<MatchFixture>>(emptyList()) }
    var loading by remember { mutableStateOf(false) }
    var error by remember { mutableStateOf("") }
    var loaded by remember { mutableStateOf(false) }

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(18.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        Text(
            "MAÇ MERKEZİ",
            color = Accent,
            fontSize = 11.sp,
            fontWeight = FontWeight.Bold,
            letterSpacing = 1.5.sp
        )
        Text(
            "Gerçek fikstür verileri",
            color = White,
            fontSize = 24.sp,
            fontWeight = FontWeight.Bold
        )
        Text(
            "Veriler football-data.org üzerinden alınır. Bu ilk sürüm yaklaşan maçları listeler.",
            color = Muted,
            fontSize = 13.sp,
            lineHeight = 19.sp
        )

        Column(
            modifier = Modifier
                .fillMaxWidth()
                .background(SurfaceDark, RoundedCornerShape(18.dp))
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            Text("VERİ KAYNAĞI AYARLARI", color = Accent, fontSize = 11.sp, fontWeight = FontWeight.Bold)

            OutlinedTextField(
                value = token,
                onValueChange = { token = it },
                modifier = Modifier.fillMaxWidth(),
                label = { Text("football-data.org API anahtarı") },
                singleLine = true,
                visualTransformation = PasswordVisualTransformation()
            )

            OutlinedTextField(
                value = competition,
                onValueChange = { competition = it.uppercase() },
                modifier = Modifier.fillMaxWidth(),
                label = { Text("Lig kodu (ör. PL, PD, BL1, SA)") },
                singleLine = true
            )

            Button(
                onClick = {
                    if (token.isBlank()) {
                        error = "Önce API anahtarını gir."
                    } else {
                        preferences.edit()
                            .putString("football_data_token", token.trim())
                            .apply()

                        loading = true
                        error = ""
                        loaded = false
                        scope.launch {
                            try {
                                fixtures = loadFixtures(token, competition)
                                loaded = true
                            } catch (e: Exception) {
                                error = e.message ?: "Bilinmeyen bağlantı hatası."
                            } finally {
                                loading = false
                            }
                        }
                    }
                },
                modifier = Modifier.fillMaxWidth(),
                enabled = !loading
            ) {
                Text(if (loading) "MAÇLAR ALINIYOR..." else "FİKSTÜRÜ GETİR")
            }

            Text(
                "API anahtarını football-data.org sitesinden alabilirsin. Anahtar cihazındaki uygulama verilerinde saklanır.",
                color = Muted,
                fontSize = 11.sp,
                lineHeight = 16.sp
            )
        }

        if (loading) {
            CircularProgressIndicator(color = Accent)
        }

        if (error.isNotBlank()) {
            Text(
                error,
                color = Color(0xFFFF8A80),
                fontSize = 13.sp
            )
        }

        if (loaded && fixtures.isEmpty() && error.isBlank()) {
            Text(
                "Bu lig için şu anda listelenecek yaklaşan maç bulunamadı.",
                color = Muted,
                fontSize = 13.sp
            )
        }

        if (fixtures.isNotEmpty()) {
            Text(
                "${fixtures.size} MAÇ BULUNDU",
                color = Accent,
                fontSize = 11.sp,
                fontWeight = FontWeight.Bold
            )
            fixtures.forEach { match ->
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(SurfaceDark, RoundedCornerShape(14.dp))
                        .padding(15.dp),
                    verticalArrangement = Arrangement.spacedBy(7.dp)
                ) {
                    Text(match.date, color = Muted, fontSize = 11.sp)
                    Text(
                        match.home,
                        color = White,
                        fontSize = 15.sp,
                        fontWeight = FontWeight.Bold
                    )
                    Text("VS", color = Accent, fontSize = 10.sp, fontWeight = FontWeight.Bold)
                    Text(
                        match.away,
                        color = White,
                        fontSize = 15.sp,
                        fontWeight = FontWeight.Bold
                    )
                    Text("Durum: ${match.status}", color = Muted, fontSize = 10.sp)
                }
            }
        }

        Text(
            "Veri kapsamı API planına ve seçilen lige bağlıdır. Bu ekranda henüz oran, korner, kart veya tahmin üretilmez.",
            color = Muted,
            fontSize = 11.sp,
            lineHeight = 16.sp
        )
    }
}
