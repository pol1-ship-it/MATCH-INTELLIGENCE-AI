# MATCH INTELLIGENCE AI

Ücretsiz, Türkçe ve açık kaynaklı futbol analiz Android uygulaması.

## Özellik hedefleri
- Çok kaynaklı futbol verisi
- Ligler, fikstür ve takım geçmişi
- Veri mevcutsa son 50 maç form analizi
- Poisson ve Dixon-Coles gol modelleri
- Elo takım derecelendirmesi
- Desteklenen bahis piyasalarında olasılık analizi
- Kupon fotoğrafı ve metin aktarımı
- Kupon risk ve korelasyon analizi
- Tahmin geçmişi ve Brier Score
- Türkçe Android arayüzü
- Otomatik bahis oynama yok

## Teknoloji
- Kotlin
- Jetpack Compose
- Material 3
- Room / SQLite (sonraki aşama)
- Tesseract4Android (OCR aşaması)
- GitHub Actions

## Veri ilkeleri
- Ücretli API zorunluluğu yoktur.
- Kaynak, zaman ve veri kapsamı gösterilir.
- Eksik veri uydurulmaz.
- Üçüncü taraf veri lisansları ayrıca geçerlidir.

## Derleme
GitHub Actions, main dalına gönderilen değişikliklerde
debug APK üretir. APK, Actions çalışma kaydındaki
Artifacts bölümünden indirilebilir.

## Lisans
MIT. Harici veri kaynaklarının kendi lisansları geçerlidir.
