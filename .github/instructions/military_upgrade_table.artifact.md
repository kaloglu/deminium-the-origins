# Dominium - Askeri Birimler Kademeli Üretim ve Terfi Süreleri Tablosu

Bu belge, **Dominium - The Origins** projesindeki tüm askeri birimlerin (piyade, okçu, süvari, kuşatma ve ağır araç sınıfları) kaynak maliyetlerine dayalı temel eğitim sürelerini ve askeri binalarda yapılan her 3 kademe terfi/geliştirme sistemi sonucunda Temel (L0), Kıdemli (L1), Usta (L2) ve Seçkin (L3) seviyelerine göre kademeli olarak nasıl hızlandığını gösteren kapsamlı referans tablosudur.

---

## ⚙️ Hesaplama Formülleri ve Katsayılar

### 1. Kaynak Başı Süre Katsayıları (Temel Eğitim Süresi - L0)
Askeri birimlerin temel eğitim süresi ($B$), üretimde kullanılan kaynak miktarları ve birim süre katsayıları ile hesaplanır:
- **1 birim Yemek (Et):** $0.04$ saniye
- **1 birim Odun:** $0.216$ saniye
- **1 birim Altın / Taş:** $0.02$ saniye

### 2. Terfi ve Geliştirme Hızlanma Formülü (L1, L2, L3)
Askeri binalarda yapılan her 3 kademe terfi/geliştirme ile birimlerin üretim hızı, kaynak bileşenine göre artar:
- **Yemek (Et) bileşeni başına:** $\%0.8$ hızlanma ($0.008$ kat / birim)
- **Odun bileşeni başına:** $\%0.3$ hızlanma ($0.003$ kat / birim)
- **Altın bileşeni başına:** $\%0.1$ hızlanma ($0.001$ kat / birim)
- **Taş bileşeni başına:** $\%0.1$ hızlanma ($0.001$ kat / birim)

3 kademe üzerinden hesaplanan toplam hızlanma katsayısı $A$ olmak üzere, $k$. seviyedeki ($k \in \{0, 1, 2, 3\}$) eğitim süresi şu şekilde formüle edilir:
$$\text{Hızlanma Oranı} = \frac{k}{3} \times A$$
$$\text{Eğitim Süresi}_k = \frac{\text{Temel Süre (L0)}}{1 + \text{Hızlanma Oranı}}$$

