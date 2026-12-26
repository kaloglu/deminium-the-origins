# Harita Üretimi ve Ölçekleme Talimatları

## 1. Amaç

Bu belge, Dominium - The Origins oyunu için dünya grid'i, viewport, rastgele harita seçimi, arazi, kaynak, üs yerleşimi ve test kurallarını tanımlar.

Uygulama; `MapGrid.generateDefaultMap(...)` içindeki sabit kodlanmış arazi ve kaynak düzenini tohumlanabilir bir harita üretim sistemiyle değiştirmelidir.

## 2. Koordinat ve Grid Modeli

- Dünya koordinatları tam sayı grid koordinatlarıdır: `x` yatay, `y` dikey eksendir.
- Dünya dikdörtgen bir grid'dir: `MapTile(x, y, terrain, resource)`.
- Varsayılan dikey dünya boyutu `30x50` tile'dır.
- Varsayılan kare dünya boyutu `30x30` tile'dır.
- Oyuncu ve yapay zekâ üsleri sabit bir merkez koordinata bağlı kalmamalıdır.
- Geçiş tamamlanana kadar mevcut `30x30` çağrıları geçerli kalır. `30x30` harita desteklenen bir preset'tir, tek olası boyut değildir.
- `MapGrid.width` ve `MapGrid.height`, görünen viewport'ın değil dünyanın boyutlarını temsil etmelidir.

### 2.1 Uyarlanabilir Boyutlar

Şu en-boy oranı politikası kullanılmalıdır:

- Dikey: `30` sütun ve `50` satır.
- Kare veya yakına kare: `30` sütun ve `30` satır.
- Geniş/dikey olmayan ekran: kullanılabilir logical viewport'a uygun preset seçilir; dikey en yüksek değer sabit dünya yüksekliği olarak kullanılmaz.
- Döndürme veya yeniden boyutlandırma sırasında aynı dünya tohumu ve tile'lar korunur. Yalnızca viewport ile kamera ölçeği değişir.

Varsayılan kamera ölçeği yaklaşık olarak şunları göstermelidir:

- Kare viewport'ta varsayılan zoom: `5x5` tile.
- En uzak zoom-out: `10x10` tile.
- Kare olmayan viewport'larda kısa kenarda en az `5` tile; zoom-out'ta en az `10` tile görünmelidir.

Zoom; `tileSize` değiştirilerek veya grid yeniden oluşturularak değil, yalnızca kamera dönüşümüyle uygulanmalıdır:

```kotlin
cameraScale = 2.0f // Varsayılan: kare viewport'ta 5x5
cameraScale = 1.0f // Zoom-out: kare viewport'ta 10x10
```

`1.0f` kamera ölçeği temel tile ölçeği olmalıdır. Varsayılan ölçek `2.0f` olarak tutulmalıdır. Gerekirse ara ölçekler eklenebilir; ancak:

- Minimum ölçek: kısa kenarda 10 tile'dan az gösteren zoom-out durumu oluşmamalıdır.
- Maksimum ölçek: güvenli biçimde pan yapılamayan yakınlaştırma durumu oluşmamalıdır.
- Pan işlemi viewport'ın üretilmiş dünyanın dışına çıkmasına izin vermemelidir.

## 3. Arazi Türleri

Desteklenen arazi türleri şunlardır:

- `GRASS`: Geçilebilir, inşa edilebilir ve başlangıç clearing alanlarına uygun.
- `FOREST`: Odun kaynağı arazi türü.
- `STONE_MINE`: Taş kaynağı arazi türü.
- `GOLD_MINE`: Altın kaynağı arazi türü.
- `FOOD_SOURCE`: Yemek kaynağı arazi türü veya gelecekteki özel gıda alanı.
- `WATER`: Geçilmez veya yüksek hareket maliyetli arazi.
- `MOUNTAIN`: Geçilmez veya yüksek hareket maliyetli arazi.

Bir üs çevresine geçilmez arazi eklenmeden önce, üs ile diğer üs ve tüm kaynak kategorileri arasında en az bir garantili yol bulunmalıdır.

## 3.1 Bina, Savunma, Birim ve Nüfus Kaplaması

Her yapının ve birimin haritada kapladığı alan tile footprint'i olarak modellenmelidir. Harita, tek bir `MapTile.building` alanına bağımlı olmadan birden fazla tile'ın aynı nesneye ait olabileceği occupancy katmanı kullanmalıdır.

