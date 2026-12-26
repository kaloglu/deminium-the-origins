# Baraka (Barracks) Talimatları

## ⚔️ Genel Bakış
Baraka, askeri gücün ilk adımı olan temel muharebe binasıdır. Erken çağlarda sopalı ve mızraklı askerlerin eğitilmesini ve düşman saldırılarına karşı savunma hatlarının oluşturulmasını sağlar.

## ⚙️ Temel Özellikler ve Askeri Üretim
- **Asker Eğitimi:** `soldier.md` kapsamında belirtilen piyade, mızraklı ve kılıçlı askerlerin üretim merkezidir.
- **Askeri Toplanma Noktası:** Üretilen askerler için rally point (toplanma noktası) belirlenerek cepheye sevk edilir.
- **Savunma Desteği:** Şehir sınırlarını korumak için küçük çaplı garnizon görevi görür.

## 🛠️ İnşaat ve Maliyet
- **Maliyet:** 175 Odun
- **İnşaat Süresi:** 20 saniye
- **Sağlık (HP):** 1200

## ⏱️ Birim Eğitimi ve Süre Formülü
Barakada üretilen askeri birimlerin eğitim süresi, güncellenmiş kaynak maliyeti ve süre katsayılarına göre hesaplanır:
- **Kaynak Başı Süre Katsayıları**:
  - 1 birim Yemek (Et) = **0.04 saniye** ekler.
  - 1 birim Odun = **0.58 saniye** ekler.
  - 1 birim Altın / Taş = **0.02 saniye** ekler.
- **Örnek**:
  - Sopalı Asker (30 Et, 10 Odun) = $(30 \times 0.04) + (10 \times 0.58) = 1.2 + 5.8 = \mathbf{7 \text{ saniye}}$.

## 🗺️ Harita Kaplaması
- **Footprint:** `3x3` tile.
