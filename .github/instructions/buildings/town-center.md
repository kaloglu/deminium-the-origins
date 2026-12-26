# Şehir Merkezi (Town Center) Talimatları ve İnşaat Kuralları

## 🏛️ Genel Bakış
Şehir Merkezi, medeniyetinizin kalbidir. Oyunun başlangıcında oyuncunun sahip olduğu ilk ve en kritik binadır. Tüm temel kaynakların depolandığı ve yeni köylülerin eğitildiği merkez üs görevi görür.

## ⚙️ Temel Özellikler ve Görevler
- **Köylü Eğitimi:** Oyuncunun ekonomik motorunu besleyen köylü (`Villager`) birimleri buradan eğitilir.
- **Kaynak Depolama:** Toplanan Yemek, Odun, Taş ve Altın kaynakları Şehir Merkezi'ne teslim edilerek envantere eklenir.
- **Genel Taşıma Kapasitesi Araştırma Merkezi (Küfe / Sırt Çantası / El Arabası):** Odun, Taş ve Altın kaynakları için tüm köylülere ait genel taşıma kapasitesi yükseltmeleri global olarak Şehir Merkezi'nde araştırılır. 0. Çağ'dan (Taş Çağı) itibaren kademeli olarak yükseltilebilir.
- **Nüfus Kapasitesi:** Temel olarak +5 nüfus kapasitesi sağlar.
- **Çağ Atlama Merkezi:** Sonraki çağlara geçiş için gerekli teknolojik araştırmalar ve maliyet ödemeleri Şehir Merkezi üzerinden tetiklenir (`AgeUpSection`).

## 🛠️ İnşaat, Çekiç ve Üretim Kuralları
- **Maliyet:** 350 Odun, 150 Taş
- **İnşaat Süresi (Temel):** Bina canı / (Köylü sayısı × Çekiç darbesi/sn × Darbe başına can). Örn. 2500 HP / (Köylü × 5 × 2).
- **Çekiç Mekaniği:**
  - Temel köylü: 1 saniyede 5 çekiç vurur, her çekiç 2 birim (can/yapı) üretir.
  - Demirci Çekiç Geliştirmesi: Her çekiç %10 daha fazla yapı birimi üretir (`2 × (1 + 0,1 × seviye)`).
  - Üniversite Mimarlık Eğitimi: Saniyede vurulan çekiç sayısı %10 artar (`5 × (1 + 0,1 × seviye)`).
- **Sağlık (HP):** 2500

## ⏱️ Birim Eğitimi ve Süre Formülü (Köylü Eğitimi)
Şehir Merkezi'nde eğitilen köylülerin eğitim süresi, güncellenmiş kaynak maliyeti ve süre katsayılarına göre hesaplanır:
- **Kaynak Başı Süre Katsayıları**:
  - 1 birim Yemek (Et) = **0.04 saniye** ekler.
  - 1 birim Odun = **0.216 saniye** ekler (örn. 10 odun = 2.16 sn, 50 odun = 10.8 sn).
  - 1 birim Altın / Taş = **0.02 saniye** ekler.
- **Örnek**:
  - **Köylü**: 50 Et(2sn) -> (2sn)

## 🗺️ Harita Kaplaması
- **Footprint:** `4x4` tile.
