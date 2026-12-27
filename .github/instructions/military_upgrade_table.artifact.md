# Dominium - Askeri Birimler Kademeli Üretim ve Terfi Süreleri Tablosu

Bu belge, **Dominium - The Origins** projesindeki tüm askeri birimlerin (piyade, okçu, süvari, kuşatma ve ağır araç sınıfları) kaynak maliyetlerine dayalı temel eğitim sürelerini ve net bileşik çarpan formülüne ($Süre = KaynakGereksinimi \times BirimSüresi \times L_1 \times L_2 \times L_3$) göre terfi/geliştirme seviyelerine ($L_0, L_1, L_2, L_3$) göre güncellenmiş üretim sürelerini gösteren resmi referans tablosudur.

---

## 🌐 Kaskad Çarpan (Cascading Multiplier) Mimarisi ve Evrensel Formül

Tüm askeri birimlerin eğitim ve üretim süreleri hesaplanmasında, kademeli terfi çarpanlarına ek olarak evrensel ve modüler **Kaskad Çarpan (Cascading Multiplier) Mimarisi** entegre edilmiştir. Bu yapı; Irk, Asker Sınıfı ve Global Araştırma çarpanlarını dinamik olarak harmanlar.

### 📐 Evrensel Kaskad Formülü
$$\text{Süre} = \sum (\text{KaynakGereksinimi} \times \text{BirimEritmeSüresi} \times L_1 \times L_2 \times L_3 \times \text{IrkÇarpanı} \times \text{SınıfÇarpanı} \times \text{GlobalAraştırmaÇarpanı})$$

### 💡 Çarpan Kuralları ve Varsayılan Değerler:
- **Irk Çarpanı ($\text{IrkÇarpanı}$):** İlgili ırkın birimlerine özel hızlandırma/yavaşlatma katsayısıdır. Uymayan ırk ve birimler için daima **`1.0` (nötr)** kabul edilir.
- **Asker Sınıfı Çarpanı ($\text{SınıfÇarpanı}$):** Belirli sınıflara (piyade, süvari, okçu, kuşatma vb.) yönelik bina/teknoloji bonusudur. İlgili sınıfa ait olmayan birimlerde daima **`1.0` (nötr)** değerini alır.
- **Global Araştırma Çarpanı ($\text{GlobalAraştırmaÇarpanı}$):** Genel çağ veya akademi araştırmalarının etkisidir. Eşleşme yoksa **`1.0` (nötr)** olarak uygulanır.

---

## ⚙️ Güncellenmiş Hesaplama Formülleri ve Katsayılar

### 1. Kaynak Başı Temel Süre Katsayıları (Seviye 0 - L0)
Askeri birimlerin temel eğitim süresi ($B$), üretimde kullanılan kaynak miktarları ve birim süre katsayıları ile hesaplanır:
- **1 birim Yemek (Et):** $0.04$ saniye
- **1 birim Odun:** $0.216$ saniye
- **1 birim Altın ve Taş:** $0.02$ saniye

### 2. Seviye Bazlı Net Bileşik Çarpan Katsayıları
Her seviyede geçerli olan net bileşik çarpanlar:
- **Yemek (Et):** $0.91$
- **Odun:** $0.97$
- **Altın ve Taş:** $0.99$

Seviyelere göre çarpan kümülatif katlanma oranları ($n \in \{0, 1, 2, 3\}$):
- **Yemek (Et):** $0.04 \times (0.91)^n$ sn
  - L0 ($n=0$): $0.04000\text{ sn}$
  - L1 ($n=1$): $0.03640\text{ sn}$
  - L2 ($n=2$): $0.03312\text{ sn}$
  - L3 ($n=3$): $0.03014\text{ sn}$
- **Odun:** $0.216 \times (0.97)^n$ sn
  - L0 ($n=0$): $0.21600\text{ sn}$
  - L1 ($n=1$): $0.20952\text{ sn}$
  - L2 ($n=2$): $0.20323\text{ sn}$
  - L3 ($n=3$): $0.19714\text{ sn}$
- **Altın ve Taş:** $0.02 \times (0.99)^n$ sn
  - L0 ($n=0$): $0.02000\text{ sn}$
  - L1 ($n=1$): $0.01980\text{ sn}$
  - L2 ($n=2$): $0.01960\text{ sn}$
  - L3 ($n=3$): $0.01941\text{ sn}$

---

## 📊 Tüm Askeri Birimler Kademeli Üretim Süreleri Tablosu

