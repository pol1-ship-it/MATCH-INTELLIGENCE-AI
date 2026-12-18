package com.matchintelligence.ai

import android.os.Bundle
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
                    1 -> PlaceholderScreen(
                        "Maç Merkezi",
                        "Futbol ligleri ve fikstürler burada toplanacak.",
                        "Henüz veri kaynağı bağlanmadı."
                    )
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