- **Seviye 0 (L0 - Acemi/Standart):** 0 kademe terfi (Hızlanma: $\%0$, Çarpan: $1.0$)
- **Seviye 1 (L1 - Kıdemli):** 1 kademe terfi (3 kademelik bonusun $1/3$'ü)
- **Seviye 2 (L2 - Usta):** 2 kademe terfi (3 kademelik bonusun $2/3$'ü)
- **Seviye 3 (L3 - Seçkin):** 3 kademe terfi (Tam bonus $A$)

---

## 📊 Tüm Askeri Birimler Kademeli Üretim Süreleri Tablosu

| Birim Adı | Sınıf / Çağ | Kaynak Maliyeti | Temel Süre (L0) | Kıdemli (L1 - 1 Kademe) | Usta (L2 - 2 Kademe) | Seçkin (L3 - 3 Kademe) |
| :--- | :--- | :--- | :---: | :---: | :---: | :---: |
| **Sopalı** | Piyade (Erken) | 35 Et, 20 Odun | **5.72 sn** | 5.14 sn | 4.66 sn | **4.27 sn** |
| **Mızraklı** | Piyade (Savunma) | 40 Et, 35 Odun | **9.16 sn** | 8.02 sn | 7.14 sn | **6.43 sn** |
| **Okçu** | Menzilli | 30 Et, 40 Odun | **9.84 sn** | 8.79 sn | 7.94 sn | **7.24 sn** |
| **Hafif Atlı** | Süvari (Keşif) | 100 Et, 50 Odun | **14.80 sn** | 11.24 sn | 9.06 sn | **7.59 sn** |
| **Ağır Atlı** | Süvari (Şövalye) | 120 Et, 65 Odun, 45 Altın | **19.74 sn** | 14.10 sn | 10.97 sn | **8.97 sn** |
| **Tüfekli** | Menzilli (Endüstri) | 80 Et, 55 Odun, 45 Altın | **15.98 sn** | 12.45 sn | 10.20 sn | **8.64 sn** |
| **Koçbaşı** | Kuşatma | 160 Odun | **34.56 sn** | 29.79 sn | 26.18 sn | **23.35 sn** |
| **Katapult** | Kuşatma (Menzilli) | 250 Odun, 300 Altın | **60.00 sn** | 44.44 sn | 35.29 sn | **29.27 sn** |
| **Mancınık** | Kuşatma (Ağır) | 300 Odun, 350 Altın | **71.80 sn** | 50.68 sn | 39.16 sn | **31.91 sn** |
| **Top** | Kuşatma / Topçu | 350 Taş, 200 Odun, 700 Altın | **64.20 sn** | 41.42 sn | 30.57 sn | **24.23 sn** |

---

## 🔍 Birim Bazında Detaylı Hesaplama Dökümü

### 1. Sopalı (Spearman / Clubman)
- **Maliyet:** 35 Et, 20 Odun
- **Temel Süre (L0):** $(35 \times 0.04) + (20 \times 0.216) = 1.4 + 4.32 = \mathbf{5.72\text{ sn}}$
- **3 Kademe Toplam Bonus (A):** $(35 \times 0.008) + (20 \times 0.003) = 0.28 + 0.06 = 0.34\ (\%34)$
- **Seviye Süreleri:** L1 = $5.14\text{ sn}$, L2 = $4.66\text{ sn}$, L3 = $\mathbf{4.27\text{ sn}}$

### 2. Mızraklı (Spearman)
- **Maliyet:** 40 Et, 35 Odun
- **Temel Süre (L0):** $(40 \times 0.04) + (35 \times 0.216) = 1.6 + 7.56 = \mathbf{9.16\text{ sn}}$
- **3 Kademe Toplam Bonus (A):** $(40 \times 0.008) + (35 \times 0.003) = 0.32 + 0.105 = 0.425\ (\%42.5)$
- **Seviye Süreleri:** L1 = $8.02\text{ sn}$, L2 = $7.14\text{ sn}$, L3 = $\mathbf{6.43\text{ sn}}$

### 3. Okçu (Archer)
- **Maliyet:** 30 Et, 40 Odun
- **Temel Süre (L0):** $(30 \times 0.04) + (40 \times 0.216) = 1.2 + 8.64 = \mathbf{9.84\text{ sn}}$
- **3 Kademe Toplam Bonus (A):** $(30 \times 0.008) + (40 \times 0.003) = 0.24 + 0.12 = 0.36\ (\%36)$
- **Seviye Süreleri:** L1 = $8.79\text{ sn}$, L2 = $7.94\text{ sn}$, L3 = $\mathbf{7.24\text{ sn}}$

### 4. Hafif Atlı (Light Cavalry)
- **Maliyet:** 100 Et, 50 Odun
- **Temel Süre (L0):** $(100 \times 0.04) + (50 \times 0.216) = 4.0 + 10.8 = \mathbf{14.80\text{ sn}}$
- **3 Kademe Toplam Bonus (A):** $(100 \times 0.008) + (50 \times 0.003) = 0.80 + 0.15 = 0.95\ (\%95)$
- **Seviye Süreleri:** L1 = $11.24\text{ sn}$, L2 = $9.06\text{ sn}$, L3 = $\mathbf{7.59\text{ sn}}$

### 5. Ağır Atlı (Heavy Cavalry / Knight)
- **Maliyet:** 120 Et, 65 Odun, 45 Altın
- **Temel Süre (L0):** $(120 \times 0.04) + (65 \times 0.216) + (45 \times 0.02) = 4.8 + 14.04 + 0.90 = \mathbf{19.74\text{ sn}}$
- **3 Kademe Toplam Bonus (A):** $(120 \times 0.008) + (65 \times 0.003) + (45 \times 0.001) = 0.96 + 0.195 + 0.045 = 1.20\ (\%120)$
- **Seviye Süreleri:** L1 = $14.10\text{ sn}$, L2 = $10.97\text{ sn}$, L3 = $\mathbf{8.97\text{ sn}}$

### 6. Tüfekli (Rifleman)
- **Maliyet:** 80 Et, 55 Odun, 45 Altın
- **Temel Süre (L0):** $(80 \times 0.04) + (55 \times 0.216) + (45 \times 0.02) = 3.2 + 11.88 + 0.90 = \mathbf{15.98\text{ sn}}$
- **3 Kademe Toplam Bonus (A):** $(80 \times 0.008) + (55 \times 0.003) + (45 \times 0.001) = 0.64 + 0.165 + 0.045 = 0.85\ (\%85)$
- **Seviye Süreleri:** L1 = $12.45\text{ sn}$, L2 = $10.20\text{ sn}$, L3 = $\mathbf{8.64\text{ sn}}$

### 7. Koçbaşı (Battering Ram)
- **Maliyet:** 160 Odun
- **Temel Süre (L0):** $160 \times 0.216 = \mathbf{34.56\text{ sn}}$
- **3 Kademe Toplam Bonus (A):** $160 \times 0.003 = 0.48\ (\%48)$
- **Seviye Süreleri:** L1 = $29.79\text{ sn}$, L2 = $26.18\text{ sn}$, L3 = $\mathbf{23.35\text{ sn}}$

### 8. Katapult (Catapult)
- **Maliyet:** 250 Odun, 300 Altın
- **Temel Süre (L0):** $(250 \times 0.216) + (300 \times 0.02) = 54.0 + 6.0 = \mathbf{60.00\text{ sn}}$
- **3 Kademe Toplam Bonus (A):** $(250 \times 0.003) + (300 \times 0.001) = 0.75 + 0.30 = 1.05\ (\%105)$
- **Seviye Süreleri:** L1 = $44.44\text{ sn}$, L2 = $35.29\text{ sn}$, L3 = $\mathbf{29.27\text{ sn}}$

### 9. Mancınık (Trebuchet / Heavy Catapult)
- **Maliyet:** 300 Odun, 350 Altın
- **Temel Süre (L0):** $(300 \times 0.216) + (350 \times 0.02) = 64.8 + 7.0 = \mathbf{71.80\text{ sn}}$
- **3 Kademe Toplam Bonus (A):** $(300 \times 0.003) + (350 \times 0.001) = 0.90 + 0.35 = 1.25\ (\%125)$
- **Seviye Süreleri:** L1 = $50.68\text{ sn}$, L2 = $39.16\text{ sn}$, L3 = $\mathbf{31.91\text{ sn}}$

### 10. Top (Cannon)
- **Maliyet:** 350 Taş, 200 Odun, 700 Altın
- **Temel Süre (L0):** $(350 \times 0.02) + (200 \times 0.216) + (700 \times 0.02) = 7.0 + 43.2 + 14.0 = \mathbf{64.20\text{ sn}}$
- **3 Kademe Toplam Bonus (A):** $(350 \times 0.001) + (200 \times 0.003) + (700 \times 0.001) = 0.35 + 0.60 + 0.70 = 1.65\ (\%165)$
- **Seviye Süreleri:** L1 = $41.42\text{ sn}$, L2 = $30.57\text{ sn}$, L3 = $\mathbf{24.23\text{ sn}}$

---

## 🎯 Sonuç ve Entegrasyon
Bu tabloda hesaplanan kademeli üretim süreleri, oyun içi `GameViewModel` ve `MilitaryPanel` bileşenlerinde birim eğitimi kuyruğu (queue) ve hızlanma bonuslarının hesaplanmasında referans olarak kullanılacaktır. Tüm hesaplamalar proje talimatlarında belirtilen kaynak katsayılarına ve hızlanma formüllerine tam uyumludur.