| Birim Adı | Sınıf / Çağ | Kaynak Maliyeti | Temel Süre (L0) | Kıdemli (L1) | Usta (L2) | Seçkin (L3) |
| :--- | :--- | :--- | :---: | :---: | :---: | :---: |
| **Sopalı** | Piyade (Erken) | 35 Et, 20 Odun | **5.72 sn** | **5.46 sn** | **5.22 sn** | **5.00 sn** |
| **Mızraklı** | Piyade (Savunma) | 40 Et, 35 Odun | **9.16 sn** | **8.79 sn** | **8.44 sn** | **8.11 sn** |
| **Okçu** | Menzilli | 30 Et, 40 Odun | **9.84 sn** | **9.47 sn** | **9.12 sn** | **8.79 sn** |
| **Hafif Atlı** | Süvari (Keşif) | 100 Et, 50 Odun | **14.80 sn** | **14.12 sn** | **13.47 sn** | **12.87 sn** |
| **Ağır Atlı** | Süvari (Şövalye) | 120 Et, 65 Odun, 45 Altın | **19.74 sn** | **18.88 sn** | **18.07 sn** | **17.30 sn** |
| **Tüfekli** | Menzilli (Endüstri) | 80 Et, 55 Odun, 45 Altın | **15.98 sn** | **15.33 sn** | **14.71 sn** | **14.13 sn** |
| **Koçbaşı** | Kuşatma | 160 Odun | **34.56 sn** | **33.52 sn** | **32.52 sn** | **31.54 sn** |
| **Katapult** | Kuşatma (Menzilli) | 250 Odun, 300 Altın | **60.00 sn** | **58.32 sn** | **56.69 sn** | **55.11 sn** |
| **Mancınık** | Kuşatma (Ağır) | 300 Odun, 350 Altın | **71.80 sn** | **69.79 sn** | **67.83 sn** | **65.93 sn** |
| **Top** | Kuşatma / Topçu | 200 Odun, 350 Taş, 700 Altın | **64.20 sn** | **62.69 sn** | **61.23 sn** | **59.80 sn** |

---

## 🔍 Birim Bazında Detaylı Hesaplama Dökümü

### 1. Sopalı
- **Maliyet:** 35 Et, 20 Odun
- **L0:** $(35 \times 0.04 \times 1.0) + (20 \times 0.216 \times 1.0) = \mathbf{5.72\text{ sn}}$
- **L1:** $(35 \times 0.04 \times 0.91) + (20 \times 0.216 \times 0.97) = \mathbf{5.46\text{ sn}}$
- **L2:** $(35 \times 0.04 \times 0.91^2) + (20 \times 0.216 \times 0.97^2) = \mathbf{5.22\text{ sn}}$
- **L3:** $(35 \times 0.04 \times 0.91^3) + (20 \times 0.216 \times 0.97^3) = \mathbf{5.00\text{ sn}}$

### 2. Mızraklı
- **Maliyet:** 40 Et, 35 Odun
- **L0:** $(40 \times 0.04 \times 1.0) + (35 \times 0.216 \times 1.0) = \mathbf{9.16\text{ sn}}$
- **L1:** $(40 \times 0.04 \times 0.91) + (35 \times 0.216 \times 0.97) = \mathbf{8.79\text{ sn}}$
- **L2:** $(40 \times 0.04 \times 0.91^2) + (35 \times 0.216 \times 0.97^2) = \mathbf{8.44\text{ sn}}$
- **L3:** $(40 \times 0.04 \times 0.91^3) + (35 \times 0.216 \times 0.97^3) = \mathbf{8.11\text{ sn}}$

### 3. Okçu
- **Maliyet:** 30 Et, 40 Odun
- **L0:** $(30 \times 0.04 \times 1.0) + (40 \times 0.216 \times 1.0) = \mathbf{9.84\text{ sn}}$
- **L1:** $(30 \times 0.04 \times 0.91) + (40 \times 0.216 \times 0.97) = \mathbf{9.47\text{ sn}}$
- **L2:** $(30 \times 0.04 \times 0.91^2) + (40 \times 0.216 \times 0.97^2) = \mathbf{9.12\text{ sn}}$
- **L3:** $(30 \times 0.04 \times 0.91^3) + (40 \times 0.216 \times 0.97^3) = \mathbf{8.79\text{ sn}}$

### 4. Hafif Atlı
- **Maliyet:** 100 Et, 50 Odun
- **L0:** $(100 \times 0.04 \times 1.0) + (50 \times 0.216 \times 1.0) = \mathbf{14.80\text{ sn}}$
- **L1:** $(100 \times 0.04 \times 0.91) + (50 \times 0.216 \times 0.97) = \mathbf{14.12\text{ sn}}$
- **L2:** $(100 \times 0.04 \times 0.91^2) + (50 \times 0.216 \times 0.97^2) = \mathbf{13.47\text{ sn}}$
- **L3:** $(100 \times 0.04 \times 0.91^3) + (50 \times 0.216 \times 0.97^3) = \mathbf{12.87\text{ sn}}$

