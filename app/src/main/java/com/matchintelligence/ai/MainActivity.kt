package com.matchintelligence.ai

import android.os.Bundle
import kotlin.math.pow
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
                    2 -> AnalysisScreen()
                    3 -> CouponScreen()
                    else -> HistoryScreen()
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
                    "Poisson istatistik motoru hazır · xG girişi gerekli",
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
            "İstatistiksel Model",
            "Kullanıcı xG verisiyle Poisson gol olasılıkları"
        )
        ModuleCard(
            "▤",
            "Kupon Laboratuvarı",
            "Manuel seçim girişi ve birleşik oran hesabı"
        )
        ModuleCard(
            "◷",
            "Tahmin Performansı",
            "Kayıtlı tahminler ve kullanıcı sonuç girişi"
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


private fun poissonProbability(lambda: Double, goals: Int): Double {
    var factorial = 1.0
    for (n in 1..goals) factorial *= n.toDouble()
    return kotlin.math.exp(-lambda) * lambda.pow(goals.toDouble()) / factorial
}

private data class ModelResult(val home: Double, val draw: Double, val away: Double, val over25: Double, val btts: Double)

private fun runPoisson(homeXg: Double, awayXg: Double): ModelResult {
    val h = (0..15).map { poissonProbability(homeXg, it) }
    val a = (0..15).map { poissonProbability(awayXg, it) }
    var home = 0.0; var draw = 0.0; var away = 0.0; var over = 0.0; var btts = 0.0
    for (i in 0..15) for (j in 0..15) {
        val p = h[i] * a[j]
        if (i > j) home += p else if (i == j) draw += p else away += p
        if (i + j >= 3) over += p
        if (i > 0 && j > 0) btts += p
    }
    return ModelResult(home, draw, away, over, btts)
}

private fun percent(v: Double) = String.format(java.util.Locale.US, "%.1f%%", v * 100.0)

private data class SavedPrediction(
    val id: Long,
    val homeName: String,
    val awayName: String,
    val home: Double,
    val draw: Double,
    val away: Double,
    val over25: Double,
    val btts: Double,
    val actual: String?
)

private const val HISTORY_PREFS = "match_intelligence_history"
private const val HISTORY_KEY = "predictions"

private fun readPredictionHistory(context: Context): List<SavedPrediction> {
    val raw = context.getSharedPreferences(HISTORY_PREFS, Context.MODE_PRIVATE)
        .getString(HISTORY_KEY, "[]") ?: "[]"
    return try {
        val array = org.json.JSONArray(raw)
        buildList {
            for (i in 0 until array.length()) {
                val item = array.getJSONObject(i)
                add(SavedPrediction(
                    id = item.optLong("id"),
                    homeName = item.optString("homeName"),
                    awayName = item.optString("awayName"),
                    home = item.optDouble("home"),
                    draw = item.optDouble("draw"),
                    away = item.optDouble("away"),
                    over25 = item.optDouble("over25"),
                    btts = item.optDouble("btts"),
                    actual = item.optString("actual").takeIf { it.isNotBlank() }
                ))
            }
        }.sortedByDescending { it.id }
    } catch (_: Exception) { emptyList() }
}

private fun writePredictionHistory(context: Context, records: List<SavedPrediction>) {
    val array = org.json.JSONArray()
    records.take(200).forEach { record ->
        array.put(org.json.JSONObject().apply {
            put("id", record.id)
            put("homeName", record.homeName)
            put("awayName", record.awayName)
            put("home", record.home)
            put("draw", record.draw)
            put("away", record.away)
            put("over25", record.over25)
            put("btts", record.btts)
            put("actual", record.actual ?: "")
        })
    }
    context.getSharedPreferences(HISTORY_PREFS, Context.MODE_PRIVATE)
        .edit().putString(HISTORY_KEY, array.toString()).apply()
}

private fun savePrediction(context: Context, homeName: String, awayName: String, model: ModelResult) {
    val current = readPredictionHistory(context)
    val record = SavedPrediction(
        id = System.currentTimeMillis(), homeName = homeName, awayName = awayName,
        home = model.home, draw = model.draw, away = model.away,
        over25 = model.over25, btts = model.btts, actual = null
    )
    writePredictionHistory(context, listOf(record) + current)
}

private fun setPredictionOutcome(context: Context, id: Long, outcome: String): List<SavedPrediction> {
    val updated = readPredictionHistory(context).map {
        if (it.id == id) it.copy(actual = outcome) else it
    }
    writePredictionHistory(context, updated)
    return updated
}

private fun confidenceLabel(probability: Double): String = when {
    probability >= 0.60 -> "YÜKSEK GÜVEN"
    probability >= 0.50 -> "ORTA GÜVEN"
    else -> "DÜŞÜK GÜVEN"
}

@Composable
private fun AnalysisScreen() {
    val context = LocalContext.current
    var homeName by remember { mutableStateOf("Ev sahibi") }
    var awayName by remember { mutableStateOf("Deplasman") }
    var homeXg by remember { mutableStateOf("1.50") }
    var awayXg by remember { mutableStateOf("1.10") }
    var result by remember { mutableStateOf<ModelResult?>(null) }
    var error by remember { mutableStateOf("") }
    Column(Modifier.fillMaxWidth().padding(18.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
        Text("İSTATİSTİKSEL ANALİZ", color = Accent, fontSize = 11.sp, fontWeight = FontWeight.Bold)
        Text("Poisson gol modeli", color = White, fontSize = 24.sp, fontWeight = FontWeight.Bold)
        Text("Beklenen gol (xG) değerlerini girerek yaklaşık olasılıkları hesapla. xG değerleri kullanıcı girdisidir; gerçek takım verisi değildir.", color = Muted, fontSize = 13.sp)
        OutlinedTextField(homeName, { homeName = it }, Modifier.fillMaxWidth(), label = { Text("Ev sahibi") }, singleLine = true)
        OutlinedTextField(awayName, { awayName = it }, Modifier.fillMaxWidth(), label = { Text("Deplasman") }, singleLine = true)
        OutlinedTextField(homeXg, { homeXg = it }, Modifier.fillMaxWidth(), label = { Text("Ev sahibi xG (0–5)") }, singleLine = true)
        OutlinedTextField(awayXg, { awayXg = it }, Modifier.fillMaxWidth(), label = { Text("Deplasman xG (0–5)") }, singleLine = true)
        Button(onClick = {
            val h = homeXg.replace(',', '.').toDoubleOrNull(); val a = awayXg.replace(',', '.').toDoubleOrNull()
            if (h == null || a == null || h !in 0.0..5.0 || a !in 0.0..5.0 || homeName.isBlank() || awayName.isBlank()) {
                error = "Takım adları boş olamaz; xG değerleri 0 ile 5 arasında olmalı."; result = null
            } else {
                error = ""
                val calculated = runPoisson(h, a)
                result = calculated
                savePrediction(context, homeName.trim(), awayName.trim(), calculated)
            }
        }, modifier = Modifier.fillMaxWidth()) { Text("OLASILIKLARI HESAPLA VE KAYDET") }
        if (error.isNotBlank()) Text(error, color = Color(0xFFFF8A80))
        result?.let { m ->
            val top = maxOf(m.home, m.draw, m.away)
            val pick = when (top) { m.home -> "1 • ${homeName}"; m.draw -> "X • Beraberlik"; else -> "2 • ${awayName}" }
            Column(Modifier.fillMaxWidth().background(SurfaceDark, RoundedCornerShape(16.dp)).padding(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                Text("$homeName – $awayName", color = White, fontWeight = FontWeight.Bold)
                Text("En yüksek 1X2 olasılığı: $pick", color = Accent, fontWeight = FontWeight.Bold)
                Text("${confidenceLabel(top)} · ${percent(top)}", color = Muted, fontSize = 11.sp)
                Divider(color = SurfaceLight)
                ResultLine("1 • Ev sahibi", percent(m.home)); ResultLine("X • Beraberlik", percent(m.draw)); ResultLine("2 • Deplasman", percent(m.away))
                Divider(color = SurfaceLight)
                ResultLine("2.5 Üst", percent(m.over25)); ResultLine("Karşılıklı gol", percent(m.btts))
                Text("Matematiksel gerekçe: olasılıklar girilen iki xG değeriyle bağımsız Poisson skor dağılımından hesaplandı.", color = Muted, fontSize = 11.sp)
            }
        }
        Text("Güven etiketi yalnızca en yüksek 1X2 olasılığına göre sınıflandırmadır; doğruluk garantisi değildir. Beş ayrı AI modeli veya canlı takım verisi bu sürümde bağlı değildir.", color = Muted, fontSize = 11.sp)
    }
}

@Composable
private fun ResultLine(label: String, value: String) {
    Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
        Text(label, color = Muted, fontSize = 13.sp); Text(value, color = Accent, fontWeight = FontWeight.Bold)
    }
}

@Composable
private fun CouponScreen() {
    var raw by remember { mutableStateOf("Ev sahibi kazanır | 1.80\n2.5 Üst | 1.65") }
    val picks = remember(raw) { raw.lines().mapNotNull { line ->
        val parts = line.split('|'); val odd = parts.lastOrNull()?.trim()?.replace(',', '.')?.toDoubleOrNull()
        if (parts.size < 2 || odd == null || odd <= 1.0 || odd > 1000.0) null else (parts.dropLast(1).joinToString("|").trim() to odd)
    } }
    val combined = picks.fold(1.0) { acc, pick -> acc * pick.second }
    Column(Modifier.fillMaxWidth().padding(18.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
        Text("KUPON LABORATUVARI", color = Accent, fontSize = 11.sp, fontWeight = FontWeight.Bold)
        Text("Oran hesaplayıcı", color = White, fontSize = 24.sp, fontWeight = FontWeight.Bold)
        Text("Her satıra Seçim açıklaması | Ondalık oran biçiminde giriş yap.", color = Muted, fontSize = 13.sp)
        OutlinedTextField(raw, { raw = it }, Modifier.fillMaxWidth().heightIn(min = 150.dp), label = { Text("Kupon seçimleri") })
        Column(Modifier.fillMaxWidth().background(SurfaceDark, RoundedCornerShape(16.dp)).padding(16.dp), verticalArrangement = Arrangement.spacedBy(9.dp)) {
            Text("${picks.size} GEÇERLİ SEÇİM", color = Accent, fontWeight = FontWeight.Bold, fontSize = 11.sp)
            picks.forEachIndexed { i, pick -> ResultLine("${i + 1}. ${pick.first}", String.format(java.util.Locale.US, "%.2f", pick.second)) }
            Divider(color = SurfaceLight)
            ResultLine("Birleşik oran", if (picks.isEmpty()) "—" else String.format(java.util.Locale.US, "%.2f", combined))
            ResultLine("Oranın ima ettiği ham olasılık", if (picks.isEmpty()) "—" else percent(1.0 / combined))
        }
        Text("Bu yalnızca oran matematiğidir; gerçek kazanma olasılığı, marj ve seçim korelasyonu hesaplanmaz. Görsel OCR ve Nesine kupon aktarımı henüz yoktur.", color = Muted, fontSize = 11.sp)
    }
}

@Composable
private fun HistoryScreen() {
    val context = LocalContext.current
    var records by remember { mutableStateOf(readPredictionHistory(context)) }
    val settled = records.filter { it.actual != null }
    val correct = settled.count { record ->
        val predicted = when (maxOf(record.home, record.draw, record.away)) {
            record.home -> "1"; record.draw -> "X"; else -> "2"
        }
        predicted == record.actual
    }
    Column(Modifier.fillMaxWidth().padding(18.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
        Text("TAHMİN PERFORMANSI", color = Accent, fontSize = 11.sp, fontWeight = FontWeight.Bold)
        Text("Geçmiş ve doğrulama", color = White, fontSize = 24.sp, fontWeight = FontWeight.Bold)
        Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            Column(Modifier.weight(1f).background(SurfaceDark, RoundedCornerShape(14.dp)).padding(13.dp)) {
                Text("KAYIT", color = Muted, fontSize = 10.sp); Text("${records.size}", color = White, fontSize = 22.sp, fontWeight = FontWeight.Bold)
            }
            Column(Modifier.weight(1f).background(SurfaceDark, RoundedCornerShape(14.dp)).padding(13.dp)) {
                Text("SONUÇLANAN", color = Muted, fontSize = 10.sp); Text("${settled.size}", color = White, fontSize = 22.sp, fontWeight = FontWeight.Bold)
            }
            Column(Modifier.weight(1f).background(SurfaceDark, RoundedCornerShape(14.dp)).padding(13.dp)) {
                Text("İSABET", color = Muted, fontSize = 10.sp); Text(if (settled.isEmpty()) "—" else percent(correct.toDouble() / settled.size), color = Accent, fontSize = 22.sp, fontWeight = FontWeight.Bold)
            }
        }
        Text("Maç sonucu kesinleştiğinde gerçek 1X2 sonucunu seçerek tahmini doğrula. İsabet oranı yalnızca sonuç girilmiş kayıtlar üzerinden hesaplanır.", color = Muted, fontSize = 12.sp)
        if (records.isEmpty()) {
            Text("Henüz kayıt yok. Analiz sekmesinde olasılık hesapladığında tahmin burada saklanır.", color = White, fontSize = 14.sp)
        }
        records.forEach { record ->
            Column(Modifier.fillMaxWidth().background(SurfaceDark, RoundedCornerShape(15.dp)).padding(14.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                Text("${record.homeName} – ${record.awayName}", color = White, fontWeight = FontWeight.Bold)
                ResultLine("1 / X / 2", "${percent(record.home)} · ${percent(record.draw)} · ${percent(record.away)}")
                ResultLine("2.5 Üst / KG", "${percent(record.over25)} / ${percent(record.btts)}")
                if (record.actual == null) {
                    Text("Gerçek sonuç girilmedi", color = Muted, fontSize = 11.sp)
                    Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        listOf("1", "X", "2").forEach { outcome ->
                            OutlinedButton(onClick = { records = setPredictionOutcome(context, record.id, outcome) }, modifier = Modifier.weight(1f)) { Text(outcome) }
                        }
                    }
                } else {
                    val predicted = when (maxOf(record.home, record.draw, record.away)) { record.home -> "1"; record.draw -> "X"; else -> "2" }
                    val hit = predicted == record.actual
                    Text("Gerçek sonuç: ${record.actual} · Tahmin: $predicted · ${if (hit) "İSABET" else "İSABET DEĞİL"}", color = if (hit) Accent else Color(0xFFFF8A80), fontSize = 12.sp, fontWeight = FontWeight.Bold)
                }
            }
        }
        Text("Not: Bu kayıtlar cihazda yerel olarak saklanır. Sonuçları kullanıcı girer; otomatik sonuç doğrulama ve Brier Score henüz eklenmedi.", color = Muted, fontSize = 11.sp)
    }
}
