# Maden (Mine) Talimatları ve Kaynak Toplama Kuralları

## ⛏️ Genel Bakış
Maden binası, haritadaki taş ve altın damarlarının (`TerrainType.STONE`, `TerrainType.GOLD`) üzerine kurulan, madencilik faaliyetlerini organize eden ekonomik yapıdır.

## ⚙️ Taş ve Altın Toplama Formülleri

### Taş Madenciliği:
- **Temel Taş Toplama:** Saniyede 0.8 kazma vuruşu, her kazma 0.9 taş üretir (`0,8 × 0,9 = 0,72` taş/sn).
- **Demirci Kazma Geliştirmesi:** Her kazma vuruşunda %10 daha fazla taş toplanır (`0,9 × (1 + 0,1 × seviye)`).
- **Maden Taş Uzmanlığı:** Saniyede kazma vurma hızı %10 artar (`0,8 × (1 + 0,1 × seviye)`).

### Altın Madenciliği:
- **Temel Altın Toplama:** Saniyede 0.8 kazma vuruşu, her kazma 0.9 altın üretir (`0,8 × 0,9 = 0,72` altın/sn).
- **Demirci Altın Geliştirmesi:** Her kazma vuruşunda %10 daha fazla altın toplanır (`0,9 × (1 + 0,1 × seviye)`).
- **Maden Altın Uzmanlığı:** Saniyede kazma vurma hızı %10 artar (`0,8 × (1 + 0,1 × seviye)`).

## 🛠️ İnşaat ve Maliyet
- **Maliyet:** 150 Odun, 100 Taş
- **İnşaat Süresi:** 25 saniye
- **Sağlık (HP):** 1000

## 🗺️ Harita Kaplaması
- **Footprint:** `2x2` tile.
