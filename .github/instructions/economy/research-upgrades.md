# Teknoloji Ağacı - Kaynak ve Askeri Yükseltmeler (Research Upgrades)

Bu belge, **Dominium - The Origins** projesinde kaynak binalarındaki toplama verimliliği ile askeri binalardaki eğitim hızı artışlarını, genel ekonomi optimizasyon mekanizmalarını ve bileşik yükseltme kurallarını detaylandırır.

## ⚙️ Bileşik Yükseltme Mekanizmaları (Compounding Upgrades)

Projede ekonomik ve askeri verimlilik hesaplamalarında kullanılan iki temel bileşik yükseltme kuralı bulunmaktadır:

1. **Demirci Yükseltmeleri (Blacksmith Upgrades):**
   - Her çağda 2 kez yükseltilebilir.
   - Demirci binasının açıldığı çağlardan itibaren toplam **6 kez** yükseltilir.
   - Bileşik olarak **$1.1^6 \approx 1.77$** kat hızlanma ve verimlilik artışı sağlar.

2. **Ustalık / Uzmanlık Yükseltmeleri (Mastery Upgrades):**
   - İlgili kaynak binalarında (Oduncu Kampı, Maden Ocağı, Çiftlik vb.) geliştirilir.
   - Her çağda 2 seviye yükselir (Taş Çağı / 0. Çağ dahil toplam 4 çağda **8 kez** yükseltilebilir).
   - Bileşik olarak **$1.1^8 \approx 2.1438$** kat artış sağlar.

---

## 🏗️ Kaynak Yapılarında Ortak Geliştirme ve Kapasite Mimarisi

Oduncu Kampı, Maden (Maden Ocağı) ve Çiftlik gibi tüm kaynak yapılarında, oyun genelindeki dengeyi ve sezgisel oynanış deneyimini korumak amacıyla **birleşik ve tutarlı bir geliştirme ile kapasite mantığı** benimsenmiştir. Her bir binanın kendi özgün kaynak türüne (odun, taş/altın, gıda) hizmet eden rakamsal katsayıları ve çarpanları (toplama hızları, taşıma kapasiteleri veya üretim ömürleri) farklılık gösterse de, **temel mimari, kademeli araştırma akışı ve bileşik yükseltme prensipleri** tüm kaynak yapılarında aynı kalmaktadır.

---

## 🎒 Taşıma Kapasitesi (Küfe / Sırt Çantası / El Arabası) ve Çiftlik Geliştirmeleri

Köylülerin kaynak taşıma kapasiteleri ve depolama verimlilikleri iki temel mekanizma üzerinden yönetilir ve geliştirilir:

1. **Genel Taşıma Kapasitesi (Küfe / Sırt Çantası / El Arabası):**
   - Odun, Taş ve Altın gibi kaynaklar için köylülerin taşıma kapasitesi **Şehir Merkezi'nde (Town Center)** tüm köylüler için global olarak araştırılır ve geliştirilir.
   - 0. Çağ'dan (Taş Çağı) itibaren kademeli olarak (Küfe, Sırt Çantası, El Arabası vb. aşamalarla) yükseltilebilir.
   - **Çağlara Göre Taşıma Kapasitesi Kademeleri:**
     - 0. Çağ (Taş Çağı): Elinde taşır -> **5 birim**
     - 1. Çağ: Sırt çantası kullanır -> **7.5 birim**
     - 2. Çağ: Küfe kullanır -> **11 birim**
     - 3. Çağ: El arabası kullanır -> **15 birim**
     - 4. Çağ (Endüstriyel/Modern): Motorlu taşıma aracı / yük vagonu kullanır -> **20 birim**
2. **Çiftlik Taşıma ve Üretim Geliştirmesi:**
   - Et / Yemek (Food/Meat) kaynakları için taşıma kapasitesi ve toplama/üretim verimliliği doğrudan **Çiftlikte (Farm)** geliştirilir.

---

## 🌾 1. Kaynak Toplama Verimliliği Yükseltmeleri (Resource Collection Upgrades)

Ekonomi binalarında (Değirmen, Maden Ocağı, Oduncu Kampı) araştırılan bu teknolojiler, köylülerin kaynak taşıma kapasitesini ve toplama hızını artırır.

### Değirmen ve Tarım (Agriculture & Farms)
- **Ağır Saban (Heavy Plow):** Tarla başına üretilen yiyecek kapasitesini artırır ve köylülerin tarladan yiyecek toplama hızını %15 hızlandırır.
- **Nadas Sistemi (Crop Rotation):** Tarlaların tükenme süresini uzatır ve gıda akışının sürekliliğini garanti eder.

### Oduncu Kampı (Lumber Camp)
- **Çift Katlı Testere (Double-Bit Axe):** Oduncuların ağaç kesme hızını %20 artırır.
- **Geniş Testere (Bow Saw):** Odun toplama verimliliğini ve işçi başına taşıma kapasitesini üst düzeye çıkarır.
- **İki Hızlı Testere (Two-Man Saw):** İmparatorluk çağında en yüksek odun toplama hızını sağlar.

### Maden Ocağı (Mining Camp)
- **Taş Madenciliği (Stone Mining):** Köylülerin taş ocaklarından taş çıkarma hızını artırır.
- **Altın Madenciliği (Gold Mining):** Altın damarlarından maden çıkarma verimliliğini ve birim başına kazancı yükseltir.
- **Derin Kuyu / Mağara Kazısı:** Madenlerin ömrünü ve toplama hızını maksimize eder.

---

## ⚔️ 2. Askeri Eğitim Hızı Artışları (Military Training Speed Upgrades)

Askeri binalarda (Kışla, Okçuluk Menzili, Ahır, Kuşatma Atölyesi, Liman/Donanma) birim üretim sürelerini kısaltan ve verimliliği artıran teknolojilerdir.

### Kışla (Barracks)
- **Askeri Seferberlik (Conscription):** Piyade birimlerinin eğitim süresini %33 oranında kısaltır.
- **Yerel Milis Eğitimi:** Piyadelerin maliyetini hafifçe düşürür ve çıkış hızını artırır.

### Okçuluk Menzili (Archery Range)
- **Hızlı Okçu Eğitimi:** Okçu ve arbaletçi birimlerinin eğitim kuyruğu hızını artırır.
- **Kompozit Yay Teknolojisi:** Hem menzilli saldırı gücünü hem de üretim hızını destekler.

### Ahır (Stables)
- **Süvari Akademisi:** Atlı birliklerin eğitim süresini kısaltır ve ahır kapasitesini optimize eder.
- **Gelişmiş Ahır Bakımı:** Atların eğitim hızını artırırken birim başı altın maliyetini dengeler.

### Kuşatma Atölyesi ve Liman
- **Kuşatma Uzmanlığı:** Kuşatma makinelerinin üretim süresini yarı yarıya azaltır.
- **Tersane Donanımı:** Savaş gemilerinin ve nakliye teknelerinin inşa hızını hızlandırır.

---

## 📈 Ekonomi ve Lojistik Yönetimi
- Tüm kaynak ve askeri araştırmalar, anlık UI durumlarında `StateFlow` ve ViewModel yapısıyla senkronize edilir.
- Oyuncunun kaynak akışı ve bina kuyruğu (queue) durumları Material Design 3 bileşenleri ile görselleştirilir.
