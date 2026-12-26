# Kuşatma Birimleri (Siege) Talimatları

## 🏰 Genel Bakış
Kuşatma birimleri (`SiegeUnit`), savunma yapılarını, surları ve kaleleri yok etmek üzere tasarlanmış, özel amaçlı ağır muharebe araçlarıdır.

## ⚔️ Çağlara Göre Özellikler ve Savaş Rolleri
1. **Bronz / Orta Çağ - Koçbaşı ve Mancınık (Battering Ram & Catapult):**
   - *Koçbaşı:* Ahşap kapıları ve duvarları doğrudan darbeyle yıkar; içindeki piyadeleri koruyabilir.
   - *Mancınık:* Uzaktan devasa kayalar fırlatark toplu piyade gruplarını ve sur üstü okçularını ezer.
2. **Endüstri Çağı - Topçu Birliği ve Havvan (Cannon & Mortar):**
   - *Özellikler:* Barut ve top mermisi kullanarak çok uzun mesafelerden yıkıcı patlayıcı hasar verir.
3. **Gelecek Çağı - Plazma Kuşatma Bataryası (Plasma Siege Battery):**
   - *Özellikler:* Enerji tabanlı tahrip gücü, binalara karşı kritik hasar çarpanı.

## 🛡️ Taktiksel Zayıflıklar ve Avantajlar
- **Avantaj:** Surlar and binalar üzerinde mutlak yıkıcı güç; tek vuruşta tahkimatları düşürme kapasitesi.
- **Dezavantaj:** Aşırı yavaş hareket hızı, korumasız kaldıklarında süvari ve piyadeler tarafından kolayca imha edilebilirler.

## ⏱️ Kaynak Maliyetine Dayalı Birim Eğitim Süresi Formülü
Kuşatma birimlerinin eğitim süresi, sahip oldukları kaynak maliyetlerine göre aşağıdaki katsayılar kullanılarak hesaplanır:
- **Kaynak Başı Süre Katsayıları**:
  - 1 birim Yemek (Et) = **0.022 saniye** ekler.
  - 1 birim Odun = **0.033 saniye** ekler.
  - 1 birim Altın / Taş = **0.02 saniye** ekler.
- **Birim Maliyetleri ve Eğitim Süreleri**:
  - **Koçbaşı**: 200 Odun $\rightarrow$ $200 \times 0.033 = \mathbf{6.6 \text{ saniye}}$.
  - **Mancınık**: 400 Odun, 300 Altın $\rightarrow$ $(400 \times 0.033) + (300 \times 0.02) = 13.2 + 6.0 = \mathbf{19.2 \text{ saniye}}$.
  - **Katapult**: 350 Odun, 280 Altın $\rightarrow$ $(350 \times 0.033) + (280 \times 0.02) = 11.55 + 5.6 = \mathbf{17.15 \text{ saniye}}$.
  - **Top**: 300 Taş, 300 Odun, 500 Altın $\rightarrow$ $(300 \times 0.02) + (300 \times 0.033) + (500 \times 0.02) = 6.0 + 9.9 + 10.0 = \mathbf{25.9 \text{ saniye}}$.