```kotlin
data class GridFootprint(
    val width: Int,
    val height: Int
)

data class MapOccupancy(
    val originX: Int,
    val originY: Int,
    val footprint: GridFootprint?,
    val ownerId: Int?,
    val entityId: String,
    val entityType: MapEntityType
)

enum class MapEntityType {
    BUILDING,
    DEFENSE,
    UNIT,
    RESOURCE
}
```

Binalar, savunmalar ve kaynak düğümleri için footprint alanı dolu; askerî birlik grupları için `footprint = null` olmalıdır. Birim grupları için aynı tile üzerinde şu veri tutulmalıdır:

```kotlin
data class TileUnitGroup(
    val villagers: Int = 0,
    val soldiers: Int = 0,
    val trebuchets: Int = 0,
    val catapults: Int = 0,
    val cannons: Int = 0,
    val cannonHeads: Int = 0,
    val batteringRams: Int = 0
) {
    val population: Int
        get() = villagers +
            soldiers +
            trebuchets * 2 +
            catapults * 3 +
            cannons * 3 +
            cannonHeads * 2 +
            batteringRams * 2

    val isValid: Boolean
        get() = population <= 10
}
```

Occupancy koordinatı nesnenin sol üst tile'ını ifade etmelidir. Bir nesne yalnızca alanının tamamı grid sınırları içinde ve tüm tile'ları geçerli olduğunda yerleştirilebilir veya hareket ettirilebilir.

### 3.1.1 Bina ve Savunma Boyutları

- Town Center: `4x4`.
- Odun ev, maden, çiftlik ve nüfus ev: `2x2`.
  - `WOODCUTTER_CAMP`, `MINE`, `FARM` ve `HOUSE` mevcut enum'ları bu boyut grubuna eşlenmelidir.
- Kışla: `3x3`.
- Okçu Talimhanesi: `3x3`.
- Ahır: `3x3`.
- Kuşatma Atölyesi: `3x3`.
- Üniversite: `3x4`.
- Demirci: `3x4`.
- Kale: `5x4`.
- Odun çit: `1x1`.
- Odun kapı: `1x1`.
- Taş duvar: `2x2`.
- Taş kapı: `2x2`.
- Karakol: `2x2`.
- Sur kulesi: `2x2`; taş zemin veya taş yapım gereksinimiyle kullanılmalıdır.

Bu liste açıkça olmayan ek binalar için mevcut `BuildingType` genişletilirken yeni bir footprint kaydı eklenmelidir. Boyut bilgisi render katmanından çıkarılıp tek bir footprint registry'den okunmalıdır.

### 3.1.2 Birim Kapasitesi ve Nüfus

Askeri birimler tile footprint'iyle hesaplanmamalıdır. Kişi, asker ve kuşatma birimleri bir `MapTile` üzerinde nüfus bazında gruplanabilir; bina olmayan birimler için tile kaplama modeli kullanılmaz.

- Köylü: `1 nüfus`.
- Her canlı askeri birim: `1 nüfus`.
- Mancınık: `2 nüfus`.
- Katapult: `3 nüfus`.
- Top: `3 nüfus`.
- Topbaş: `2 nüfus`.
- Bir tile üzerinde maksimum harita birim nüfusu: `10`.

Mancınık, katapult, top ve topbaş yön veya footprint'e göre ayrı bir tile alanı işgal etmez. Bunlar aynı tile üzerinde asker ve köylülerle birlikte depolanabilir. Görsel render için ek ikon, offset veya küçültülmüş sembol kullanılabilir; bu görsel yerleşim occupancy'yi değiştirmez.

Geçerli örnek: Bir tile üzerinde `1 top (3 nüfus) + 1 mancınık (2 nüfus) + 5 asker (5 nüfus) = 10 nüfus` bulunabilir. Topun yanında yalnızca aynı tile içindeki görsel offset kullanılabilir.

### 3.1.3 Çakışma ve Yerleşim Kuralları

