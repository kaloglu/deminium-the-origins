# Köylü (Villager) Talimatları ve Ekonomik/İnşaat Formülleri

## 🧑‍🌾 Genel Bakış
Köylü, oyunun ekonomik omurgasıdır. Medeniyetin inşası, kaynakların toplanması (odun, taş, altın, yemek) ve yeni binaların yükseltilmesi tamamen köylülerin çalışmasına bağlıdır.

## ⚙️ Bileşik Yükseltme Kuralları (Compounding Upgrades)
Projede köylü verimliliği ve inşaat hızları hesaplanırken aşağıdaki iki temel bileşik yükseltme kuralı uygulanır:
1. **Demirci Yükseltmeleri (Blacksmith Upgrades):** Her çağda 2 kez yükseltilebilir. Demirci binasının geldiği çağlardan itibaren toplam **6 kez** yükseltilerek bileşik olarak **$1.1^6 \approx 1.77$** kat hızlanma/verimlilik sağlar.
2. **Ustalık / Uzmanlık Yükseltmeleri (Mastery Upgrades):** İlgili kaynak binalarında (Oduncu Kampı, Maden Ocağı, Çiftlik vb.) geliştirilir. Her çağda 2 seviye yükselir (Taş Çağı / 0. Çağ dahil toplam 4 çağda **8 kez** yükseltilebilir). Bileşik olarak **$1.1^8 \approx 2.1438$** kat artış sağlar.

---

## 🎒 Kaynak Taşıma Kapasitesi (Küfe / Sırt Çantası / El Arabası) Mekaniği
Köylülerin topladıkları kaynakları depolara ulaştırırken kullandıkları taşıma kapasitesi ve verimlilikleri iki farklı koldan geliştirilir:
1. **Genel Taşıma Kapasitesi (Odun, Taş, Altın):** Bu maden ve odun kaynakları için köylülerin taşıma kapasitesi (küfe, sırt çantası, el arabası vb. kademelerle) **Şehir Merkezi'nde (Town Center)** tüm köylüler için global olarak araştırılır ve 0. Çağ'dan (Taş Çağı) itibaren kademeli olarak yükseltilir.
   - **Çağlara Göre Taşıma Kapasitesi Kademeleri:**
     - 0. Çağ (Taş Çağı): Elinde taşır -> **5 birim**
     - 1. Çağ: Sırt çantası kullanır -> **7.5 birim**
     - 2. Çağ: Küfe kullanır -> **11 birim**
     - 3. Çağ: El arabası kullanır -> **15 birim**
     - 4. Çağ (Endüstriyel/Modern): Motorlu taşıma aracı / yük vagonu kullanır -> **20 birim**
2. **Çiftlik Taşıma ve Üretim Geliştirmesi (Et / Yemek):** Yemek ve et kaynakları için taşıma kapasitesi ve toplama verimliliği doğrudan **Çiftlikte (Farm)** geliştirilir.

---

## 🎖️ Köylü Uzmanlık ve Terfi İsimlendirmeleri
Köylüler ekonomik alanda terfi ettikçe ve uzmanlaştıkça şu unvanları alırlar:
- **Seviye 0 (Temel):** Acemi İşçi
- **Seviye 1:** `Kıdemli`
- **Seviye 2:** `Usta`
- **Seviye 3:** `Seçkin`
- **Seviye 4:** `Gazi`
- **Seviye 5:** `Seçkin Muhafız` (Usta Zanaatkâr)

---

## 🏗️ 1. İnşaat ve Çekiç Kuralları
- **Temel Köylü:** 1 saniyede 5 çekiç darbesi vurur, her çekiç 2 birim (can/yapı) üretir (Temel üretim hızı: `5 × 2 = 10` can/sn).
- **Demirci Çekiç Geliştirmesi:** Her çekiç darbesi %10 daha fazla yapı birimi (can) üretir (`2 × (1 + 0,1 × seviye)`). Demirci yükseltmeleri bileşik olarak 6 kademeye kadar ($1.1^6 \approx 1.77$) uygulanabilir.
- **Üniversite Mimarlık Eğitimi / Ustalık:** Saniyede vurulan çekiç sayısı %10 artar (`5 × (1 + 0,1 × seviye)`).
- **İnşaat Süresi Formülü:**
  `süre (sn) = bina canı / (köylü sayısı × çekiç darbesi/sn × darbe başına can)`

