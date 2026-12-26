# Kuşatma Birimleri (Siege) Talimatları

## 🏰 Genel Bakış
Kuşatma birimleri (`SiegeUnit`), savunma yapılarını, surları ve kaleleri yok etmek üzere tasarlanmış, özel amaçlı ağır muharebe araçlarıdır.

## ⚔️ Çağlara Göre Özellikler ve Savaş Rolleri
1. **Bronz / Orta Çağ - Koçbaşı ve Mancınık (Battering Ram & Catapult):**
   - *Koçbaşı:* Ahşap kapıları ve duvarları doğrudan darbeyle yıkar; içindeki piyadeleri koruyabilir.
   - *Mancınık:* Uzaktan devasa kayalar fırlatark toplu piyade gruplarını ve sur üstü okçularını ezer.
2. **Endüstri Çağı - Topçu Birliği ve Havvan (Cannon & Mortar):**
   - *Özellikler:* Barut ve top mermisi kullanarak çok uzun mesafelerden yıkıcı patlayıcı hasar verir.
3. **Gelecek Çağı - Plazma Kuşatma Bataryası (Plasma Siege Battery):**
   - *Özellikler:* Enerji tabanlı tahrip gücü, binalara karşı kritik hasar çarpanı.

## 🛡️ Taktiksel Zayıflıklar ve Avantajlar
- **Avantaj:** Surlar and binalar üzerinde mutlak yıkıcı güç; tek vuruşta tahkimatları düşürme kapasitesi.
- **Dezavantaj:** Aşırı yavaş hareket hızı, korumasız kaldıklarında süvari ve piyadeler tarafından kolayca imha edilebilirler.

## 🎖️ Askeri Birim Terfi ve Ünvan İsimlendirmeleri
Kuşatma mürettebatı ve birimleri terfi ettirildikçe şu unvanları alırlar:
- **Seviye 0 (Temel):** Saha Kuşatma Ekibi
- **Seviye 1:** `Kıdemli`
- **Seviye 2:** `Usta`
- **Seviye 3:** `Seçkin`
- **Seviye 4:** `Gazi`
- **Seviye 5:** `Seçkin Muhafız`

## ⏱️ Kaynak Maliyetine Dayalı Birim Eğitim Süresi ve Hızlanma Formülü
Kuşatma birimlerinin eğitim süresi, güncellenmiş kaynak maliyeti ve süre katsayılarına göre hesaplanır:
- **Kaynak Başı Süre Katsayıları**:
  - 1 birim Yemek (Et) = **0.04 saniye** ekler.
  - 1 birim Odun = **0.216 saniye** ekler (örn. 10 odun = 2.16 sn, 50 odun = 10.8 sn).
  - 1 birim Altın / Taş = **0.02 saniye** ekler.

### 🚀 Her 3 Kademe Terfi/Geliştirme İle Eğitim Hızı Artışı Formülü
Kuşatma atölyesinde yapılan **her 3 kademe terfi/geliştirme** ile kuşatma makinelerinin üretim hızı kaynak kompozisyonuna göre hızlanır:
- Yemek (Et) bileşeni başına **%0.8 daha hızlı** üretilir.
- Odun bileşeni başına **%0.3 daha hızlı** üretilir.
- Altın bileşeni başına **%0.1 daha hızlı** üretilir.
- Taş bileşeni başına **%0.1 daha hızlı** üretilir.

### 📊 Örnek Hesaplama (Katapult Birimi)
- **Katapult Maliyeti:** 250 Odun, 300 Altın.
- **Temel Süre:** Odun ($250 \times 0.216 = 54\text{ sn}$) + Altın ($300 \times 0.02 = 6\text{ sn}$) = **60 saniye**.
- **3 Kademe Terfi Sonrası Hızlanma:**
  - Odun katkısı: $250 \times 0.003 = 0.75$ (%75)
  - Altın katkısı: $300 \times 0.001 = 0.3$ (%30)
  - Toplam Hızlanma: $\%105$ ($2.05$ kat).
- **Yeni Eğitim Süresi:** $60 / 2.05 \approx \mathbf{29.27\text{ saniye}}$.

- **Birim Maliyetleri ve Hedef Eğitim Süreleri**:
  - **Koçbaşı**: 160 Odun(34.56sn) -> (34.56sn)
  - **Katapult**: 250 Odun(54sn), 300 Altın(6sn) -> (60sn)
  - **Mancınık**: 300 Odun(64.8sn), 350 Altın(7sn) -> (71.8sn)
  - **Top**: 350 Taş(7sn), 200 Odun(43.2sn), 700 Altın(14sn) -> (64.2sn)
