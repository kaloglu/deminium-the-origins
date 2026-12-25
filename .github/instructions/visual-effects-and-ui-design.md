# Dominium - The Origins: Görsel Efektler, Renk Paletleri, İkonografik Tasarım ve UI Tasarım Rehberi

Bu belge, **Dominium - The Origins** strateji oyununda yer alan çağlar, binalar, birimler ve savaş sistemleri için Material Design 3 (M3) ve oyun tasarımı ilkelerine dayalı kapsamlı görsel ve UI standartlarını tanımlar.

---

## 1. Çağlara Göre Renk Paletleri ve Tema Dönüşümleri

Oyunun ilerleyişini ve atmosferini oyuncuya hissettirmek için her çağ, kendine özgü renk paletleri, yüzey dokuları ve dinamik tema token'ları ile desteklenir.

### 🏛️ Taş Çağı (Stone Age)
* **Atmosfer:** İlkel, ham, doğayla iç içe, sıcak toprak tonları.
* **Renk Paleti:**
  * `Primary`: `#A68A64` (Ham Ahşap / Kenevir)
  * `Secondary`: `#D4A373` (Kumsal / Toprak)
  * `Background`: `#2C221E` (Koyu Mağara Toprağı)
  * `Surface`: `#3D312A` (Kaba Kaya)
  * `Accent / Ateş Vurgusu`: `#E07A5F` (Kamp Ateşi Turuncusu)
* **UI & Materyal Dokunuşları:** Pürüzlü kenarlar, el yapımı taş ve deri dokuları, organik geçişler.

### 🏺 Klasik Çağ (Classical Age)
* **Atmosfer:** Antik medeniyetler, mermer sütunlar, bronz heykeller, zeytinlikler.
* **Renk Paleti:**
  * `Primary`: `#C19A5B` (Antik Bronz)
  * `Secondary`: `#6A8D73` (Zeytin Yeşili)
  * `Background`: `#F4F1DE` (Mermer Kırık Beyaz - Aydınlık Mod) / `#2B2D42` (Koyu Taş)
  * `Surface`: `#E9ECEF` (Cilalı Mermer)
  * `Accent`: `#D4AF37` (İmparatorluk Altını)
* **UI & Materyal Dokunuşları:** Sütun başlığı motifleri, simetrik çerçeveler, altın yaldızlı detaylar.

### 🏰 Orta Çağ (Medieval Age)
* **Atmosfer:** Şövalyeler, kale surları, meşale ışığı, demir ve kadife.
* **Renk Paleti:**
  * `Primary`: `#780000` (Kraliyet Bordosu / Kan Kırmızı)
  * `Secondary`: `#8D99AE` (Zırh Çeliği Grisi)
  * `Background`: `#121214` (Karanlık Zindan / Gece Gökyüzü)
  * `Surface`: `#2B2D42` (Şato Taş Duvarı)
  * `Accent`: `#3C096C` (Kadife Moru)
* **UI & Materyal Dokunuşları:** Gotik kemer hatları, demir perçinler, meşale parıltısı animasyonları.

### ⚙️ Endüstriyel Çağ (Industrial Age)
* **Atmosfer:** Buhar makineleri, fabrika bacaları, döküm demir, kömür ve pas.
* **Renk Paleti:**
  * `Primary`: `#1D3557` (Döküm Demir Mavisi)
  * `Secondary`: `#A7333F` (Pas Kırmızısı)
  * `Background`: `#111111` (Kömür Karası)
  * `Surface`: `#212529` (Koyu Çelik)
  * `Accent`: `#E07A5F` (Buhar / Bakır Turuncusu)
* **UI & Materyal Dokunuşları:** Dişli çark motifleri, perçinli metal paneller, buhar dumanı geçişleri.

