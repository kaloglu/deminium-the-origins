# Dominium - Askeri Birimler Kademeli Üretim ve Terfi Süreleri Tablosu

Bu belge, **Dominium - The Origins** projesindeki tüm askeri birimlerin (piyade, okçu, süvari, kuşatma ve ağır araç sınıfları) kaynak maliyetlerine dayalı temel eğitim sürelerini ve terfi/geliştirme seviyelerine ($L0, L1, L2, L3$) göre katlanarak hızlanan üretim sürelerini gösteren resmi referans tablosudur.

---

## ⚙️ Güncellenmiş Hesaplama Formülleri ve Katsayılar

### 1. Kaynak Başı Temel Süre Katsayıları (Seviye 0 - L0)
Askeri birimlerin temel eğitim süresi ($B$), üretimde kullanılan kaynak miktarları ve birim süre katsayıları ile hesaplanır:
- **1 birim Yemek (Et):** $0.04$ saniye
- **1 birim Odun:** $0.216$ saniye
- **1 birim Altın / Taş:** $0.02$ saniye

### 2. Seviye Bazlı Katlanmalı Hızlanma Mantığı
Her terfi seviyesinde ($k \in \{0, 1, 2, 3\}$) birimlerin üretim süreleri kaynak türüne göre katlanarak (çarpımsal olarak) azalmaktadır:
- **Yemek (Et) birim süresi:** Her seviyede $\%8$ daha hızlı ($0.04 \times (0.92)^k$ sn)
  - L0: $0.04000\text{ sn}$
  - L1: $0.03680\text{ sn}$ ($\%8$ hızlı)
  - L2: $0.03386\text{ sn}$
  - L3: $0.03115\text{ sn}$
- **Odun birim süresi:** Her seviyede $\%3$ daha hızlı ($0.216 \times (0.97)^k$ sn)
  - L0: $0.21600\text{ sn}$
  - L1: $0.20952\text{ sn}$ ($\%3$ hızlı)
  - L2: $0.20333\text{ sn}$
  - L3: $0.19714\text{ sn}$
- **Altın / Taş birim süresi:** Her seviyede $\%1$ daha hızlı ($0.02 \times (0.99)^k$ sn)
  - L0: $0.02000\text{ sn}$
  - L1: $0.01980\text{ sn}$ ($\%1$ hızlı)
  - L2: $0.01960\text{ sn}$
  - L3: $0.01941\text{ sn}$

---

## 📊 Tüm Askeri Birimler Kademeli Üretim Süreleri Tablosu

| Birim Adı | Sınıf / Çağ | Kaynak Maliyeti | Temel Süre (L0) | Kıdemli (L1) | Usta (L2) | Seçkin (L3) |
| :--- | :--- | :--- | :---: | :---: | :---: | :---: |
| **Sopalı** | Piyade (Erken) | 35 Et, 20 Odun | **5.72 sn** | **5.48 sn** | **5.25 sn** | **5.03 sn** |
| **Mızraklı** | Piyade (Savunma) | 40 Et, 35 Odun | **9.16 sn** | **8.81 sn** | **8.47 sn** | **8.15 sn** |
| **Okçu** | Menzilli | 30 Et, 40 Odun | **9.84 sn** | **9.48 sn** | **9.15 sn** | **8.82 sn** |
| **Hafif Atlı** | Süvari (Keşif) | 100 Et, 50 Odun | **14.80 sn** | **14.16 sn** | **13.55 sn** | **12.97 sn** |
| **Ağır Atlı** | Süvari (Şövalye) | 120 Et, 65 Odun, 45 Altın | **19.74 sn** | **18.93 sn** | **18.16 sn** | **17.42 sn** |
| **Tüfekli** | Menzilli (Endüstri) | 80 Et, 55 Odun, 45 Altın | **15.98 sn** | **15.36 sn** | **14.77 sn** | **14.21 sn** |
| **Koçbaşı** | Kuşatma | 160 Odun | **34.56 sn** | **33.52 sn** | **32.53 sn** | **31.54 sn** |
| **Katapult** | Kuşatma (Menzilli) | 250 Odun, 300 Altın | **60.00 sn** | **58.32 sn** | **56.71 sn** | **55.11 sn** |
| **Mancınık** | Kuşatma (Ağır) | 300 Odun, 350 Altın | **71.80 sn** | **69.79 sn** | **67.86 sn** | **65.93 sn** |
| **Top** | Kuşatma / Topçu | 350 Taş, 200 Odun, 700 Altın | **64.20 sn** | **62.69 sn** | **61.25 sn** | **59.80 sn** |

