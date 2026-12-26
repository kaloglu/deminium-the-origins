# Ağır Araç ve Gelecek Çağ Birimleri (Vehicle) Talimatları

## 🚀 Genel Bakış
Endüstri Çağı ve özellikle Gelecek Çağ'da (`Future Age`) devreye giren ağır araçlar, tanklar ve hava araçlardır. Savaş alanının kaderini belirleyen yıkıcı güçlerdir.

## ⚙️ Birim Türleri
1. **Zırhlı Tank (Armored Tank):** Yüksek sağlık ve yıkıcı top atışlarıyla binaları ve piyadeleri yok eder.
2. **Saldırı Uçağı / Drone (Air Drone):** Haritada engellerin üzerinden uçarak hızlı keşif ve hava saldırısı gerçekleştirir.
3. **Lazer / Plazma Birimi:** Gelecek Çağ'ın teknolojik zirvesi olan yüksek enerjili silahlarla donatılmış piyade/araç hibrit birimi.

## 🛠️ Üretim ve Maliyet
- Yüksek miktarda Altın, Taş ve özel enerji kaynakları gerektirir. Fabrika veya İleri Araştırma Merkezi binalarından üretilir.

## 🎖️ Askeri Birim Terfi ve Ünvan İsimlendirmeleri
Ağır araç ve gelecek çağ birlikleri terfi ettirildikçe şu unvanları alırlar:
- **Seviye 0 (Temel):** Standart Üretim Model
- **Seviye 1:** `Kıdemli`
- **Seviye 2:** `Usta`
- **Seviye 3:** `Seçkin`
- **Seviye 4:** `Gazi`
- **Seviye 5:** `Seçkin Muhafız`

## ⏱️ Kaynak Maliyetine Dayalı Birim Eğitim Süresi ve Hızlanma Formülü
Ağır araç ve gelecek çağ birimlerinin eğitim süresi, güncellenmiş kaynak maliyeti ve süre katsayılarına göre hesaplanır:
- **Kaynak Başı Süre Katsayıları**:
  - 1 birim Yemek (Et) = **0.04 saniye** ekler.
  - 1 birim Odun = **0.216 saniye** ekler (örn. 10 odun = 2.16 sn, 50 odun = 10.8 sn).
  - 1 birim Altın / Taş = **0.02 saniye** ekler.

### 🚀 Her 3 Kademe Terfi/Geliştirme İle Eğitim Hızı Artışı Formülü
Fabrika ve ileri tesislerde yapılan **her 3 kademe terfi/geliştirme** ile ağır araçların üretim hızı kaynak kompozisyonuna göre hızlanır:
- Yemek (Et) bileşeni başına **%0.8 daha hızlı** üretilir.
- Odun bileşeni başına **%0.3 daha hızlı** üretilir.
- Altın bileşeni başına **%0.1 daha hızlı** üretilir.
- Taş bileşeni başına **%0.1 daha hızlı** üretilir.

### 📊 Örnek Hesaplama (Zırhlı Tank Birimi)
- **Zırhlı Tank Maliyeti:** 400 Odun, 200 Altın.
- **Temel Süre:** Odun ($400 \times 0.216 = 86.4\text{ sn}$) + Altın ($200 \times 0.02 = 4\text{ sn}$) = **90.4 saniye**.
- **3 Kademe Terfi Sonrası Hızlanma:**
  - Odun katkısı: $400 \times 0.003 = 1.2$ (%120)
  - Altın katkısı: $200 \times 0.001 = 0.2$ (%20)
  - Toplam Hızlanma: $\%140$ ($2.4$ kat).
- **Yeni Eğitim Süresi:** $90.4 / 2.4 \approx \mathbf{37.67\text{ saniye}}$.

- **Birim Maliyetleri ve Hedef Eğitim Süreleri**:
  - **Zırhlı Tank**: 400 Odun(86.4sn), 200 Altın(4sn) -> (90.4sn)
  - **Saldırı Drone**: 250 Odun(54sn), 300 Altın(6sn) -> (60sn)
