# Dominium - Askeri Birimler Kademeli Üretim ve Terfi Süreleri Tablosu

Bu belge, **Dominium - The Origins** projesindeki tüm askeri birimlerin (piyade, okçu, süvari, kuşatma ve ağır araç sınıfları) kaynak maliyetlerine dayalı temel eğitim sürelerini ve terfi/geliştirme seviyelerine ($L0, L1, L2, L3$) göre katlanarak hızlanan üretim sürelerini gösteren resmi referans tablosudur.

---

## ⚙️ Güncellenmiş Hesaplama Formülleri ve Katsayılar

### 1. Kaynak Başı Temel Süre Katsayıları (Seviye 0 - L0)
Askeri birimlerin temel eğitim süresi ($B$), üretimde kullanılan kaynak miktarları ve birim süre katsayıları ile hesaplanır:
- **1 birim Yemek (Et):** $0.04$ saniye
- **1 birim Odun:** $0.216$ saniye
- **1 birim Altın ve Taş:** $0.02$ saniye

### 2. Seviye Bazlı Katlanmalı Hızlanma Mantığı
Revize edilen gelişim oranlarına göre her kademede ($n \in \{0, 1, 2, 3\}$) kaynak türüne göre üretim süreleri katlanarak (çarpımsal olarak) azalmaktadır:
- **Yemek (Et) birim süresi:** Her kademede **%0.9** daha hızlı ($0.04 \times (0.991)^n$ sn)
  - L0: $0.04000\text{ sn}$
  - L1: $0.03964\text{ sn}$
  - L2: $0.03928\text{ sn}$
  - L3: $0.03893\text{ sn}$
- **Odun birim süresi:** Her kademede **%0.4** daha hızlı ($0.216 \times (0.996)^n$ sn)
  - L0: $0.21600\text{ sn}$
  - L1: $0.21514\text{ sn}$
  - L2: $0.21428\text{ sn}$
  - L3: $0.21342\text{ sn}$
- **Altın ve Taş birim süresi:** Her kademede **%0.15** daha hızlı ($0.02 \times (0.9985)^n$ sn)
  - L0: $0.02000\text{ sn}$
  - L1: $0.01997\text{ sn}$
  - L2: $0.01994\text{ sn}$
  - L3: $0.01991\text{ sn}$

---

## 📊 Tüm Askeri Birimler Kademeli Üretim Süreleri Tablosu

| Birim Adı | Sınıf / Çağ | Kaynak Maliyeti | Temel Süre (L0) | Kıdemli (L1) | Usta (L2) | Seçkin (L3) |
| :--- | :--- | :--- | :---: | :---: | :---: | :---: |
| **Sopalı** | Piyade (Erken) | 35 Et, 20 Odun | **5.72 sn** | **5.69 sn** | **5.66 sn** | **5.63 sn** |
| **Mızraklı** | Piyade (Savunma) | 40 Et, 35 Odun | **9.16 sn** | **9.12 sn** | **9.07 sn** | **9.03 sn** |
| **Okçu** | Menzilli | 30 Et, 40 Odun | **9.84 sn** | **9.79 sn** | **9.75 sn** | **9.70 sn** |
| **Hafif Atlı** | Süvari (Keşif) | 100 Et, 50 Odun | **14.80 sn** | **14.72 sn** | **14.64 sn** | **14.56 sn** |
| **Ağır Atlı** | Süvari (Şövalye) | 120 Et, 65 Odun, 45 Altın | **19.74 sn** | **19.64 sn** | **19.54 sn** | **19.44 sn** |
| **Tüfekli** | Menzilli (Endüstri) | 80 Et, 55 Odun, 45 Altın | **15.98 sn** | **15.90 sn** | **15.83 sn** | **15.75 sn** |
| **Koçbaşı** | Kuşatma | 160 Odun | **34.56 sn** | **34.42 sn** | **34.28 sn** | **34.15 sn** |
| **Katapult** | Kuşatma (Menzilli) | 250 Odun, 300 Altın | **60.00 sn** | **59.77 sn** | **59.55 sn** | **59.33 sn** |
| **Mancınık** | Kuşatma (Ağır) | 300 Odun, 350 Altın | **71.80 sn** | **71.53 sn** | **71.26 sn** | **70.99 sn** |
| **Top** | Kuşatma / Topçu | 200 Odun, 350 Taş, 700 Altın | **64.20 sn** | **64.00 sn** | **63.79 sn** | **63.59 sn** |

---

## 🔍 Birim Bazında Detaylı Hesaplama Dökümü

### 1. Sopalı
- **Maliyet:** 35 Et, 20 Odun
- **L0:** $(35 \times 0.040000) + (20 \times 0.216000) = \mathbf{5.72\text{ sn}}$
- **L1:** $(35 \times 0.039640) + (20 \times 0.215136) = \mathbf{5.69\text{ sn}}$
- **L2:** $(35 \times 0.039283) + (20 \times 0.214275) = \mathbf{5.66\text{ sn}}$
- **L3:** $(35 \times 0.038930) + (20 \times 0.213418) = \mathbf{5.63\text{ sn}}$

### 2. Mızraklı
- **Maliyet:** 40 Et, 35 Odun
- **L0:** $(40 \times 0.040000) + (35 \times 0.216000) = \mathbf{9.16\text{ sn}}$
- **L1:** $(40 \times 0.039640) + (35 \times 0.215136) = \mathbf{9.12\text{ sn}}$
- **L2:** $(40 \times 0.039283) + (35 \times 0.214275) = \mathbf{9.07\text{ sn}}$
- **L3:** $(40 \times 0.038930) + (35 \times 0.213418) = \mathbf{9.03\text{ sn}}$