### Detaylı Örnek Hesaplama (Örn. 180 Canlık Bina / Ev):
- **Temel Durum (1 Köylü, Geliştirme Yok):**
  `180 / (1 × 5 × 2) = 18,0` sn.
- **Üniversite Mimarlık Eğitimi Seviye 1:**
  Saniyede çekiç hızı `5 × 1,1 = 5,5` çekiç/sn.
  `180 / (1 × 5,5 × 2) = 180 / 11 = 16,36` sn (18 sn -> 16.36 sn).
- **Demirci Çekiç Geliştirmesi Seviye 1:**
  Her çekiç `2 × 1,1 = 2,2` birim üretir.
  `180 / (1 × 5 × 2,2) = 180 / 11 = 16,36` sn.
- **İki Geliştirme De Seviye 1:**
  `180 / (1 × 5,5 × 2,2) = 180 / 12,1 = 14,88` sn.

---

## 🪵 2. Odun Toplama Kuralları
- **Temel Köylü:** 1 saniyede 1 balta vuruşu yapar, her balta vuruşu 0.7 odun toplar (Temel odun hızı: `1 × 0,7 = 0,7` odun/sn).
- **Demirci Balta Geliştirmesi:** Her balta vuruşunda %10 daha fazla odun toplanır (`0,7 × (1 + 0,1 × seviye)` - Demirci bileşik yükseltmeleriyle desteklenir).
- **Oduncu Kampı Ustalık / Odunculuk Geliştirmesi:** Saniyede balta vurma hızı %10 artar (`1 × (1 + 0,1 × seviye)` - Ustalık yükseltmeleri 8 kademeye kadar $1.1^8 \approx 2.1438$ kat artış sağlar).

---

## ⛏️ 3. Taş ve Altın Toplama Kuralları

### Taş Toplama:
- **Temel Köylü:** Saniyede 0.8 kazma vuruşu yapar, her kazma vuruşu 0.9 taş toplar (Temel taş hızı: `0,8 × 0,9 = 0,72` taş/sn).
- **Demirci Kazma Geliştirmesi:** Her kazma vuruşunda %10 daha fazla taş üretilir (`0,9 × (1 + 0,1 × seviye)` - Demirci bileşik 6 kademe).
- **Maden Taş Uzmanlığı (Ustalık Yükseltmesi):** Saniyede vurulan kazma sayısı %10 artar (`0,8 × (1 + 0,1 × seviye)` - Ustalık bileşik 8 kademe).

### Altın Toplama:
- **Temel Köylü:** Saniyede 0.8 kazma vuruşu yapar, her kazma vuruşu 0.9 altın toplar (Temel altın hızı: `0,8 × 0,9 = 0,72` altın/sn).
- **Demirci Altın Geliştirmesi:** Her kazma vuruşunda %10 daha fazla altın üretilir (`0,9 × (1 + 0,1 × seviye)` - Demirci bileşik 6 kademe).
- **Maden Altın Uzmanlığı (Ustalık Yükseltmesi):** Saniyede vurulan kazma sayısı %10 artar (`0,8 × (1 + 0,1 × seviye)` - Ustalık bileşik 8 kademe).

## ⚙️ Roller ve Kaynak Taşıma
1. **Çiftçi (Farmer):** Yemek toplar.
2. **Oduncu (Lumberjack):** Odun keser.
3. **Madenci (Miner):** Taş ve altın kazar.
4. **İnşaatçı (Builder):** Binaları inşa eder.

## ⏱️ Kaynak Maliyetine Dayalı Köylü Eğitim Süresi ve Hızlanma Formülü
Köylü eğitim süresi, sahip olduğu kaynak maliyetine dayanarak güncellenmiş katsayılarla şu şekilde hesaplanır:
- **Kaynak Başı Süre Katsayıları**:
  - 1 birim Yemek (Et) = **0.04 saniye** ekler.
  - 1 birim Odun = **0.216 saniye** ekler.
  - 1 birim Altın / Taş = **0.02 saniye** ekler.
- **Her 3 Kademe Geliştirme İle Üretim Hızı Artışı**:
  - Yemek bileşeni başına **%0.8 daha hızlı** üretilir.
  - Odun bileşeni başına **%0.3 daha hızlı** üretilir.
- **Birim Maliyeti ve Hedef Eğitim Süresi**:
  - **Köylü**: 50 Et(2sn) -> (2sn)