---

## 🔍 Birim Bazında Detaylı Hesaplama Dökümü

### 1. Sopalı (Spearman / Clubman)
- **Maliyet:** 35 Et, 20 Odun
- **L0:** $(35 \times 0.04) + (20 \times 0.216) = 1.40 + 4.32 = \mathbf{5.72\text{ sn}}$
- **L1:** $(35 \times 0.0368) + (20 \times 0.20952) = 1.288 + 4.1904 = \mathbf{5.48\text{ sn}}$
- **L2:** $(35 \times 0.033856) + (20 \times 0.2033344) = 1.185 + 4.067 = \mathbf{5.25\text{ sn}}$
- **L3:** $(35 \times 0.031148) + (20 \times 0.197138) = 1.090 + 3.943 = \mathbf{5.03\text{ sn}}$

### 2. Mızraklı (Spearman)
- **Maliyet:** 40 Et, 35 Odun
- **L0:** $(40 \times 0.04) + (35 \times 0.216) = 1.60 + 7.56 = \mathbf{9.16\text{ sn}}$
- **L1:** $(40 \times 0.0368) + (35 \times 0.20952) = 1.472 + 7.333 = \mathbf{8.81\text{ sn}}$
- **L2:** $(40 \times 0.033856) + (35 \times 0.2033344) = 1.354 + 7.117 = \mathbf{8.47\text{ sn}}$
- **L3:** $(40 \times 0.031148) + (35 \times 0.197138) = 1.246 + 6.900 = \mathbf{8.15\text{ sn}}$

### 3. Okçu (Archer)
- **Maliyet:** 30 Et, 40 Odun
- **L0:** $(30 \times 0.04) + (40 \times 0.216) = 1.20 + 8.64 = \mathbf{9.84\text{ sn}}$
- **L1:** $(30 \times 0.0368) + (40 \times 0.20952) = 1.104 + 8.381 = \mathbf{9.48\text{ sn}}$
- **L2:** $(30 \times 0.033856) + (40 \times 0.2033344) = 1.016 + 8.133 = \mathbf{9.15\text{ sn}}$
- **L3:** $(30 \times 0.031148) + (40 \times 0.197138) = 0.934 + 7.886 = \mathbf{8.82\text{ sn}}$

### 4. Hafif Atlı (Light Cavalry)
- **Maliyet:** 100 Et, 50 Odun
- **L0:** $(100 \times 0.04) + (50 \times 0.216) = 4.00 + 10.80 = \mathbf{14.80\text{ sn}}$
- **L1:** $(100 \times 0.0368) + (50 \times 0.20952) = 3.680 + 10.476 = \mathbf{14.16\text{ sn}}$
- **L2:** $(100 \times 0.033856) + (50 \times 0.2033344) = 3.386 + 10.167 = \mathbf{13.55\text{ sn}}$
- **L3:** $(100 \times 0.031148) + (50 \times 0.197138) = 3.115 + 9.857 = \mathbf{12.97\text{ sn}}$

### 5. Ağır Atlı (Heavy Cavalry / Knight)
- **Maliyet:** 120 Et, 65 Odun, 45 Altın
- **L0:** $(120 \times 0.04) + (65 \times 0.216) + (45 \times 0.02) = 4.80 + 14.04 + 0.90 = \mathbf{19.74\text{ sn}}$
- **L1:** $(120 \times 0.0368) + (65 \times 0.20952) + (45 \times 0.0198) = 4.416 + 13.619 + 0.891 = \mathbf{18.93\text{ sn}}$
- **L2:** $(120 \times 0.033856) + (65 \times 0.2033344) + (45 \times 0.019602) = 4.063 + 13.217 + 0.882 = \mathbf{18.16\text{ sn}}$
- **L3:** $(120 \times 0.031148) + (65 \times 0.197138) + (45 \times 0.019406) = 3.738 + 12.814 + 0.873 = \mathbf{17.42\text{ sn}}$

