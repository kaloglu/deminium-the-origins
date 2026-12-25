# Dominium - The Origins: Oyun Genel Vizyonu

## 🎮 Proje Hakkında
**Dominium - The Origins**, Android platformu için Jetpack Compose ile geliştirilmiş, klasik strateji oyunları olan **Age of Empires** ve **Civilization** serilerinden esinlenen sıra tabanlı/gerçek zamanlı hibrit bir 4X strateji oyunudur. Oyuncular, Taş Devri'nden başlayarak Gelecek Çağ'a kadar medeniyetlerini evrimleştirmeli, kaynak yönetmeli, ordu kurmalı ve 1v1 yapay zeka rakibine karşı üstünlük kurmalıdır.

## 🗺️ Harita ve Çevresel Mekanikler
- **Grid Sistemi:** 30x30 ila 50x50 karelerden oluşan dinamik karo (tile) tabanlı harita mimarisi (`MapGrid`, `MapTile`, `TerrainType`).
- **Arazi Türleri:** Çayır, Orman, Dağ, Su/Nehir ve Maden damarları. Her arazi türü hareket maliyetini ve kaynak toplama verimliliğini etkiler.
- **Savaş Sisi (Fog of War):** Keşfedilmemiş veya birimlerin görüş alanı dışındaki bölgeler sis ile kaplıdır. Birimlerin ve binaların etrafındaki görüş menzili, keşif dinamiklerini belirler.

## 🤖 1v1 Yapay Zeka (AI) Rakip
- Oyuncu ile eşdeğer kaynak yönetim mekaniklerine sahip otonom AI rakip (`AIController`).
- Zorluk seviyelerine göre kaynak toplama hızları, üs kurma stratejileri ve saldırı dalgaları (Attack Waves) şekillenir.

## ⏳ Çağ Evrimi (Age Progression)
- Taş Devri (Stone Age) ➔ Bronz Devri ➔ Orta Çağ ➔ Endüstri Çağı ➔ Gelecek Çağ (Future Age).
- Her çağ atlama (`AgeUpSection`), yeni binaların, birimlerin (sopalı askerlerden gelecek çağ tanklarına) ve teknoloji bonuslarının kilidini açar.
