# Askeri Birimler (Soldier) Talimatları

## 🛡️ Genel Bakış
Askeri birimler, oyuncunun topraklarını korumak, rakip üslere saldırmak ve haritayı ele geçirmek için ürettiği muharebe birimleridir (`MilitaryPanel`).

## ⚔️ Birim Türleri ve Sınıfları
1. **Sopalı / Mızraklı Piyade (Spearman):** Düşük maliyetli, erken çağ savunma ve hafif saldırı birimi. Süvarilere karşı bonus hasar verir.
2. **Kılıçlı Savaşçı (Swordsman):** Bronz ve Orta Çağ'ın ana vurucu gücü. Dengeli saldırı ve savunma değerlerine sahiptir.
3. **Okçu (Archer):** Uzaktan menzilli saldırı yaparak düşmana yaklaşmadan hasar verir.

## 🎯 Savaş ve Savunma Mekanikleri
- **Hedefleme:** Savaş alanındaki en yakın düşman birimini veya binasını hedef alır.
- **Formasyon ve Geri Çekilme:** Sağlığı azalan birimler otomatik olarak geri çekilme davranışı sergileyebilir.

## 🎖️ Askeri Birim Terfi ve Ünvan İsimlendirmeleri
Birimler tecrübe kazandıkça ve kışlada terfi ettirildikçe "Elit" kelimesi yerine şu prestijli unvanları alırlar:
- **Seviye 0 (Temel):** Acemi / Standart Birlik
- **Seviye 1:** `Kıdemli`
- **Seviye 2:** `Usta`
- **Seviye 3:** `Seçkin`
- **Seviye 4:** `Gazi`
- **Seviye 5:** `Seçkin Muhafız`

## ⏱️ Kaynak Maliyetine Dayalı Birim Eğitim Süresi ve Hızlanma Formülü
Askeri birimlerin eğitim süresi, güncellenmiş kaynak maliyeti ve süre katsayılarına göre hesaplanır:
- **Kaynak Başı Süre Katsayıları**:
  - 1 birim Yemek (Et) = **0.04 saniye** ekler.
  - 1 birim Odun = **0.216 saniye** ekler (örn. 10 odun = 2.16 sn, 50 odun = 10.8 sn).
  - 1 birim Altın / Taş = **0.02 saniye** ekler.

### 🚀 Her 3 Kademe Terfi/Geliştirme İle Eğitim Hızı Artışı Formülü
Askeri binalarda yapılan **her 3 kademe terfi/geliştirme** ile birimlerin üretim hızı, içerdiği kaynak kompozisyonuna göre hızlanır:
- Yemek (Et) bileşeni başına **%0.8 daha hızlı** üretilir.
- Odun bileşeni başına **%0.3 daha hızlı** üretilir.
- Altın bileşeni başına **%0.1 daha hızlı** üretilir.
- Taş bileşeni başına **%0.1 daha hızlı** üretilir.

### 📊 Örnek Hesaplama (Mızraklı Birimi)
- **Mızraklı Maliyeti:** 40 Et, 35 Odun.
- **Temel Süre:** Yemek ($40 \times 0.04 = 1.6\text{ sn}$) + Odun ($35 \times 0.216 = 7.56\text{ sn}$) = **9.16 saniye**.
- **3 Kademe Terfi Sonrası Hızlanma:**
  - Yemek katkısı: $40 \times 0.008 = 0.32$ (%32)
  - Odun katkısı: $35 \times 0.003 = 0.105$ (%10.5)
  - Toplam Hızlanma: $\%42.5$ ($1.425$ kat).
- **Yeni Eğitim Süresi:** $9.16 / 1.425 \approx \mathbf{6.43\text{ saniye}}$.

- **Birim Maliyetleri ve Hedef Eğitim Süreleri**:
  - **Sopalı**: 35 Et(1.4sn), 20 Odun(4.32sn) -> (5.72sn)
  - **Mızraklı**: 40 Et(1.6sn), 35 Odun(7.56sn) -> (9.16sn)