### 🚀 Modern / Gelecek Çağı (Modern / Future Age)
* **Atmosfer:** Hologramlar, neon ışıklar, nanoteknoloji, saf enerji.
* **Renk Paleti:**
  * `Primary`: `#00B4D8` (Neon Cam Mavisi)
  * `Secondary`: `#7209B7` (Holografik Mor)
  * `Background`: `#03045E` (Siber Uzay Siyahı)
  * `Surface`: `#023E8A` (Koyu Nanoteknoloji Yüzeyi)
  * `Accent`: `#4CC9F0` (Kuantum Yeşil / Turkuaz)
* **UI & Materyal Dokunuşları:** Camморфиzm (Glassmorphism), parlak neon çizgiler, yarı saydam paneller ve yumuşak ışık sızıntıları.

---

## 2. Binaların Harita Üzerindeki Görsel Ayırt Edicilikleri

Harita üzerinde her bina, stratejik önemine ve işlevine göre net bir silüete, ölçeğe ve çağ tabanlı görsel evrime sahiptir.

| Bina Adı | İşlevi / Rolü | Harita Ölçeği | Görsel Ayırt Edicilik & Çağ Evrimi |
| :--- | :--- | :--- | :--- |
| **Şehir Merkezi (Town Center)** | İmparatorluğun kalbi, birim üretimi ve kaynak toplama merkezi. | Çok Büyük (3x3 / 4x4 hücre) | **Taş Çağı:** Saz damlı büyük çadır/mağara; **Klasik:** Sütunlu tapınak/agora; **Orta Çağ:** Surlu kale kulesi; **Endüstriyel:** Saat kuleli idari bina; **Modern:** Holografik komuta kubbesi. |
| **Oduncu Kampı (Lumber Camp)** | Odun toplama ve işleme merkezi. | Orta (2x2 hücre) | Orman kenarına konumlandırılır. Kütük yığınları, baltalar ve kereste tezgâhları ile çevrilidir. |
| **Maden (Mining Camp / Quarry)** | Altın, demir ve taş çıkarma merkezi. | Orta (2x2 hücre) | Dağ/kaya oluşumlarına yapışır. Maden ocağı girişi, raylı vagonlar ve kazma sembolleriyle belirgindir. |
| **Çiftlik (Farm)** | Gıda üretimi alanı. | Orta (3x3 hücre) | Zamanla yeşeren tarım arazileri. Taş çağında yabani otlak; klasik çağda zeytin/buğday tarlası; modern çağda dikey hidroponik seralar. |
| **Baraka (Barracks)** | Piyade (Sopalı, Mızraklı) birimleri eğitim alanı. | Büyük (3x2 hücre) | Silah rafları, eğitim alanı ve asker çadırları/koğuşları ile karakterize edilir. |
| **Okçuluk Okulu (Archery Range)** | Okçu ve arbaletçi birimleri eğitim alanı. | Büyük (3x2 hücre) | Hedef tahtaları, ok kovanları ve gözetleme kuleleri ile kolayca fark edilir. |
| **Ahır (Stable)** | Süvari ve atlı birimlerin üretim merkezi. | Büyük (3x3 hücre) | Çitlerle çevrili padoklar, saman balyaları ve ahır çatıları ile ayırt edilir. |
| **Kuşatma Atölyesi (Siege Workshop)** | Koçbaşı, mancınık gibi kuşatma makineleri üretimi. | Çok Büyük (3x3 hücre) | Büyük ahşap/metal iskeleler, dev tekerlekler, halatlar ve vinç sistemleri barındırır. |
| **Demirci (Blacksmith)** | Silah ve zırh yükseltme merkezi. | Orta (2x2 hücre) | Bacasından duman çıkan örs, kıvılcım çıkaran körük ve parlayan metal levhalarla dikkat çeker. |
| **Üniversite (University)** | Teknolojik araştırmalar ve ileri çağ geliştirme merkezi. | Çok Büyük (3x3 hücre) | Kubbeli çatılar, kütüphane rafları, teleskoplar ve bilgi sembolleriyle akademik bir silüete sahiptir. |

---

## 3. Birimlerin Ayırt Edici Simgeleri ve Görsel Efekt Göstergeleri

