# Köylü (Villager) Talimatları ve Ekonomik/İnşaat Formülleri

## 🧑‍🌾 Genel Bakış
Köylü, oyunun ekonomik omurgasıdır. Medeniyetin inşası, kaynakların toplanması (odun, taş, altın, yemek) ve yeni binaların yükseltilmesi tamamen köylülerin çalışmasına bağlıdır.

## 🏗️ 1. İnşaat ve Çekiç Kuralları
- **Temel Köylü:** 1 saniyede 5 çekiç darbesi vurur, her çekiç 2 birim (can/yapı) üretir (Temel üretim hızı: `5 × 2 = 10` can/sn).
- **Demirci Çekiç Geliştirmesi:** Her çekiç darbesi %10 daha fazla yapı birimi (can) üretir (`2 × (1 + 0,1 × seviye)`).
- **Üniversite Mimarlık Eğitimi:** Saniyede vurulan çekiç sayısı %10 artar (`5 × (1 + 0,1 × seviye)`).
- **İnşaat Süresi Formülü:**
  `süre (sn) = bina canı / (köylü sayısı × çekiç darbesi/sn × darbe başına can)`

### Detaylı Örnek Hesaplama (Örn. 180 Canlık Bina / Ev):
- **Temel Durum (1 Köylü, Geliştirme Yok):**
  `180 / (1 × 5 × 2) = 18,0` sn.
- **Üniversite Mimarlık Eğitimi Seviye 1:**
  Saniyede çekiç hızı `5 × 1,1 = 5,5` çekiç/sn.
  `180 / (1 × 5,5 × 2) = 180 / 11 = 16,36` sn (18 sn -> 16.36 sn).
- **Demirci Çekiç Geliştirmesi Seviye 1:**
  Her çekiç `2 × 1,1 = 2,2` birim üretir.
  `180 / (1 × 5 × 2,2) = 180 / 11 = 16,36` sn.
- **İki Geliştirme De Seviye 1:**
  `180 / (1 × 5,5 × 2,2) = 180 / 12,1 = 14,88` sn.

---

## 🪵 2. Odun Toplama Kuralları
- **Temel Köylü:** 1 saniyede 1 balta vuruşu yapar, her balta vuruşu 0.7 odun toplar (Temel odun hızı: `1 × 0,7 = 0,7` odun/sn).
- **Demirci Balta Geliştirmesi:** Her balta vuruşunda %10 daha fazla odun toplanır (`0,7 × (1 + 0,1 × seviye)`).
- **Oduncu Kampı Odunculuk Geliştirmesi:** Saniyede balta vurma hızı %10 artar (`1 × (1 + 0,1 × seviye)` - örn. 1. seviyede 1.1 balta/sn).

---

## ⛏️ 3. Taş ve Altın Toplama Kuralları

### Taş Toplama:
- **Temel Köylü:** Saniyede 0.8 kazma vuruşu yapar, her kazma vuruşu 0.9 taş toplar (Temel taş hızı: `0,8 × 0,9 = 0,72` taş/sn).
- **Demirci Kazma Geliştirmesi:** Her kazma vuruşunda %10 daha fazla taş üretilir (`0,9 × (1 + 0,1 × seviye)`).
- **Maden Taş Uzmanlığı:** Saniyede vurulan kazma sayısı %10 artar (`0,8 × (1 + 0,1 × seviye)`).

### Altın Toplama:
- **Temel Köylü:** Saniyede 0.8 kazma vuruşu yapar, her kazma vuruşu 0.9 altın toplar (Temel altın hızı: `0,8 × 0,9 = 0,72` altın/sn).
- **Demirci Altın Geliştirmesi:** Her kazma vuruşunda %10 daha fazla altın üretilir (`0,9 × (1 + 0,1 × seviye)`).
- **Maden Altın Uzmanlığı:** Saniyede vurulan kazma sayısı %10 artar (`0,8 × (1 + 0,1 × seviye)`).

## ⚙️ Roller ve Kaynak Taşıma
1. **Çiftçi (Farmer):** Yemek toplar.
2. **Oduncu (Lumberjack):** Odun keser.
3. **Madenci (Miner):** Taş ve altın kazar.
4. **İnşaatçı (Builder):** Binaları inşa eder.
