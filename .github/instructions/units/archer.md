# Okçu Birimleri (Archer) Talimatları

## 🏹 Genel Bakış
Okçu birimleri (`ArcherUnit`), düşmanla doğrudan göğüs göğüse çatışmaya girmeden uzaktan hasar veren, düşük zırhlı ancak yüksek atış kapasitesine sahip taktiksel menzilli birliklerdir.

## ⚔️ Çağlara Göre Özellikler ve Savaş Rolleri
1. **Taş / Bronz Çağı - İlkel Okçu (Primitive Archer):**
   - *Özellikler:* Düşük maliyet, ahşap yay, hafif piyadelere karşı etkili.
   - *Rol:* Erken dönem üs savunması ve vahşi hayvan avı.
2. **Orta Çağ - Arbaletçi ve Uzun Yaylı (Crossbowman & Longbowman):**
   - *Özellikler:* Yüksek menzil, zırh delen cıvatalar/oklar.
   - *Rol:* Surlar üzerinden savunma, ağır piyade ve süvarileri uzaktan zayıflatma.
3. **Endüstri & Gelecek Çağı - Tüfekli Nişancı ve Lazer Okçu (Rifleman & Laser Archer):**
   - *Özellikler:* Delici barutlu mermiler, yüksek isabet oranı, uzaktan keskin nişancı taktikleri.
   - *Rol:* Düşman liderlerini ve kuşatma ekiplerini etkisiz hale getirme.

## 🛡️ Taktiksel Zayıflıklar ve Avantajlar
- **Avantaj:** Surlar arkasından ateş edebilir; yakın dövüş süvarilerine karşı kilitlenme öncesi yüksek hasar verebilir.
- **Dezavantaj:** Düşük yakın dövüş savunması; süvari baskınlarına ve mancınık alan hasarına karşı son derece savunmasızdır.

## 🎖️ Askeri Birim Terfi ve Ünvan İsimlendirmeleri
Okçu birlikleri tecrübe kazandıkça ve okçuluk menzilinde terfi ettirildikçe şu unvanları alırlar:
- **Seviye 0 (Temel):** Acemi Nişancı
- **Seviye 1:** `Kıdemli`
- **Seviye 2:** `Usta`
- **Seviye 3:** `Seçkin`
- **Seviye 4:** `Gazi`
- **Seviye 5:** `Seçkin Muhafız`

## ⏱️ Kaynak Maliyetine Dayalı Birim Eğitim Süresi ve Hızlanma Formülü
Okçu birimlerinin eğitim süresi, güncellenmiş kaynak maliyeti ve süre katsayılarına göre hesaplanır:
- **Kaynak Başı Süre Katsayıları**:
  - 1 birim Yemek (Et) = **0.04 saniye** ekler.
  - 1 birim Odun = **0.216 saniye** ekler (örn. 10 odun = 2.16 sn, 50 odun = 10.8 sn).
  - 1 birim Altın / Taş = **0.02 saniye** ekler.

### 🚀 Her 3 Kademe Terfi/Geliştirme İle Eğitim Hızı Artışı Formülü
Askeri binalarda yapılan **her 3 kademe terfi/geliştirme** ile okçuların üretim hızı kaynak kompozisyonuna göre hızlanır:
- Yemek (Et) bileşeni başına **%0.8 daha hızlı** üretilir.
- Odun bileşeni başına **%0.3 daha hızlı** üretilir.
- Altın bileşeni başına **%0.1 daha hızlı** üretilir.
- Taş bileşeni başına **%0.1 daha hızlı** üretilir.

### 📊 Örnek Hesaplama (Okçu Birimi)
- **Okçu Maliyeti:** 30 Et, 40 Odun.
- **Temel Süre:** Yemek ($30 \times 0.04 = 1.2\text{ sn}$) + Odun ($40 \times 0.216 = 8.64\text{ sn}$) = **9.84 saniye**.
- **3 Kademe Terfi Sonrası Hızlanma:**
  - Yemek katkısı: $30 \times 0.008 = 0.24$ (%24)
  - Odun katkısı: $40 \times 0.003 = 0.12$ (%12)
  - Toplam Hızlanma: $\%36$ ($1.36$ kat).
- **Yeni Eğitim Süresi:** $9.84 / 1.36 \approx \mathbf{7.24\text{ saniye}}$.

- **Birim Maliyetleri ve Hedef Eğitim Süreleri**:
  - **Okçu**: 30 Et(1.2sn), 40 Odun(8.64sn) -> (9.84sn)
  - **Tüfekli**: 80 Et(3.2sn), 55 Odun(11.88sn), 45 Altın(0.9sn) -> (15.98sn)