Birimler savaş alanında hızla ayırt edilebilmeleri için kendine özgü simgelere, silüetlere ve durum göstergelerine sahiptir. Tüm ikonlar `androidx.compose.material.icons.Icons.Rounded` veya Material Symbols setinden türetilmiştir.

### Birim Sınıfları ve Simgeleri:
1. **Sopalı / Milis (`Icons.Rounded.SportsCricket` veya `Shield`):**
   * *Görsel:* Kaba sopa veya kısa bıçak taşıyan hafif piyade.
   * *Efekt:* Hareket halindeyken toz bulutu animasyonu.
2. **Mızraklı (`Icons.Rounded.Straighten` / Mızrak motifi):**
   * *Görsel:* Uzun mızraklı, süvarilere karşı etkili birim.
   * *Efekt:* Dik duruş, mızrak ucunda hafif metalik parlama.
3. **Okçu (`Icons.Rounded.NearMe` / Ok simgesi):**
   * *Görsel:* Yay ve ok kovanı taşıyan hafif birim.
   * *Efekt:* Atış anında hafif yay gerilme yayı ve ok izi (tracer) çizgisi.
4. **Arbaletçi (`Icons.Rounded.Architecture` / Ağır menzilli):**
   * *Görsel:* Mekanik arbalet taşıyan ağır menzilli piyade.
   * *Efekt:* Kurma kolu mekanizması ve daha kalın mermi/ok yörüngesi.
5. **Tüfekçi (`Icons.Rounded.FlashOn`):**
   * *Görsel:* Barutlu tüfek taşıyan endüstriyel/modern birim.
   * *Efekt:* Ateşleme anında barut dumanı bulutu ve flaş patlaması.
6. **Süvari (`Icons.Rounded.DirectionsRun` / Atlı silüeti):**
   * *Görsel:* At üstünde zırhlı süvari birimi.
   * *Efekt:* Dörtnala koşan at ayaklarından çıkan yoğun toz ve çim sıçratma partikülleri.
7. **Kuşatma (`Icons.Rounded.PrecisionManufacturing`):**
   * *Görsel:* Koçbaşı veya mancınık gibi ağır makineler.
   * *Efekt:* Ağır tekerlek izleri, gıcırtı ve çarpışma anında moloz/taş fırlatma partikülleri.

---

## 4. Savaş Efekti Göstergeleri (Combat Effects & HUD)

Savaş anındaki etkileşimler, oyuncuya anlık geri bildirim (feedback) sağlamak için canlı görsel efektlerle desteklenir:

* **Hasar Göstergeleri (Floating Combat Text):**
  * Normal Hasar: Beyaz/Kırmızı kayan sayılar (`-15`).
  * Kritik Vuruş: Büyük, sarı/turuncu renkli, hafif yukarı zıplayan ve küçülen sayılar (`-45 ⚡`).
  * İyileştirme / Tamir: Yeşil renkli artı simgeli sayılar (`+20 💚`).
* **Zırh Bonusu ve Koruma Kalkanı:**
  * Savunma buff'ı aktifken birimin etrafında dönen mavi/altın renkli enerji kalkanı halkası (`ShieldEffect`).
* **Can Barları (Health Bars):**
  * Dinamik renk değişimi: `%100 - %60` arası **Yeşil**, `%60 - %25` arası **Sarı**, `%25 - %0` arası **Kırmızı**.
  * Sadece birim seçildiğinde veya hasar aldığında belirginleşen minimalist M3 Linear Progress Indicator tasarımı.
* **Saldırı Altındayken Yanıp Sönen Uyarı Efektleri:**
  * Bina veya birim hasar aldığında yüzeyde 0.5 saniyelik kırmızı puls (flash) efekti.
  * Ekran kenarlarında hafif kırmızı vinyet (darbe) animasyonu ve mini haritada yanıp sönen kırmızı alarm sinyali (`Red Pulse Beacon`).

---
*Bu rehber, Dominium - The Origins projesindeki tüm UI/UX ve görsel tasarım çalışmalarında kesin kaynak olarak uygulanacaktır.*