- İki bina, savunma veya birim footprint'i aynı tile'ı işgal edemez.
- Bina ile bitişik tile kullanımında su, dağ, kaynak düğümü veya başka geçilemez arazi çakışmamalıdır.
- Bir kaynağın tile'ları yalnızca ilgili kategoriyle çakışabilir; başka bir bina veya kaynak düğümü footprint'i üstüne yerleşemez.
- Bir birim grubu hedef tile'a hareket ederken tile nüfusu `10` sınırını aşmamalıdır.
- Bir tile'daki toplam nüfusu; köylü, asker, mancınık, katapult, top ve topbaş gibi tüm birim türleri birlikte hesaplamalıdır.
- Aynı tile üzerindeki birimler yön veya boyut ayrı bir tile occupancy alanı olarak saklanmamalıdır.
- Occupancy katmanı binalar ve savunmalar için gerçek alan çakışması, birimler ve kaynaklar için ortak tile sınırı doğrulaması yapmalıdır.
- Kışla, talimhane, ahır ve kuşatma atölyesi `3x3` veya daha büyük üretim alanlarının tamamını kaplar; üretim haneleri yalnızca ilgili footprint'in dışında görünür birden fazla tile olarak verilmemelidir.
- `TOWN_CENTER`, `HOUSE`, `FARM`, `MINE`, `WOODCUTTER_CAMP`, `BARRACKS` ve `BLACKSMITH` için yapı boyutları geriye dönük uyumluluk registry'sine eklenmelidir.
- Gelecekteki `ARCHERY_RANGE`, `STABLE`, `SIEGE_WORKSHOP`, `UNIVERSITY`, `CASTLE`, `PALISADES`, `STONE_WALL`, `GATES`, `OUTPOST`, `WATCH_TOWER`, `TREBUCHET`, `CATAPULT`, `CANNON` ve `CANNON_HEAD` türleri bina veya savunma footprint registry'sine eklenmelidir. Birim türleri tile footprint registry'sine değil nüfus ve hareket modeliyle saklanmalıdır.

## 4. Kaynak Modeli

Mevcut arazi tabanlı kaynak yorumunu açık bir kaynak düğümü modeliyle değiştirmek gerekir.

```kotlin
data class MapResourceBudget(
    val terrain: TerrainType,
    val nodeCount: Int,
    val amountPerNode: Double
) {
    val totalAmount: Double
        get() = nodeCount * amountPerNode
}

data class MapResourceProfile(
    val gold: MapResourceBudget,
    val stone: MapResourceBudget,
    val wood: MapResourceBudget,
    val food: MapResourceBudget
)
```

Kurallar:

- `nodeCount`, kaynak taşıyan tile sayısıdır.
- `amountPerNode`, ilgili tile'daki başlangıç kaynak miktarıdır.
- `totalAmount`; `nodeCount` ile `amountPerNode` çarpımından hesaplanmalı, ayrı bir alan olarak saklanmamalıdır.
- Forest düğümleri birden fazla bitişik tile içerebilir; ancak tüm `amountPerNode` değerlerinin toplamı üretilen odun toplamına eşit olmalıdır.
- Yemek alanları ve av/et mekanikleri ayrı `FOOD_SOURCE` arazi türü kullanabilir. Normal otlaklar ve çiftlikler inşa edilebilir sistemler olarak kalmalıdır.
- Kaynak toplandıkça `resourceAmount` azalmalı ve sıfıra ulaştığında kaynak temizlenmelidir.
- `MapTile.resourceAmount`, harita toplamı değil tile başına değer olmalıdır.
- Kaynak değerleri serializable veya deterministik olmalıdır; harita üretimi sistem saatine veya gizli değişken duruma bağımlı olmamalıdır.

## 5. Harita Profili ve Kaynak Örnekleri

Üretilen her harita bir kaynak bütçesi içeren profil ilan etmelidir. Profiller sabit preset'ler veya belirli aralıklardan üretilen değerler olabilir.

Örnek preset A:

```text
Altın: 10 düğüm x 4.000 = 40.000
Taş:  10 düğüm x 3.000 = 30.000
Odun: 300 düğüm x 500 = 150.000
Yemek: 100 düğüm x 500 = 50.000
```

Örnek preset B:

```text
Altın: 8 düğüm x 4.000 = 32.000
Taş:  11 düğüm x 3.000 = 33.000
Odun: 400 düğüm x 500 = 200.000
Yemek: 150 düğüm x 500 = 75.000
```

Örnek preset C:

```text
Altın: 20 düğüm x 4.000 = 80.000
Taş:   5 düğüm x 3.000 = 15.000
Odun: 200 düğüm x 500 = 100.000
Yemek: 100 düğüm x 500 = 50.000
```

Bu sayılar balans preset'leridir; zorunlu küresel sabitler değildir. Üretici profil aralıkları seçebilir, ancak sonuçlanan toplamları açıkça ifade edip test etmelidir.

## 6. Rastgele Harita Seçimi

