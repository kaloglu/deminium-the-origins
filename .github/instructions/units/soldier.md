# Askeri Birimler (Soldier) Talimatları

## 🛡️ Genel Bakış
Askeri birimler, oyuncunun topraklarını korumak, rakip üslere saldırmak ve haritayı ele geçirmek için ürettiği muharebe birimleridir (`MilitaryPanel`).

## ⚔️ Birim Türleri ve Sınıfları
1. **Sopalı / Mızraklı Piyade (Spearman):** Düşük maliyetli, erken çağ savunma ve hafif saldırı birimi. Süvarilere karşı bonus hasar verir.
2. **Kılıçlı Savaşçı (Swordsman):** Bronz ve Orta Çağ'ın ana vurucu gücü. Dengeli saldırı ve savunma değerlerine sahiptir.
3. **Okçu (Archer):** Uzaktan menzilli saldırı yaparak düşmana yaklaşmadan hasar verir.

## 🎯 Savaş ve Savunma Mekanikleri
- **Hedefleme:** Savaş alanındaki en yakın düşman birimini veya binasını hedef alır.
- **Formasyon ve Geri Çekilme:** Sağlığı azalan birimler otomatik olarak geri çekilme davranışı sergileyebilir.

## ⏱️ Kaynak Maliyetine Dayalı Birim Eğitim Süresi Formülü
Askeri birimlerin eğitim süresi, sahip oldukları kaynak maliyetlerine göre aşağıdaki katsayılar kullanılarak hesaplanır:
- **Kaynak Başı Süre Katsayıları**:
  - 1 birim Yemek (Et) = **0.022 saniye** ekler.
  - 1 birim Odun = **0.033 saniye** ekler.
  - 1 birim Altın / Taş = **0.02 saniye** ekler.
- **Birim Maliyetleri ve Eğitim Süreleri**:
  - **Sopalı**: 30 Et, 10 Odun $\rightarrow$ $(30 \times 0.022) + (10 \times 0.033) = 0.66 + 0.33 = \mathbf{0.99 \text{ saniye}}$.
  - **Mızraklı**: 50 Et, 30 Odun $\rightarrow$ $(50 \times 0.022) + (30 \times 0.033) = 1.1 + 0.99 = \mathbf{2.09 \text{ saniye}}$.
