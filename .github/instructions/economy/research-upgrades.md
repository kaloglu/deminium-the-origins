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

## 🌐 Kaskad Çarpan (Cascading Multiplier) Mimarisi

Ekonomik ve askeri üretim/eğitim süreleri hesaplanırken, temel kademe yükseltmelerine ek olarak evrensel ve modüler **Kaskad Çarpan (Cascading Multiplier) Mimarisi** uygulanır. Bu mimari; **Irk**, **Asker Sınıfı** ve **Global Araştırma** çarpanlarını bir araya getirerek esnek ve dengeli bir simülasyon altyapısı sunar.

### 📐 Kaskad Çarpan Formülü
$$\text{Süre} = \sum (\text{KaynakGereksinimi} \times \text{BirimEritmeSüresi} \times L_1 \times L_2 \times L_3 \times \text{IrkÇarpanı} \times \text{SınıfÇarpanı} \times \text{GlobalAraştırmaÇarpanı})$$

### 🔑 Çarpanların Parametreleri ve Kuralları:
1. **Irk Çarpanı ($\text{IrkÇarpanı}$):** Belirli bir ırkın (örneğin Viking, Roma, Çin vb.) kendine özgü bonus veya dezavantajlarını yansıtır. İlgili ırka ait olmayan birimlerde daima **`1.0` (nötr)** değerini alır.
2. **Asker Sınıfı Çarpanı ($\text{SınıfÇarpanı}$):** Piyade, Süvari, Menzilli veya Kuşatma gibi belirli askeri sınıflara özel tesis veya teknoloji bonuslarını ifade eder. İlgili sınıfa girmeyen birimlerde **`1.0` (nötr)** olarak kabul edilir.
3. **Global Araştırma Çarpanı ($\text{GlobalAraştırmaÇarpanı}$):** Tüm imparatorluğu etkileyen genel teknolojik gelişmeleri ve çağ atlama bonuslarını kapsar. Aktif bir global araştırma yoksa **`1.0` (nötr)** değerindedir.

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

## ⚔️ 2. Askeri Eğitim Hızı Artışları ve Terfi Sistemi (Military Training Speed Upgrades & Promotion System)

Askeri binalarda (Kışla, Okçuluk Menzili, Ahır, Kuşatma Atölyesi, Liman/Donanma) birim üretim sürelerini kısaltan, terfi sağlayan ve verimliliği artıran teknolojilerdir.

### 🎖️ Askeri Birim Terfi / Ünvan İsimlendirmeleri
Birimler tecrübe kazandıkça ve askeri binalarda terfi ettirildikçe "Elit" kelimesi yerine şu prestijli tarihi unvanları alırlar:
- **Seviye 0 (Temel):** Acemi / Standart Birlik
- **Seviye 1:** `Kıdemli` (Senior / Seasoned)
- **Seviye 2:** `Usta` (Veteran / Master)
- **Seviye 3:** `Seçkin` (Elite / Elite Guard)
- **Seviye 4:** `Gazi` (Battle-Hardened / Veteran Hero)
- **Seviye 5:** `Seçkin Muhafız` (Imperial / Royal Guard)

### ⏱️ Askeri Eğitim Hızı Geliştirme Formülü
Askeri binalarda yapılan **her 3 kademe terfi/geliştirme** ile birimlerin üretim hızı, birimin üretiminde kullanılan kaynak kompozisyonuna göre artar (eğitim süresi kısalır):
- **Yemek (Et) bileşeni başına:** **%0.8 daha hızlı** üretilir/işlenir.
- **Odun bileşeni başına:** **%0.3 daha hızlı** üretilir/işlenir.
- **Altın bileşeni başına:** **%0.1 daha hızlı** üretilir/işlenir.
- **Taş bileşeni başına:** **%0.1 daha hızlı** üretilir/işlenir.

**Formül:**
$$\text{Hızlanma Oranı} = (\text{Yemek} \times 0.008) + (\text{Odun} \times 0.003) + (\text{Altın} \times 0.001) + (\text{Taş} \times 0.001)$$
$$\text{Yeni Eğitim Süresi} = \frac{\text{Temel Eğitim Süresi}}{1 + \text{Hızlanma Oranı}}$$

### 📊 Adım Adım Örnek Hesaplama (Mızraklı Birimi)
Örnek olarak **Mızraklı** biriminin 3 kademe terfi/geliştirme sonrasında eğitim süresinin nasıl kısalacağını inceleyelim:
1. **Mızraklı Maliyeti:** 40 Et, 35 Odun.
2. **Temel Eğitim Süresi Hesabı (Kaynak Katsayılarıyla):**
   - Yemek: $40 \times 0.04 = 1.6$ saniye
   - Odun: $35 \times 0.216 = 7.56$ saniye
   - **Toplam Temel Eğitim Süresi:** $1.6 + 7.56 = 9.16$ saniye.
3. **3 Kademe Terfi/Geliştirme Sonrası Hızlanma Katkısı:**
   - Yemek katkısı: $40 \times 0.008 = 0.32$ (%32 hızlanma)
   - Odun katkısı: $35 \times 0.003 = 0.105$ (%10.5 hızlanma)
   - **Toplam Hızlanma Oranı:** $\%32 + \%10.5 = \%42.5$ ($0.425$ kat hızlanma artışı).
4. **Yeni Eğitim Süresi:**
   - $\text{Yeni Süre} = \frac{9.16 \text{ sn}}{1 + 0.425} = \frac{9.16}{1.425} \approx 6.43$ saniye.
   - Sonuç olarak, 3 kademe yükseltme sonrasında Mızraklı biriminin eğitim süresi **9.16 saniyeden 6.43 saniyeye** düşerek %42.5 daha hızlı üretilir hale gelir.

---

## 📈 Ekonomi ve Lojistik Yönetimi
- Tüm kaynak ve askeri araştırmalar, anlık UI durumlarında `StateFlow` ve ViewModel yapısıyla senkronize edilir.
- Oyuncunun kaynak akışı ve bina kuyruğu (queue) durumları Material Design 3 bileşenleri ile görselleştirilir.