Ayrı bir seçim pipeline'ı oluşturulmalıdır:

```kotlin
sealed interface MapProfileType {
    data object Balanced
    data object GoldRich
    data object StoneRich
    data object WoodRich
    data object FoodRich
}

data class MapGenerationConfig(
    val width: Int,
    val height: Int,
    val seed: Long,
    val profile: MapProfileType,
    val playerCount: Int,
    val difficulty: MapDifficulty
)
```

Seçim kuralları:

1. Maç seed'inden bir seed seçilir.
2. Sabit ağırlık tablosundan profil seçilir.
3. Profil aralıkları kesin kaynak bütçelerine çevrilir.
4. Çözülmüş profil kullanılarak yeni tile listesi oluşturulur.
5. Invariant'lar doğrulanır; doğrulama başarısız olursa bir veya birkaç kez yeniden üretilir.
6. Replay ve debug için final seed ve profil metadata'sı döndürülür.

`kotlin.random.Random(seed)` uyumlu üretim veya başka bir seeded PRNG kullanılmalıdır. Açık seed olmadan `Random.nextInt()` kullanılmamalıdır.

## 7. Üretim Aşamaları

Üretim şu sırayla yapılmalıdır:

1. **Başlatma:** Tüm tile'ları çayır olarak doldur.
2. **Dünya şekli:** Kenar ormanlarını ve isteğe bağlı su/dağ bölgelerini ekle.
3. **Base clearing:** Her başlangıç üssünün genişleme alanını ayır.
4. **Oyuncu simetrisi:** 1v1 maçlarda üsleri kaynaklardan önce yerleştir.
5. **Altın:** Kompakt altın yatakları ve kümeleri yerleştir.
6. **Taş:** Kompakt taş yatakları ve kümeleri yerleştir.
7. **Odun:** Cluster-growth algoritmasıyla orman kümeleri oluştur.
8. **Yemek:** Yemek kaynaklarını yollar ve merkez chokepoint'lerden uzak yerleştir.
9. **Fog:** Oyuncu ve yapay zekâ binalarından başlangıç görünürlüğünü hesapla.
10. **Doğrulama:** Haritayı döndürmeden önce tüm invariant'ları doğrula.

## 8. Yerleşim ve Adalet Kuralları

- Base clearing alanı, Town Center ve başlangıç binaları için yeterli çayır tile içermelidir.
- Varsayılan oyuncu ve yapay zekâ Town Center'ları; en yakın eksiksiz kaynak setine yaklaşık olarak eşit mesafede olmalıdır.
- 1v1 maçında harita merkezi etrafında yansıtılmış veya eşdeğer kaynak yerleşimi oluşturulmalıdır.
- Altın ve taş yatakları orman kümeleri veya başlangıç clearing alanlarıyla çakışmamalıdır.
- Her kaynak kümesine en az bir geçilebilir yol bulunmalıdır.
- İki üssün ilk genişletilmiş sight radius alanı dışında kaynak kümesi bulunmamalıdır; kasıtlı bir durum varsa açıkça işaretlenmelidir.
- Her üs yakınında en az bir yerel odun alanı bulunmalıdır.
- Her üs yakınında en az bir yerel yemek alanı bulunmalıdır.
- 1v1 haritasının her stratejik tarafında en az bir altın ve bir taş yatağı bulunmalıdır.
- Sonsuz yerleşim döngülerini önlemek için deneme limitleri kullanılmalıdır.
- Yerleşim başarısız olursa bağımsız bir geçişte arama alanı genişletilebilir; kaynak bütçesi sessizce düşürülemez.
- Bir profil dengesiz olsa bile harita kullanılamaz olmamalıdır: Kullanıcı stratejik avantaj görmeli, ölümcül dezavantajla karşılaşmamalıdır.

## 9. Deterministik Replay

Bir harita sonucu şunlardan yeniden üretilebilir olmalıdır:

```text
seed
width
height
playerCount
profile
difficulty
```

Üretilen harita için `MapGrid` veya `GameState` içinde metadata bulunmalıdır:

```kotlin
data class MapMetadata(
    val seed: Long,
    val presetName: String,
    val profile: MapProfileType,
    val width: Int,
    val height: Int
)
```

Aynı seed ve config; aynı araziyi ve kaynak yerleşimini üretmelidir.

## 10. API Yönlendirmesi

Önerilen production sınıfları:

