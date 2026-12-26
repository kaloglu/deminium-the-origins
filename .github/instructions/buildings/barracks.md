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
  - 1 birim Odun = **0.216 saniye** ekler (örn. 10 odun = 2.16 sn, 50 odun = 10.8 sn).
  - 1 birim Altın / Taş = **0.02 saniye** ekler.
- **Örnek**:
  - **Sopalı**: 30 Et(1.2sn), 10 Odun(2.16sn) -> (3.36sn)

## 🗺️ Harita Kaplaması
- **Footprint:** `3x3` tile.
