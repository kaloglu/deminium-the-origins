# Süvari Birimleri (Cavalry) Talimatları

## 🐎 Genel Bakış
Süvari birimleri (`CavalryUnit`), yüksek hareket hızı, geniş görüş alanı ve ani darbe (charge) gücü ile savaş alanının hakimi olan atlı ve motorize birliklerdir.

## ⚔️ Çağlara Göre Özellikler ve Savaş Rolleri
1. **Bronz / Klasik Çağ - Gözcü ve Hafif Süvari (Scout & Light Cavalry):**
   - *Özellikler:* Hızlı harita keşfi, düşük üretim maliyeti.
   - *Rol:* Savaş sisi açma, düşman köylülerini taciz etme, kaçan düşmanları takip etme.
2. **Orta Çağ - Şövalye ve Ağır Süvari (Knight & Heavy Cavalry):**
   - *Özellikler:* Kalın demir zırh, mızrak ve kılıçla yıkıcı darbe gücü.
   - *Rol:* Düşman okçu hatlarını yardırma, orta hat çatışmalarında kilit rol oynamak.
3. **Endüstri & Gelecek Çağı - Zırhlı Tank Süvari / Motorize Birlikler (Armored Cavalry):**
   - *Özellikler:* Yüksek mekanik dayanıklılık, patlayıcı direnci.
   - *Rol:* Düşman hatlarını yarmak ve blitzkrieg taktikleri uygulamak.

## 🛡️ Taktiksel Zayıflıklar ve Avantajlar
- **Avantaj:** Okçulara ve kuşatma makinelerine karşı ezici üstünlük; hızlı konum değiştirme.
- **Dezavantaj:** Mızraklı/Piyade birliklerinin karşı saldırılarına (anti-cavalry bonus) karşı yüksek hasar alırlar.

## 🎖️ Askeri Birim Terfi ve Ünvan İsimlendirmeleri
Atlı birlikler tecrübe kazandıkça ve ahırda terfi ettirildikçe şu unvanları alırlar:
- **Seviye 0 (Temel):** Acemi Süvari
- **Seviye 1:** `Kıdemli`
- **Seviye 2:** `Usta`
- **Seviye 3:** `Seçkin`
- **Seviye 4:** `Gazi`
- **Seviye 5:** `Seçkin Muhafız`

## ⏱️ Kaynak Maliyetine Dayalı Birim Eğitim Süresi ve Hızlanma Formülü
Süvari birimlerinin eğitim süresi, güncellenmiş kaynak maliyeti ve süre katsayılarına göre hesaplanır:
- **Kaynak Başı Süre Katsayıları**:
  - 1 birim Yemek (Et) = **0.04 saniye** ekler.
  - 1 birim Odun = **0.216 saniye** ekler (örn. 10 odun = 2.16 sn, 50 odun = 10.8 sn).
  - 1 birim Altın / Taş = **0.02 saniye** ekler.

### 🚀 Her 3 Kademe Terfi/Geliştirme İle Eğitim Hızı Artışı Formülü
Askeri binalarda yapılan **her 3 kademe terfi/geliştirme** ile süvarilerin üretim hızı kaynak kompozisyonuna göre hızlanır:
- Yemek (Et) bileşeni başına **%0.8 daha hızlı** üretilir.
- Odun bileşeni başına **%0.3 daha hızlı** üretilir.
- Altın bileşeni başına **%0.1 daha hızlı** üretilir.
- Taş bileşeni başına **%0.1 daha hızlı** üretilir.

### 📊 Örnek Hesaplama (Hafif Atlı Birimi)
- **Hafif Atlı Maliyeti:** 100 Et, 50 Odun.
- **Temel Süre:** Yemek ($100 \times 0.04 = 4\text{ sn}$) + Odun ($50 \times 0.216 = 10.8\text{ sn}$) = **14.8 saniye**.
- **3 Kademe Terfi Sonrası Hızlanma:**
  - Yemek katkısı: $100 \times 0.008 = 0.8$ (%80)
  - Odun katkısı: $50 \times 0.003 = 0.15$ (%15)
  - Toplam Hızlanma: $\%95$ ($1.95$ kat).
- **Yeni Eğitim Süresi:** $14.8 / 1.95 \approx \mathbf{7.59\text{ saniye}}$.

- **Birim Maliyetleri ve Hedef Eğitim Süreleri**:
  - **Gözcü**: 65 Et(2.6sn) -> (2.6sn)
  - **Hafif Atlı**: 100 Et(4sn), 50 Odun(10.8sn) -> (14.8sn)
  - **Ağır Atlı**: 120 Et(4.8sn), 65 Odun(14.04sn), 45 Altın(0.9sn) -> (19.74sn)