- `MapGenerator`
- `MapProfileCatalog`
- `MapResourceProfile`
- `MapResourceBudget`
- `MapPlacementRules`
- `MapValidator`
- `MapMetadata`

Mevcut `MapGrid` companion nesnesi migration uyumlu bir giriş noktası olarak korunabilir:

```kotlin
MapGrid.generateDefaultMap(width, height)
```

Ancak yeni kod şunu tercih etmelidir:

```kotlin
MapGenerator.generate(
    MapGenerationConfig(
        width = 30,
        height = 50,
        seed = matchSeed,
        profile = MapProfileType.Balanced,
        playerCount = 2,
        difficulty = MapDifficulty.NORMAL
    )
)
```

## 11. Kabul Kriterleri ve Testler

Uygulama şu odaklı testleri içermelidir:

- Dikey `30x50`, kare `30x30` ve eski `30x30` üretimi.
- Tile listesi boyutu `width * height` değerine eşittir.
- `getTile(x, y)` sınırlar dışında güvenli biçimde boş sonuç döndürür.
- Kaynak toplamları `nodeCount * amountPerNode` değerine eşittir.
- Aynı seed/config ile tekrar üretilen grid'ler aynıdır.
- Farklı seed'ler farklı düzen üretir.
- Altın zengin, odun zengin, taş zengin, yemek zengin ve dengeli profil bütçeleri vardır.
- Her base clearing çayırlık olup ulaşılabilirdir.
- Kaynak düğümleri üslerle veya birbirleriyle çakışmaz.
- Üsler ve kaynak kategorileri için erişilebilirlik kontrolleri geçer.
- Aynı dünya viewport yeniden boyutlandırma veya kamera ölçeği değişiminden sonra aynı kalır.
- Kare viewport'ta zoom-out ve varsayılan zoom yaklaşık olarak `10x10` ve `5x5` tile gösterir.
- Fog of war ile yapay zekâ/oyuncu birim koordinatları dünya sınırları içindedir.
- Bütün binalar, savunmalar ve birimler belge edilen footprint boyutlarını kullanır.
- Town Center `4x4` alanı tek bir geçerli occupancy nesnesi olarak doğrulanır.
- `2x2`, `3x3`, `3x4`, `4x4` ve `5x4` binalar grid sınırları içinde yerleşir.
- Odun çit ve odun kapı `1x1`; taş duvar ve taş kapı `2x2` olarak çakışma kontrolüne tabi olur.
- Köylü ve asker tile alanı kaplamaz; `1 nüfus` tüketir.
- Mancınık `2 nüfus`, top `3 nüfus`, topbaş `2 nüfus`, katapult `3 nüfus` tüketir.
- Bir tile'daki birim grubu `10 nüfusu` aşmamalıdır.
- Mancınık, top, katapult ve topbaş; asker ve köylüyle aynı tile üzerinde nüfus tabanlı gruplanabilir.

## 12. Birim Hareketi ve Hızları

Bir birim veya birlik grubu bir tile'dan başka bir tile'a doğrudan atlanmamalıdır. Hareket, bir rota üzerindeki tile geçişleriyle süreli olarak uygulanmalıdır.

- Köylü: yaklaşık `850 ms/tile`.
- Köylü: bir tile'ın uçtan uca geçiş süresi `3.000 ms`.
- Piyade asker: `2.500 ms/tile`.
- Süvari: `1.100 ms/tile`.
- Mancınık: `3.400 ms/tile`.
- Katapult: `3.500 ms/tile`.
- Top: `4.000 ms/tile`.
- Topbaş: kuşatma birimler gibi ağır hareket; varsayılan `4.000 ms/tile`.
- Birlik grubu birden fazla tür içeriyorsa grubun en yavaş birimi hızını belirlemelidir.
- Hareket, grid rotasında çalışmalı ve harita üzerinde görsel olarak ilerlemelidir.
- Bir hareket başladığında kaynak tile'daki birimler hareket state'ine alınmalı, hedefe varana kadar varış işlemi ertelemelidir.
- Hedef tile'a ulaşıldığında birimler hedef grup nüfusuna eklenmelidir.
- Hareket sırasında birim, kaynak ve hedef tile'lar arasında çizgi/rota üzerindeki aktif görünümle temsil edilmelidir.
- Pan ve zoom, birimin dünya koordinatını değiştirmemeli; yalnızca render ölçeğini ve ekran konumunu değiştirmelidir.
- Aynı tile'ın nüfus limiti `10` olduğu için hareket eden grubun hedefe vardığında nüfus doğrulaması yapılmalıdır.