### 3. Okçu
- **Maliyet:** 30 Et, 40 Odun
- **L0:** $(30 \times 0.040000) + (40 \times 0.216000) = \mathbf{9.84\text{ sn}}$
- **L1:** $(30 \times 0.039640) + (40 \times 0.215136) = \mathbf{9.79\text{ sn}}$
- **L2:** $(30 \times 0.039283) + (40 \times 0.214275) = \mathbf{9.75\text{ sn}}$
- **L3:** $(30 \times 0.038930) + (40 \times 0.213418) = \mathbf{9.70\text{ sn}}$

### 4. Hafif Atlı
- **Maliyet:** 100 Et, 50 Odun
- **L0:** $(100 \times 0.040000) + (50 \times 0.216000) = \mathbf{14.80\text{ sn}}$
- **L1:** $(100 \times 0.039640) + (50 \times 0.215136) = \mathbf{14.72\text{ sn}}$
- **L2:** $(100 \times 0.039283) + (50 \times 0.214275) = \mathbf{14.64\text{ sn}}$
- **L3:** $(100 \times 0.038930) + (50 \times 0.213418) = \mathbf{14.56\text{ sn}}$

### 5. Ağır Atlı
- **Maliyet:** 120 Et, 65 Odun, 45 Altın
- **L0:** $(120 \times 0.040000) + (65 \times 0.216000) + (45 \times 0.020000) = \mathbf{19.74\text{ sn}}$
- **L1:** $(120 \times 0.039640) + (65 \times 0.215136) + (45 \times 0.019970) = \mathbf{19.64\text{ sn}}$
- **L2:** $(120 \times 0.039283) + (65 \times 0.214275) + (45 \times 0.019940) = \mathbf{19.54\text{ sn}}$
- **L3:** $(120 \times 0.038930) + (65 \times 0.213418) + (45 \times 0.019910) = \mathbf{19.44\text{ sn}}$

### 6. Tüfekli
- **Maliyet:** 80 Et, 55 Odun, 45 Altın
- **L0:** $(80 \times 0.040000) + (55 \times 0.216000) + (45 \times 0.020000) = \mathbf{15.98\text{ sn}}$
- **L1:** $(80 \times 0.039640) + (55 \times 0.215136) + (45 \times 0.019970) = \mathbf{15.90\text{ sn}}$
- **L2:** $(80 \times 0.039283) + (55 \times 0.214275) + (45 \times 0.019940) = \mathbf{15.83\text{ sn}}$
- **L3:** $(80 \times 0.038930) + (55 \times 0.213418) + (45 \times 0.019910) = \mathbf{15.75\text{ sn}}$

### 7. Koçbaşı
- **Maliyet:** 160 Odun
- **L0:** $(160 \times 0.216000) = \mathbf{34.56\text{ sn}}$
- **L1:** $(160 \times 0.215136) = \mathbf{34.42\text{ sn}}$
- **L2:** $(160 \times 0.214275) = \mathbf{34.28\text{ sn}}$
- **L3:** $(160 \times 0.213418) = \mathbf{34.15\text{ sn}}$

### 8. Katapult
- **Maliyet:** 250 Odun, 300 Altın
- **L0:** $(250 \times 0.216000) + (300 \times 0.020000) = \mathbf{60.00\text{ sn}}$
- **L1:** $(250 \times 0.215136) + (300 \times 0.019970) = \mathbf{59.77\text{ sn}}$
- **L2:** $(250 \times 0.214275) + (300 \times 0.019940) = \mathbf{59.55\text{ sn}}$
- **L3:** $(250 \times 0.213418) + (300 \times 0.019910) = \mathbf{59.33\text{ sn}}$

### 9. Mancınık
- **Maliyet:** 300 Odun, 350 Altın
- **L0:** $(300 \times 0.216000) + (350 \times 0.020000) = \mathbf{71.80\text{ sn}}$
- **L1:** $(300 \times 0.215136) + (350 \times 0.019970) = \mathbf{71.53\text{ sn}}$
- **L2:** $(300 \times 0.214275) + (350 \times 0.019940) = \mathbf{71.26\text{ sn}}$
- **L3:** $(300 \times 0.213418) + (350 \times 0.019910) = \mathbf{70.99\text{ sn}}$

### 10. Top
- **Maliyet:** 200 Odun, 350 Taş, 700 Altın
- **L0:** $(200 \times 0.216000) + (350 \times 0.020000) + (700 \times 0.020000) = \mathbf{64.20\text{ sn}}$
- **L1:** $(200 \times 0.215136) + (350 \times 0.019970) + (700 \times 0.019970) = \mathbf{64.00\text{ sn}}$
- **L2:** $(200 \times 0.214275) + (350 \times 0.019940) + (700 \times 0.019940) = \mathbf{63.79\text{ sn}}$
- **L3:** $(200 \times 0.213418) + (350 \times 0.019910) + (700 \times 0.019910) = \mathbf{63.59\text{ sn}}$

---

## 🎯 Sonuç ve Entegrasyon
Bu güncellenmiş tablo, revize edilen kademeli gelişim oranlarına (%0.9 et, %0.4 odun, %0.15 altın ve taş) göre askeri birimlerin üretim hızı optimizasyonlarını tam matematiksel tutarlılıkla yansıtmaktadır.