### 5. Ağır Atlı
- **Maliyet:** 120 Et, 65 Odun, 45 Altın
- **L0:** $(120 \times 0.04 \times 1.0) + (65 \times 0.216 \times 1.0) + (45 \times 0.02 \times 1.0) = \mathbf{19.74\text{ sn}}$
- **L1:** $(120 \times 0.04 \times 0.91) + (65 \times 0.216 \times 0.97) + (45 \times 0.02 \times 0.99) = \mathbf{18.88\text{ sn}}$
- **L2:** $(120 \times 0.04 \times 0.91^2) + (65 \times 0.216 \times 0.97^2) + (45 \times 0.02 \times 0.99^2) = \mathbf{18.07\text{ sn}}$
- **L3:** $(120 \times 0.04 \times 0.91^3) + (65 \times 0.216 \times 0.97^3) + (45 \times 0.02 \times 0.99^3) = \mathbf{17.30\text{ sn}}$

### 6. Tüfekli
- **Maliyet:** 80 Et, 55 Odun, 45 Altın
- **L0:** $(80 \times 0.04 \times 1.0) + (55 \times 0.216 \times 1.0) + (45 \times 0.02 \times 1.0) = \mathbf{15.98\text{ sn}}$
- **L1:** $(80 \times 0.04 \times 0.91) + (55 \times 0.216 \times 0.97) + (45 \times 0.02 \times 0.99) = \mathbf{15.33\text{ sn}}$
- **L2:** $(80 \times 0.04 \times 0.91^2) + (55 \times 0.216 \times 0.97^2) + (45 \times 0.02 \times 0.99^2) = \mathbf{14.71\text{ sn}}$
- **L3:** $(80 \times 0.04 \times 0.91^3) + (55 \times 0.216 \times 0.97^3) + (45 \times 0.02 \times 0.99^3) = \mathbf{14.13\text{ sn}}$

### 7. Koçbaşı
- **Maliyet:** 160 Odun
- **L0:** $(160 \times 0.216 \times 1.0) = \mathbf{34.56\text{ sn}}$
- **L1:** $(160 \times 0.216 \times 0.97) = \mathbf{33.52\text{ sn}}$
- **L2:** $(160 \times 0.216 \times 0.97^2) = \mathbf{32.52\text{ sn}}$
- **L3:** $(160 \times 0.216 \times 0.97^3) = \mathbf{31.54\text{ sn}}$

### 8. Katapult
- **Maliyet:** 250 Odun, 300 Altın
- **L0:** $(250 \times 0.216 \times 1.0) + (300 \times 0.02 \times 1.0) = \mathbf{60.00\text{ sn}}$
- **L1:** $(250 \times 0.216 \times 0.97) + (300 \times 0.02 \times 0.99) = \mathbf{58.32\text{ sn}}$
- **L2:** $(250 \times 0.216 \times 0.97^2) + (300 \times 0.02 \times 0.99^2) = \mathbf{56.69\text{ sn}}$
- **L3:** $(250 \times 0.216 \times 0.97^3) + (300 \times 0.02 \times 0.99^3) = \mathbf{55.11\text{ sn}}$

### 9. Mancınık
- **Maliyet:** 300 Odun, 350 Altın
- **L0:** $(300 \times 0.216 \times 1.0) + (350 \times 0.02 \times 1.0) = \mathbf{71.80\text{ sn}}$
- **L1:** $(300 \times 0.216 \times 0.97) + (350 \times 0.02 \times 0.99) = \mathbf{69.79\text{ sn}}$
- **L2:** $(300 \times 0.216 \times 0.97^2) + (350 \times 0.02 \times 0.99^2) = \mathbf{67.83\text{ sn}}$
- **L3:** $(300 \times 0.216 \times 0.97^3) + (350 \times 0.02 \times 0.99^3) = \mathbf{65.93\text{ sn}}$

### 10. Top
- **Maliyet:** 200 Odun, 350 Taş, 700 Altın
- **L0:** $(200 \times 0.216 \times 1.0) + (350 \times 0.02 \times 1.0) + (700 \times 0.02 \times 1.0) = \mathbf{64.20\text{ sn}}$
- **L1:** $(200 \times 0.216 \times 0.97) + (350 \times 0.02 \times 0.99) + (700 \times 0.02 \times 0.99) = \mathbf{62.69\text{ sn}}$
- **L2:** $(200 \times 0.216 \times 0.97^2) + (350 \times 0.02 \times 0.99^2) + (700 \times 0.02 \times 0.99^2) = \mathbf{61.23\text{ sn}}$
- **L3:** $(200 \times 0.216 \times 0.97^3) + (350 \times 0.02 \times 0.99^3) + (700 \times 0.02 \times 0.99^3) = \mathbf{59.80\text{ sn}}$

---

## 🎯 Sonuç ve Entegrasyon
Bu güncellenmiş tablo, net bileşik çarpan formülüne ve Kaskad Çarpan Mimarisine göre askeri birimlerin üretim hızı optimizasyonlarını tam matematiksel tutarlılıkla ve Türkçe açıklamalarla yansıtmaktadır.
