# MATCH INTELLIGENCE AI

Türkçe Android futbol fikstürü, Poisson olasılık hesaplayıcısı ve yerel tahmin takip uygulaması.

## Sürüm 0.3.0
- Maç Merkezi: football-data.org v4 API anahtarıyla planlanmış maçları listeleme.
- Analiz: kullanıcının girdiği xG değerleriyle bağımsız Poisson üzerinden 1X2, 2.5 Üst ve KG Var olasılıkları.
- Güven etiketi: en yüksek 1X2 olasılığına göre yüksek (>=60%), orta (50-59%), düşük (<50%). Bu bir doğruluk garantisi değildir.
- Tahmin geçmişi: analizler cihazda saklanır; kullanıcı maç bittikten sonra gerçek 1X2 sonucunu girerek isabeti ölçebilir. Son 200 kayıt tutulur.
- Kupon Laboratuvarı: manuel seçim/oran girişi ve birleşik oran hesabı.

## Derleme
GitHub Actions `assembleDebug` çalıştırır ve `MATCH-INTELLIGENCE-AI-debug` artifact'ini üretir.

## Bilinen sınırlar
Bu uygulama ScoreGPT'nin ürünü değildir ve arayüz/kod kopyası değildir. ScoreGPT'nin resmi mağaza açıklaması ve destek sayfasında belirtilen beş AI modeli, model uzlaşması, canlı skorlar, AI maç özetleri, sakatlık/hava/taktik bağlamı ve herkese açık model performans panosu bu projede henüz bulunmaz. Bu sürüm bunları varmış gibi göstermez. Şu an yalnızca tek bir Poisson matematik modeli vardır; xG kullanıcı tarafından girilir. Canlı oranlar, OCR, Nesine aktarımı, korner/kart/oyuncu piyasaları, otomatik sonuç çekme, Brier Score ve model kalibrasyonu henüz yoktur.

football-data.org anahtarı SharedPreferences içinde şifrelenmeden saklanır. API anahtarını paylaşmayın. Veri kaynağı/plan kapsamı değişebilir. Otomatik bahis oynama yoktur.
