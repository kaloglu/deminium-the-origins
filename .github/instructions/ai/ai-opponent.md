# Yapay Zeka Rakip (AI Opponent) Talimatları

## 🤖 Genel Bakış
1v1 oyun modunda oyuncunun rakibi olan otonom yapay zeka sistemidir (`AIController`). Oyuncuyla aynı kurallara, kaynaklara ve inşaat mantığına sahiptir.

## ⚙️ Temel Davranış Modülleri
1. **Kaynak Toplama (Gathering):** Köylülerini otomatik olarak ormanlara, madenlere ve yemek kaynaklarına yönlendirir.
2. **Üs Kurma ve Gelişme (Base Building):** Şehir Merkezi çevresine evler, oduncu kampları ve barakalar inşa eder; zamanı geldiğinde çağ atlar.
3. **Ordu Kurma ve Saldırı Dalgaları (Attack Waves):** Belirli zaman aralıklarında veya ordu gücü yeter seviyeye ulaştığında oyuncunun üssüne doğru koordineli saldırı dalgaları düzenler.
4. **Zorluk Seviyeleri:** Kolay, Normal ve Zor modlarında AI'nın kaynak toplama bonusları ve karar verme frekansları dinamik olarak ayarlanır.