### 6. Tüfekli (Rifleman)
- **Maliyet:** 80 Et, 55 Odun, 45 Altın
- **L0:** $(80 \times 0.04) + (55 \times 0.216) + (45 \times 0.02) = 3.20 + 11.88 + 0.90 = \mathbf{15.98\text{ sn}}$
- **L1:** $(80 \times 0.0368) + (55 \times 0.20952) + (45 \times 0.0198) = 2.944 + 11.524 + 0.891 = \mathbf{15.36\text{ sn}}$
- **L2:** $(80 \times 0.033856) + (55 \times 0.2033344) + (45 \times 0.019602) = 2.708 + 11.183 + 0.882 = \mathbf{14.77\text{ sn}}$
- **L3:** $(80 \times 0.031148) + (55 \times 0.197138) + (45 \times 0.019406) = 2.492 + 10.843 + 0.873 = \mathbf{14.21\text{ sn}}$

### 7. Koçbaşı (Battering Ram)
- **Maliyet:** 160 Odun
- **L0:** $160 \times 0.216 = \mathbf{34.56\text{ sn}}$
- **L1:** $160 \times 0.20952 = \mathbf{33.52\text{ sn}}$
- **L2:** $160 \times 0.203334 = \mathbf{32.53\text{ sn}}$
- **L3:** $160 \times 0.197138 = \mathbf{31.54\text{ sn}}$

### 8. Katapult (Catapult)
- **Maliyet:** 250 Odun, 300 Altın
- **L0:** $(250 \times 0.216) + (300 \times 0.02) = 54.00 + 6.00 = \mathbf{60.00\text{ sn}}$
- **L1:** $(250 \times 0.20952) + (300 \times 0.0198) = 52.380 + 5.940 = \mathbf{58.32\text{ sn}}$
- **L2:** $(250 \times 0.203334) + (300 \times 0.019602) = 50.834 + 5.881 = \mathbf{56.71\text{ sn}}$
- **L3:** $(250 \times 0.197138) + (300 \times 0.019406) = 49.284 + 5.822 = \mathbf{55.11\text{ sn}}$

### 9. Mancınık (Trebuchet / Heavy Catapult)
- **Maliyet:** 300 Odun, 350 Altın
- **L0:** $(300 \times 0.216) + (350 \times 0.02) = 64.80 + 7.00 = \mathbf{71.80\text{ sn}}$
- **L1:** $(300 \times 0.20952) + (350 \times 0.0198) = 62.856 + 6.930 = \mathbf{69.79\text{ sn}}$
- **L2:** $(300 \times 0.203334) + (350 \times 0.019602) = 61.000 + 6.861 = \mathbf{67.86\text{ sn}}$
- **L3:** $(300 \times 0.197138) + (350 \times 0.019406) = 59.141 + 6.792 = \mathbf{65.93\text{ sn}}$

### 10. Top (Cannon)
- **Maliyet:** 350 Taş, 200 Odun, 700 Altın
- **L0:** $(350 \times 0.02) + (200 \times 0.216) + (700 \times 0.02) = 7.00 + 43.20 + 14.00 = \mathbf{64.20\text{ sn}}$
- **L1:** $(350 \times 0.0198) + (200 \times 0.20952) + (700 \times 0.0198) = 6.930 + 41.904 + 13.860 = \mathbf{62.69\text{ sn}}$
- **L2:** $(350 \times 0.019602) + (200 \times 0.203334) + (700 \times 0.019602) = 6.861 + 40.667 + 13.721 = \mathbf{61.25\text{ sn}}$
- **L3:** $(350 \times 0.019406) + (200 \times 0.197138) + (700 \times 0.019406) = 6.792 + 39.428 + 13.584 = \mathbf{59.80\text{ sn}}$

---

## 🎯 Sonuç ve Entegrasyon
Bu güncellenmiş tablo, askeri birimlerin seviyeye bağlı üretim hızı optimizasyonlarını katlanarak (multiplicative) azalan katsayılarla tam doğrusal ve matematiksel bir tutarlılıkla sunmaktadır.