Önerilen runtime modelleri:

```kotlin
enum class UnitMovementKind {
    VILLAGER,
    SOLDIER,
    CAVALRY,
    SIEGE
}

data class GridPoint(val x: Int, val y: Int)

data class UnitMovement(
    val id: Long,
    val kind: UnitMovementKind,
    val workersCount: Int,
    val soldiersCount: Int,
    val path: List<GridPoint>,
    val stepIndex: Int,
    val progress: Float,
    val millisecondsPerStep: Long
)
```

## 13. Bireysel Seçim ve Kaynak Görevleri

- Bir tile'da birden fazla köylü veya asker bulunabilir. Tıklama birimleri topluca değil, seçilen türden tek bir birim olarak hareket ettirmelidir.
- Köylü grubu bir tile'a taşındıktan sonra tile yeniden seçilebilir ve yeni hedefe tek köylü gönderilebilir.
- Asker grubu da bireysel olarak seçilip hareket ettirilmelidir. Aynı tile'da 5 asker varsa her emir tek bir askeri taşır.
- Karışık grup seçimlerinde seçilen birim türü açıkça belirtilmelidir.
- Oduncu görevi, kullanıcı açık bir başka hedef vermediği sürece en yakın forest tile'ına gitmelidir.
- Madenci görevinde en yakın `STONE_MINE` veya `GOLD_MINE` hedefi seçilmelidir.
- Avcı/food görevinde ilgili `FOOD_SOURCE` veya çiftlik varsa en yakın nokta seçilmelidir.
- Kaynak binaları bulunmuyorsa birimler taşınan kaynağı Town Center'a geri götürmelidir.
- Odun ev, maden veya çiftlik gibi ilgili teslim noktası varsa birim kaynak ile o binaya dönmelidir.
- Bir toplama döngüsü: kaynak noktasına git → kaynak tile'ında toplama bekle → teslim noktasına git → kaynağı ekle → tekrar kaynak noktasına git.
- Kaynak tile'ındaki kaynak bittiğinde birim otomatik olarak en yakın aynı türdeki tile'a geçmelidir.
- Toplamaya ayrılan süre ve teslim mesafesine göre gerçek süre hesaplanmalıdır. Örneğin ilgili binanın 2 tile uzağında olması, her teslim için yaklaşık `2 x 3 saniye` yol + işleme süresi anlamına gelebilir.
- Kaynak taşıma hızları birim hızından bağımsız değildir; köylüden askerlik yürüyüşüne göre taşıma döngüsü köylünün tür hızını kullanır.

## 14. Kaynak Toplama Döngüsü ve Taşıma Kapasitesi

- Standart köylü geliştirme yapılmamışsa her kaynak turunda en fazla `5 birim` taşır.
- Taşıma kapasitesi kategoriye göre değişmez: odun, taş, altın veya yemek için aynı `5 birim` limiti uygulanır.
- Çiftçi görevi özel bir kaynak görevidir; boşluğa manuel emir verildiğinde köylü orada bekler ve görev takip seçimi korunur.
- Köylü bir kaynak tile'ına ulaştığında o tile'da `10 saniye` toplama süresi tamamlar ve taşıma sınırına ulaşır.
- Taşıma sınırına ulaştığında köylü kaynak noktasından en yakın uygun teslim noktasına yürür.
- Odun için tercih sırası Odun Ev, bulunmazsa Town Center; taş ve altın için Maden, bulunmazsa Town Center; yemek için Çiftlik, bulunmazsa Town Center'dır.
- Teslim sonunda taşınan `5 birim` ilgili oyun kaynağına eklenir.
- Kaynak bittiğinde köylü aynı türdeki en yakın kaynak tile'ına geçer; teslim noktasından tekrar kaynak noktasına yolculuk döngüsü sürer.
- Bir köylüyü başka yere gönderildiğinde atanan kaynak görevi iptal edilmelidir; aksi halde çiftçi otomatik olarak eski kaynağa dönmeye devam eder.
- Her köylünün manuel hedefi, görev hedefinden bağımsız olarak yeniden seçilip değiştirilebilmelidir.
- Köylü, asker, süvari veya kuşatma birimi hareket ettiğinde geldiği tile'ın savaş sisi radius'ı açılır.
- Rastgele haritada `FOOD_SOURCE` türünde yemek noktaları dağıtılmalıdır.
