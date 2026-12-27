# Türkler ve İngilizler - L3 (Gazi) Seviyesi Askeri Üretim Süreleri Karşılaştırmalı Tablo Analizi

Bu belge, **Dominium - The Origins** projesinde **Türkler** ve **İngilizler** medeniyetlerinin L3 (Gazi / Seçkin) seviyesindeki askeri birim üretim sürelerini, ırk bonusları, Demirci yerleşim bonusları ve Üniversite araştırmaları katsayılarıyla birlikte karşılaştırmalı olarak analiz eder.

---

## 🏛️ Medeniyet Bonusları ve Çarpan Parametreleri

### 1. **Türkler (Turks)**
- **Demirci Etrafı Bonusu:** Tüm askeri binalarda ve üretim hızında **`0.70`** çarpanı (%30 hızlanma).
- **Üniversite Araştırmaları:**
  - **Kuşatma Birimleri:** **`0.95`** çarpanı (%5 ek hızlanma).
  - **Barutlu Birimler:** **`0.90`** çarpanı (%10 ek hızlanma).
  - **Atlı Birimler:** **`0.90`** çarpanı (%10 ek hızlanma).
  - **Bileşik Çarpan Örnekleri:**
    - Atlılar: $0.70 \times 0.90 = \mathbf{0.63}$
    - Barutlular: $0.70 \times 0.90 = \mathbf{0.63}$
    - Kuşatma: $0.70 \times 0.95 = \mathbf{0.665}$
    - Piyade / Okçu: $0.70 \times 1.0 = \mathbf{0.70}$

### 2. **İngilizler (English / Britons)**
- **Okçu / Kale Üretim Bonusu:** Okçuluk menzili ve kalelerden üretilen birimlerde **`0.80`** çarpanı (%20 hızlanma).
- **Üniversite Araştırmaları:**
  - **Kuşatma Birimleri:** **`0.95`** çarpanı (Kuşatma Mühendisliği).
  - **Okçu Birimler:** Okçu bonusu ile bileşik **$0.80 \times 0.90 = \mathbf{0.72}$**.
  - **Diğer Sınıflar:** Standart veya ilgili bina/üniversite araştırma katsayıları.

---

## 📊 L3 (Gazi) Seviyesi Karşılaştırmalı Üretim Süreleri Tablosu

| Birim Adı | Askeri Sınıfı | Standart L3 Süresi | Türkler L3 Süresi (Demirci + Üniversite) | İngilizler L3 Süresi (Okçu/Kale + Üniversite) | Hız Farkı Analizi (Türkler vs İngilizler) |
| :--- | :--- | :---: | :---: | :---: | :--- |
| **Sopalı** | Piyade | 5.00 sn | **3.50 sn** ($5.00 \times 0.70$) | **5.00 sn** (Nötr) | Türkler %30 daha hızlı |
| **Mızraklı** | Piyade | 8.11 sn | **5.68 sn** ($8.11 \times 0.70$) | **8.11 sn** (Nötr) | Türkler %30 daha hızlı |
| **Okçu** | Menzilli / Okçu | 8.79 sn | **6.15 sn** ($8.79 \times 0.70$) | **6.33 sn** ($8.79 \times 0.72$) | Türkler hafifçe daha hızlı |
| **Hafif Atlı** | Süvari | 12.87 sn | **8.11 sn** ($12.87 \times 0.63$) | **12.87 sn** (Nötr) | Türkler %37 daha hızlı |
| **Ağır Atlı** | Süvari | 17.30 sn | **10.90 sn** ($17.30 \times 0.63$) | **17.30 sn** (Nötr) | Türkler %37 daha hızlı |
| **Tüfekli** | Barutlu / Menzilli | 14.13 sn | **8.90 sn** ($14.13 \times 0.63$) | **14.13 sn** (Nötr) | Türkler %37 daha hızlı |
| **Koçbaşı** | Kuşatma | 31.54 sn | **20.97 sn** ($31.54 \times 0.665$) | **29.96 sn** ($31.54 \times 0.95$) | Türkler daha hızlı |
| **Katapult** | Kuşatma | 55.11 sn | **36.65 sn** ($55.11 \times 0.665$) | **52.35 sn** ($55.11 \times 0.95$) | Türkler daha hızlı |
| **Mancınık** | Kuşatma | 65.93 sn | **43.84 sn** ($65.93 \times 0.665$) | **62.63 sn** ($65.93 \times 0.95$) | Türkler daha hızlı |
| **Top** | Kuşatma / Barutlu | 59.80 sn | **37.67 sn** ($59.80 \times 0.63$) | **56.81 sn** ($59.80 \times 0.95$) | Türkler barut/kuşatma sinerjisiyle çok hızlı |

---

## 🔍 Detaylı Değerlendirme ve Taktiksel Çıkarımlar

1. **Türklerin Üstünlüğü:**
   - Demirci etrafı yerleşim bonusunun (`0.70`) tüm askeri binalara ve birimlere baz çarpan olarak etki etmesi, Türk medeniyetini her sınıf birimde (piyade, süvari, okçu, kuşatma, barutlu) doğrudan en hızlı üretim yapan medeniyet konumuna getirmektedir.
   - Atlı ve barutlu birimlerde ek Üniversite araştırması (`0.90`) ile çarpan $0.63$'e düşmekte, bu da L3 (Gazi) seviyesinde atlı ve tüfekli/topçu birliklerinin olağanüstü seri üretilmesini sağlamaktadır.

2. **İngilizlerin Uzmanlık Alanı:**
   - İngilizler, okçu birimlerinde ve kalelerden üretilen birimlerde sağladıkları güçlü bonus (`0.80`) ve üniversite teknolojileriyle okçu odaklı kompozisyonlarda yüksek verimlilik sunar.
   - Kuşatma sınıfında Kuşatma Mühendisliği (`0.95`) ile standart üretim süresine göre hafif bir iyileştirme sağlansa da, genel askeri üretim hızı bakımından Türklerin Demirci etrafı sinerjisinin gerisinde kalmaktadır.
