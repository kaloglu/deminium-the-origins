# Türkler ve İngilizler - L3 (Gazi) Seviyesi Askeri Üretim Süreleri Karşılaştırmalı Tablo Analizi

Bu belge, **Dominium - The Origins** projesinde **Türkler** ve **İngilizler** medeniyetlerinin L3 (Gazi / Seçkin) seviyesindeki askeri birim üretim sürelerini, ırk bonusları, Demirci yerleşim bonusları (çağlara göre) ve Üniversite araştırmaları katsayılarıyla birlikte karşılaştırmalı olarak analiz eder.

---

## 🏛️ Medeniyet Bonusları ve Çarpan Parametreleri

### 1. **Türkler (Turks)**
- **Demirci Etrafı Bonusu (Çağlara Göre):**
  - **2. ve 3. Çağ:** **`0.80`** çarpanı (%20 hızlanma).
  - **4. Çağ:** **`0.70`** çarpanı (%30 hızlanma).
  - *Not:* L3 (Gazi) seviyesi 3. Çağ'a denk geldiği için bu analizde temel Demirci çarpanı **`0.80`** olarak baz alınmıştır. 4. Çağda bu oran **`0.70`**'e düşmektedir.
- **Üniversite Araştırmaları (L3 / 3. Çağ için):**
  - **Kuşatma Birimleri:** **`0.95`** çarpanı (%5 ek hızlanma).
  - **Barutlu Birimler:** **`0.90`** çarpanı (%10 ek hızlanma).
  - **Atlı Birimler:** **`0.90`** çarpanı (%10 ek hızlanma).
  - **Bileşik Çarpan Örnekleri (3. Çağ / L3):**
    - Atlılar: $0.80 \times 0.90 = \mathbf{0.72}$
    - Barutlular: $0.80 \times 0.90 = \mathbf{0.72}$
    - Kuşatma: $0.80 \times 0.95 = \mathbf{0.76}$
    - Piyade / Okçu: $0.80 \times 1.0 = \mathbf{0.80}$
  - *4. Çağda Bileşik Çarpan Örnekleri ($0.70$ baz alınarak):*
    - Atlılar / Barutlular: $0.70 \times 0.90 = \mathbf{0.63}$
    - Kuşatma: $0.70 \times 0.95 = \mathbf{0.665}$
    - Piyade / Okçu: $0.70 \times 1.0 = \mathbf{0.70}$

### 2. **İngilizler (English / Britons)**
- **Okçu / Kale Üretim Bonusu:** Okçuluk menzili ve kalelerden üretilen birimlerde **`0.65`** çarpanı (%35 hızlanma).
- **Üniversite Araştırmaları:**
  - **Kuşatma Birimleri:** **`0.95`** çarpanı (Kuşatma Mühendisliği).
  - **Okçu Birimler:** Okçu özel bonusu ile bileşik $0.65 \times 0.90 = \mathbf{0.585}$ (Üniversite araştırmasız **$0.65$**).
  - **Diğer Sınıflar:** Standart veya ilgili bina/üniversite araştırma katsayıları.

---

## 📊 L3 (Gazi) Seviyesi (3. Çağ) Karşılaştırmalı Üretim Süreleri Tablosu

| Birim Adı | Askeri Sınıfı | Standart L3 Süresi | Türkler L3 Süresi (Demirci 0.80 + Üniversite) | İngilizler L3 Süresi (Okçu/Kale + Üniversite) | Hız Farkı Analizi (Türkler vs İngilizler) |
| :--- | :--- | :---: | :---: | :---: | :--- |
| **Sopalı** | Piyade | 5.00 sn | **4.00 sn** ($5.00 \times 0.80$) | **5.00 sn** (Nötr) | Türkler %20 daha hızlı |
| **Mızraklı** | Piyade | 8.11 sn | **6.49 sn** ($8.11 \times 0.80$) | **8.11 sn** (Nötr) | Türkler %20 daha hızlı |
| **Okçu** | Menzilli / Okçu | 8.79 sn | **7.03 sn** ($8.79 \times 0.80$) | **5.14 sn** ($8.79 \times 0.585$) / **5.71 sn** ($8.79 \times 0.65$) | İngilizler daha hızlı okçu üretir |
| **Hafif Atlı** | Süvari | 12.87 sn | **9.27 sn** ($12.87 \times 0.72$) | **12.87 sn** (Nötr) | Türkler %28 daha hızlı |
| **Ağır Atlı** | Süvari | 17.30 sn | **12.46 sn** ($17.30 \times 0.72$) | **17.30 sn** (Nötr) | Türkler %28 daha hızlı |
| **Tüfekli** | Barutlu / Menzilli | 14.13 sn | **10.17 sn** ($14.13 \times 0.72$) | **14.13 sn** (Nötr) | Türkler %28 daha hızlı |
| **Koçbaşı** | Kuşatma | 31.54 sn | **23.97 sn** ($31.54 \times 0.76$) | **29.96 sn** ($31.54 \times 0.95$) | Türkler daha hızlı |
| **Katapult** | Kuşatma | 55.11 sn | **41.88 sn** ($55.11 \times 0.76$) | **52.35 sn** ($55.11 \times 0.95$) | Türkler daha hızlı |
| **Mancınık** | Kuşatma | 65.93 sn | **50.11 sn** ($65.93 \times 0.76$) | **62.63 sn** ($65.93 \times 0.95$) | Türkler daha hızlı |
| **Top** | Kuşatma / Barutlu | 59.80 sn | **43.06 sn** ($59.80 \times 0.72$) | **56.81 sn** ($59.80 \times 0.95$) | Türkler barut/kuşatma sinerjisiyle hızlı |

---

## 🔍 Detaylı Değerlendirme ve Taktiksel Çıkarımlar

1. **Türklerin Çağ Bazlı Demirci Bonusu Dengesi:**
   - Türkler için Demirci etrafı yerleşim bonusu **2. ve 3. Çağ'da `0.80`** (%20 hızlanma), **4. Çağ'da ise `0.70`** (%30 hızlanma) olarak kademelendirilmiştir.
   - Bu sayede 3. Çağ'da (L3 / Gazi seviyesi) dengeli bir başlangıç avantajı sağlanırken, 4. Çağ'da ulaşılan `0.70` oranıyla end-game aşamasında askeri üretim kapasitesi doruk noktasına ulaşmaktadır.

2. **İngilizlerin Okçu Uzmanlığı:**
   - İngilizler için belirlenen **`0.65`** okçu özel bonus çarpanı (üniversite araştırması ile bileşik **`0.585`**), İngiliz okçularının L3 (Gazi) seviyesinde Türklerin 3. Çağ bonusuna ($0.80$) kıyasla çok daha hızlı üretilmesini sağlar.
   - Bu durum, İngiliz medeniyetine okçu ve kale tabanlı stratejilerde üstünlük kazandırırken, Türk medeniyeti genel süvari, barutlu ve kuşatma birimlerindeki esnek kademeli bonuslarıyla öne çıkmaktadır.
