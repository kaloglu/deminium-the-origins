# Kaynak Yönetimi ve Süre Balansı (Resources) Talimatları

## 💰 Genel Bakış
Dominium ekonomisi dört temel kaynak üzerine kuruludur: **Yemek (Food)**, **Odun (Wood)**, **Taş (Stone)** ve **Altın (Gold)** (`ResourceBar`).

## 🌾 Kaynak Detayları
1. **Yemek (Food):** Köylü eğitimi ve asker beslenmesi için temel kaynaktır.
2. **Odun (Wood):** Binaların (Ev, Baraka, Oduncu Kampı) ve bazı birimlerin inşasında kullanılır.
3. **Taş (Stone):** Şehir Merkezi, surlar ve gelişmiş savunma binaları için gereklidir.
4. **Altın (Gold):** Çağ atlama maliyetleri, üst düzey askeri birimler ve gelecek çağ teknolojileri için ana para birimidir.

## ⏱️ Süre ve Verimlilik Balansı
- Kaynak toplama hızları, köylü sayısına, depo binalarının mesafesine ve haritadaki kaynak damarlarının zenginliğine göre dengelenir. Ekonomik çöküşü önlemek için dengeli köylü dağılımı şarttır.

## ⏱️ Kaynak Maliyetine Dayalı Birim Eğitim Süresi Formülü
Birimlerin eğitim ve üretim süresi, harcanan kaynak miktarlarına göre aşağıdaki katsayılar kullanılarak hesaplanır:
- **Kaynak Başı Süre Katsayıları**:
  - 1 birim Yemek (Et) = **0.022 saniye** ekler.
  - 1 birim Odun = **0.033 saniye** ekler.
  - 1 birim Altın / Taş = **0.02 saniye** ekler.
- **Örnekler**:
  - Köylü (50 Yemek) = $50 \times 0.022 = \mathbf{1.1 \text{ saniye}}$.
  - Sopalı Asker (50 Yemek + 10 Odun) = $(50 \times 0.022) + (10 \times 0.033) = 1.1 + 0.33 = \mathbf{1.43 \text{ saniye}}$.
