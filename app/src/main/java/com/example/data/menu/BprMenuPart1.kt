package com.example.data.menu

import com.example.data.model.DetailPoint
import com.example.data.model.DishVisualType
import com.example.data.model.LocalizedText
import com.example.data.model.MenuAddon
import com.example.data.model.MenuCategory
import com.example.data.model.MenuItem
import com.example.data.model.RecipeHistory

object BprRestaurantInfo {
    const val PHONE_DISPLAY = "03-111-678-333"
    const val PHONE_RAW = "03111678333"
    const val WHATSAPP_NUMBER = "923111678333"
    const val SOCIAL_HANDLE = "@bprpakistan"
    const val MAPS_QUERY = "Building 1, Areez Road Farooq Avenue, Block G, Near Dr. Hospital, Johar Town Lahore"

    val brandName = LocalizedText("BPR", "بی پی آر (BPR)")
    val subtitle = LocalizedText("BURGER | PASTA | RICE", "برگر | پاستا | رائس")
    val tagline = LocalizedText("Next-Gen Flavor", "نیکسٹ جنریشن فلیور")
    val address = LocalizedText(
        "Building 1, Areez Road Farooq Avenue, Block G, Near Dr. Hospital, Johar Town Lahore",
        "بلڈنگ 1، عریض روڈ فاروق ایونیو، بلاک جی، نزدیک ڈاکٹر ہسپتال، جوہر ٹاؤن لاہور"
    )
    val weekdayHours = LocalizedText(
        "Monday – Thursday: 12:00 PM till 3:00 AM",
        "پیر تا جمعرات: دوپہر 12:00 تا رات 3:00 بجے"
    )
    val weekendHours = LocalizedText(
        "Friday – Sunday: 12:00 PM till 4:00 AM",
        "جمعہ تا اتوار: دوپہر 12:00 تا صبح 4:00 بجے"
    )
    val services = LocalizedText(
        "TAKEAWAY | DELIVERY | CARHOP",
        "ٹیک اوے | ڈیلیوری | کار ہاپ"
    )
    val tenderNotice = LocalizedText(
        "Serving Update: All tender platters (Chicken, Nashville & Asian) are served with 3 crispy pieces per order, regular fries & dip sauce.",
        "اہم اطلاع: تمام ٹینڈر پلیٹرز (چکن، نیش وِل اور ایشین) میں فی آرڈر 3 کرسپی پیس، ریگولر فرائز اور ڈپ ساس شامل ہیں۔"
    )
}

val bprOfficialAddons = listOf(
    MenuAddon(
        id = "addon_beef_patty_cheese",
        name = LocalizedText("Beef Patty & Cheese", "بیف پیٹی اور چیز"),
        description = LocalizedText(
            "Extra juicy beef patty topped with melted cheddar cheese.",
            "پگھلے ہوئے چیڈر چیز کے ساتھ اضافی جوسی بیف پیٹی۔"
        ),
        price = 300
    ),
    MenuAddon(
        id = "addon_chicken_patty_cheese",
        name = LocalizedText("Chicken Patty & Cheese", "چکن پیٹی اور چیز"),
        description = LocalizedText(
            "Extra crispy fried chicken patty with melted cheese.",
            "پگھلے ہوئے چیز کے ساتھ اضافی کرسپی فرائیڈ چکن پیٹی۔"
        ),
        price = 300
    ),
    MenuAddon(
        id = "addon_cheese_slice",
        name = LocalizedText("Cheese Slice", "چیز سلائس"),
        description = LocalizedText(
            "Extra melted cheddar cheese slice.",
            "اضافی پگھلا ہوا چیڈر چیز سلائس۔"
        ),
        price = 100
    ),
    MenuAddon(
        id = "addon_sauce_dip",
        name = LocalizedText("Sauce in Dip", "ایکسٹرا ڈپ ساس"),
        description = LocalizedText(
            "Your choice of extra signature dipping sauce cup.",
            "آپ کی پسند کی اضافی اسپیشل ڈپنگ ساس۔"
        ),
        price = 150
    )
)

val bprMenuPart1: List<MenuItem> = listOf(
    // ───────── TENDERS & WINGS ─────────
    MenuItem(
        id = "chicken_tender",
        category = MenuCategory.TENDERS_WINGS,
        visualType = DishVisualType.CHICKEN_TENDER,
        name = LocalizedText("Chicken Tender", "چکن ٹینڈر"),
        shortDescription = LocalizedText(
            "3 Pcs Chicken Tenders served with Regular Fries & Dip Sauce.",
            "3 عدد کرسپی چکن ٹینڈرز، ریگولر فرائز اور اسپیشل ڈپ ساس کے ساتھ۔"
        ),
        priceSingle = 520,
        servingBadge = LocalizedText("3 PCS + FRIES", "3 پیس + فرائز"),
        spiceLevel = 1,
        prepTimeMin = 14,
        isPopular = true,
        isTenderUpdatedTo3Pcs = true,
        supportsAddons = true,
        whatsInside = listOf(
            DetailPoint(
                LocalizedText("3 Boneless Chicken Tender Strips", "3 بون لیس چکن ٹینڈر اسٹرپس"),
                LocalizedText(
                    "Each serving contains exactly 3 thick, hand-breaded golden boneless chicken tenders — tender and juicy inside, extra crunchy outside.",
                    "اس پلیٹر میں پورے 3 موٹے، گولڈن کرسپی بون لیس چکن ٹینڈرز ہوتے ہیں جو اندر سے نرم اور جوسی جبکہ باہر سے کرکرے ہیں۔"
                )
            ),
            DetailPoint(
                LocalizedText("Regular Salted Fries Included", "ریگولر نمکین فرائز شامل ہیں"),
                LocalizedText(
                    "Comes complete with a side of crisp golden plain salted fries.",
                    "ساتھ میں گولڈن کرسپی سادہ نمکین فرائز پیش کیے جاتے ہیں۔"
                )
            ),
            DetailPoint(
                LocalizedText("1 Signature Dip Sauce Cup", "1 اسپیشل ڈپ ساس"),
                LocalizedText(
                    "Served with a creamy savory dipping sauce to complement the crispy coating.",
                    "کرسپی کوٹنگ کے ساتھ مزیدار کریمی ڈپ ساس شامل ہے۔"
                )
            )
        ),
        whatsNotInside = listOf(
            DetailPoint(
                LocalizedText("3 Pieces — NOT 4 Pieces", "4 پیس نہیں بلکہ 3 پیس"),
                LocalizedText(
                    "Please note: although old printed menus showed 4 pcs, the current standard BPR serving is 3 larger, hearty pieces per order.",
                    "واضح رہے کہ یہ 4 پیس نہیں ہیں؛ موجودہ معیار کے مطابق فی آرڈر پورے 3 بڑے اور بھاری ٹینڈر پیس ملتے ہیں۔"
                )
            ),
            DetailPoint(
                LocalizedText("No Bones & Not Glazed", "ہڈی نہیں اور گلیزڈ نہیں"),
                LocalizedText(
                    "100% boneless white meat. These are dry-crisp tenders, NOT coated in heavy red glaze or sweet Asian sauce.",
                    "یہ مکمل بون لیس ہیں اور ان پر کوئی تیز لال یا میٹھی ایشین ساس نہیں چڑھی ہوتی — یہ سادہ کرسپی ہوتے ہیں۔"
                )
            ),
            DetailPoint(
                LocalizedText("Not Very Spicy", "زیادہ مرچ والے نہیں"),
                LocalizedText(
                    "Mild classic seasoning — safe for kids and anyone who prefers non-spicy crispy chicken.",
                    "ہلکے کلاسک مصالحے — بچوں اور کم مرچ پسند کرنے والوں کے لیے بہترین ہیں۔"
                )
            ),
            DetailPoint(
                LocalizedText("Drink Not Included", "کولڈ ڈرنک شامل نہیں"),
                LocalizedText(
                    "Soft drinks must be ordered separately from the Drinks section.",
                    "ڈرنک اس قیمت میں شامل نہیں، اسے علیحدہ آرڈر کرنا ہوگا۔"
                )
            )
        ),
        tasteAndPrep = LocalizedText(
            "Seasoned chicken breast strips are dredged in BPR's spiced flour crust and deep-fried fresh to order until golden crisp. Best enjoyed immediately while hot with dip sauce.",
            "مصالحہ لگے چکن اسٹرپس کو خاص کوٹنگ میں لپیٹ کر تازہ فرائی کیا جاتا ہے جب تک سنہرے اور کرکرے نہ ہو جائیں۔"
        ),
        history = RecipeHistory(
            originRegion = LocalizedText("Manchester, New Hampshire (USA)", "مانچسٹر، نیو ہیمپشائر (امریکہ)"),
            era = LocalizedText("1974", "1974ء"),
            story = LocalizedText(
                "Chicken tenders were popularized in 1974 at a restaurant called The Puritan Backroom in New Hampshire, USA. Chefs began cutting the naturally soft tenderloin strip beneath the chicken breast into individual crispy portions. Because they were boneless, juicy, and easy to dip, they rapidly became one of the most loved street-food staples across the globe.",
                "چکن ٹینڈرز کی ابتدا 1974ء میں امریکہ کی ریاست نیو ہیمپشائر کے مشہور ریسٹورنٹ سے ہوئی۔ شیفز نے چکن بریسٹ کے نیچے موجود سب سے نرم حصے کو علیحدہ کر کے کرسپی فرائی کرنا شروع کیا۔ بون لیس اور نرم ہونے کی وجہ سے یہ جلد ہی دنیا بھر میں فاسٹ فوڈ کا محبوب حصہ بن گئے۔"
            ),
            bprTwist = LocalizedText(
                "BPR pairs 3 extra-crispy golden tenders with seasoned fries and house dip sauce tailored for Lahore's late-night cravings.",
                "بی پی آر میں 3 کرسپی گولڈن ٹینڈرز کو فرائز اور ہاؤس اسپیشل ڈپ ساس کے ساتھ لاہور کے ذائقے کے مطابق پیش کیا جاتا ہے۔"
            )
        )
    ),
    MenuItem(
        id = "nashville_tender",
        category = MenuCategory.TENDERS_WINGS,
        visualType = DishVisualType.NASHVILLE_TENDER,
        name = LocalizedText("Nashville Tender", "نیش وِل ٹینڈر"),
        shortDescription = LocalizedText(
            "3 Pcs Nashville Tenders served with Regular Fries & Dip Sauce.",
            "3 عدد نیش وِل ہاٹ ٹینڈرز، ریگولر فرائز اور ڈپ ساس کے ساتھ۔"
        ),
        priceSingle = 690,
        servingBadge = LocalizedText("3 PCS • HOT", "3 پیس • تیز مصالحہ"),
        spiceLevel = 4,
        prepTimeMin = 15,
        isPopular = true,
        isTenderUpdatedTo3Pcs = true,
        supportsAddons = true,
        whatsInside = listOf(
            DetailPoint(
                LocalizedText("3 Pcs Spiced Nashville Tenders", "3 عدد نیش وِل مسالہ دار ٹینڈرز"),
                LocalizedText(
                    "Boneless crispy chicken tenders coated in fiery cayenne, paprika, and savory hot oil spice blend.",
                    "بون لیس کرسپی چکن ٹینڈرز جن پر سرخ مرچ، پیپریکا اور گرم آئل مصالحے کی خاص تہہ چڑھی ہوتی ہے۔"
                )
            ),
            DetailPoint(
                LocalizedText("Regular Fries & Cooling Dip", "ریگولر فرائز اور کولنگ ڈپ"),
                LocalizedText(
                    "Includes crisp regular fries plus a cool, creamy dip sauce to balance the intense Nashville heat.",
                    "ساتھ میں ریگولر فرائز اور ایک ٹھنڈی کریمی ڈپ ساس ملتی ہے جو مرچ کے تیکھے پن کو متوازن رکھتی ہے۔"
                )
            )
        ),
        whatsNotInside = listOf(
            DetailPoint(
                LocalizedText("3 Pieces — NOT 4 Pieces", "4 پیس نہیں بلکہ 3 پیس"),
                LocalizedText(
                    "Each Nashville Tender order contains exactly 3 thick boneless pieces.",
                    "اس پلیٹر میں 4 نہیں بلکہ پورے 3 موٹے بون لیس پیس شامل ہیں۔"
                )
            ),
            DetailPoint(
                LocalizedText("NOT Mild — Very Spicy", "ہلکا ذائقہ نہیں — کافی تیز مرچ"),
                LocalizedText(
                    "Not recommended if you avoid spicy food. The cayenne hot-oil dusting gives genuine fiery heat.",
                    "اگر آپ کو کم مرچ پسند ہے تو یہ آپ کے لیے نہیں ہے؛ اس میں واضح اور تیز مصالحہ ہوتا ہے۔"
                )
            ),
            DetailPoint(
                LocalizedText("NOT Sweet & NOT Bone-In", "میٹھا نہیں اور ہڈی والا نہیں"),
                LocalizedText(
                    "Unlike Asian tenders, there is no sweet sticky glaze. 100% boneless tender meat.",
                    "ایشین ٹینڈرز کی طرح یہ میٹھا یا چپچپا نہیں ہوتا، اور اس میں ہڈی بالکل نہیں ہوتی۔"
                )
            )
        ),
        tasteAndPrep = LocalizedText(
            "Double-crunch tenders are brushed and dusted with spicy Nashville hot oil seasoning right after leaving the fryer, locking in smoky heat and crispness.",
            "فرائی ہوتے ہی کرسپی ٹینڈرز پر فوراً نیش وِل ہاٹ آئل اور سرخ مصالحے کی تہہ لگائی جاتی ہے جس سے دھواں دار اور کرارا ذائقہ آتا ہے۔"
        ),
        history = RecipeHistory(
            originRegion = LocalizedText("Nashville, Tennessee (USA)", "نیش وِل، ٹینیسی (امریکہ)"),
            era = LocalizedText("1930s", "1930ء کی دہائی"),
            story = LocalizedText(
                "Nashville Hot Chicken was born in the 1930s through a culinary legend involving Thornton Prince. Hoping to teach him a lesson, his partner cooked fried chicken coated in an intense cayenne pepper paste — but Thornton loved it so much he perfected the recipe and opened Prince's Hot Chicken Shack, turning it into a worldwide spice phenomenon.",
                "نیش وِل ہاٹ چکن کی کہانی 1930ء کی دہائی میں تھارنٹن پرنس سے شروع ہوئی۔ ان کے لیے غصے میں انتہائی تیز لال مرچ والا چکن بنایا گیا، مگر وہ ذائقہ انہیں اتنا پسند آیا کہ انہوں نے اسے مزید بہتر بنا کر مشہور ریسٹورنٹ کھولا اور آج پوری دنیا میں نیش وِل اسپائس کے دیوانے ہیں۔"
            ),
            bprTwist = LocalizedText(
                "BPR blends authentic cayenne heat with smoky paprika over 3 crisp boneless strips, served with cooling house dip.",
                "بی پی آر نے اس تاریخی مصالحے کو 3 بون لیس کرسپی ٹینڈرز اور ٹھنڈی کریمی ڈپ کے ساتھ پیش کیا ہے۔"
            )
        )
    ),
    MenuItem(
        id = "asian_tender",
        category = MenuCategory.TENDERS_WINGS,
        visualType = DishVisualType.ASIAN_TENDER,
        name = LocalizedText("Asian Tender", "ایشین ٹینڈر"),
        shortDescription = LocalizedText(
            "3 Pcs Glazed Asian Tenders served with Regular Fries & Dip Sauce.",
            "3 عدد گلیزڈ ایشین ٹینڈرز، ریگولر فرائز اور ڈپ ساس کے ساتھ۔"
        ),
        priceSingle = 850,
        servingBadge = LocalizedText("3 PCS • GLAZED", "3 پیس • گلیزڈ"),
        spiceLevel = 2,
        prepTimeMin = 16,
        isTenderUpdatedTo3Pcs = true,
        supportsAddons = true,
        whatsInside = listOf(
            DetailPoint(
                LocalizedText("3 Pcs Glossy Asian-Glazed Tenders", "3 عدد گلیزڈ ایشین ٹینڈرز"),
                LocalizedText(
                    "Boneless crispy tenders tossed in BPR's glossy sweet-savory-spicy Asian glaze with garlic, soy notes, and sesame aroma.",
                    "بون لیس کرسپی ٹینڈرز جنہیں لہسن، سویا اور تل کی خوشبو والی خاص میٹھی و چٹپٹی ایشین گلیز میں لپیٹا جاتا ہے۔"
                )
            ),
            DetailPoint(
                LocalizedText("Regular Fries & Dip Sauce", "ریگولر فرائز اور ڈپ ساس"),
                LocalizedText(
                    "Served beside plain salted fries and a dipping sauce cup.",
                    "ساتھ میں ریگولر فرائز اور اسپیشل ڈپ ساس دی جاتی ہے۔"
                )
            )
        ),
        whatsNotInside = listOf(
            DetailPoint(
                LocalizedText("3 Pieces — NOT 4 Pieces", "4 پیس نہیں بلکہ 3 پیس"),
                LocalizedText(
                    "Updated serving size: 3 generous glazed boneless tender pieces per order.",
                    "اپ ڈیٹ شدہ سرونگ: اس آرڈر میں 4 کے بجائے پورے 3 بڑے گلیزڈ ٹینڈر پیس ملتے ہیں۔"
                )
            ),
            DetailPoint(
                LocalizedText("NOT Dry / Plain Fried", "خشک یا سادہ نہیں"),
                LocalizedText(
                    "Unlike classic Chicken Tenders, these are saucy and glossy outside — expect bold sticky Asian flavor.",
                    "یہ سادہ خشک فرائیڈ نہیں ہوتے بلکہ ان کے باہر چپچپی اور ذائقہ دار ایشین ساس کی تہہ ہوتی ہے۔"
                )
            ),
            DetailPoint(
                LocalizedText("NOT Extreme Nashville Heat", "نیش وِل جتنا تیز مرچ نہیں"),
                LocalizedText(
                    "Balanced sweet, tangy, and medium warm chili kick — milder than Nashville Tenders.",
                    "اس کا ذائقہ میٹھا، کھٹا اور درمیانی تیکھا ہے — نیش وِل ٹینڈر جتنا تیز مرچ نہیں۔"
                )
            )
        ),
        tasteAndPrep = LocalizedText(
            "Freshly fried chicken tenders are tossed directly in a heated wok glaze so the outer crunch absorbs glossy umami flavor while remaining juicy inside.",
            "تازہ فرائی ٹینڈرز کو گرم کڑاہی کی چمکدار ایشین ساس میں ٹاس کیا جاتا ہے تاکہ ہر بائٹ میں کرنچ اور ساس دونوں کا مزہ آئے۔"
        ),
        history = RecipeHistory(
            originRegion = LocalizedText("East Asia & Global Fusion", "مشرقی ایشیا اور جدید فیوژن"),
            era = LocalizedText("1990s", "1990ء کی دہائی"),
            story = LocalizedText(
                "Inspired by Korean Yangnyeom and Chinese sweet-chili wok glazing techniques, glazed boneless chicken surged across modern urban diners in the 1990s. Combining Western crispy chicken strips with Asian garlic-soy-chili lacquer created the iconic glossy sweet-heat balance loved today.",
                "کوریا کے مشہور یانگ نیوم اور چائنیز سویٹ چلی گلیزنگ طریقوں سے متاثر ہو کر 1990ء کی دہائی میں گلیزڈ بون لیس چکن پوری دنیا میں مشہور ہوا۔ مغربی کرسپی چکن اور مشرقی لہسن-سویا ساس کے ملاپ نے یہ منفرد ذائقہ پیدا کیا۔"
            ),
            bprTwist = LocalizedText(
                "Signature dark-red glossy glaze coats 3 hearty tenders for bold sweet, tangy, and peppery bite.",
                "بی پی آر نے 3 بڑے ٹینڈرز پر گہرے سرخ رنگ کی خاص چمکدار گلیز لگا کر منفرد ذائقہ دیا ہے۔"
            )
        )
    ),
    MenuItem(
        id = "asian_wings",
        category = MenuCategory.TENDERS_WINGS,
        visualType = DishVisualType.ASIAN_WINGS,
        name = LocalizedText("Asian Wings", "ایشین ونگز"),
        shortDescription = LocalizedText(
            "6 Pcs Crispy Wings glazed with Signature Asian Sauce.",
            "6 عدد کرسپی ونگز، سگنیچر ایشین ساس کے ساتھ گلیزڈ۔"
        ),
        priceSingle = 690,
        servingBadge = LocalizedText("6 PCS", "6 پیس"),
        spiceLevel = 2,
        prepTimeMin = 15,
        isPopular = true,
        whatsInside = listOf(
            DetailPoint(
                LocalizedText("6 Pcs Bone-In Crispy Wings", "6 عدد ہڈی والے کرسپی ونگز"),
                LocalizedText(
                    "Six crispy-fried chicken wings glazed generously in BPR's signature Asian sweet-savory-spicy sauce.",
                    "چھ کرسپی فرائیڈ چکن ونگز جو بی پی آر کی خاص ایشین ساس میں لپٹے ہوتے ہیں۔"
                )
            ),
            DetailPoint(
                LocalizedText("Sesame & Green Garnish", "تل اور ہری سجاوٹ"),
                LocalizedText(
                    "Finished with aromatic Asian seasoning notes for glossy rich texture.",
                    "خوشبودار ایشین مصالحوں اور چمکدار ساس سے تیار۔"
                )
            )
        ),
        whatsNotInside = listOf(
            DetailPoint(
                LocalizedText("NOT Boneless", "بون لیس نہیں ہیں"),
                LocalizedText(
                    "These are classic bone-in wings (NOT tenders). If you prefer boneless strips, pick Asian Tender.",
                    "یہ اصلی ہڈی والے ونگز ہیں؛ اگر آپ کو بون لیس چکن چاہیے تو ایشین ٹینڈر منتخب کریں۔"
                )
            ),
            DetailPoint(
                LocalizedText("Fries & Dip NOT Included", "فرائز اور ڈپ شامل نہیں"),
                LocalizedText(
                    "Unlike Tender platters, Asian Wings come as 6 glazed pieces on their own. Add fries separately if desired.",
                    "ٹینڈر پلیٹرز کے برعکس ان کے ساتھ فرائز شامل نہیں، فرائز علیحدہ آرڈر کریں۔"
                )
            )
        ),
        tasteAndPrep = LocalizedText(
            "Wings are fried crisp for golden skin, then rapidly glazed so the sauce clings evenly without making them soggy.",
            "ونگز کو کرسپی فرائی کر کے فوراً ساس میں گلیز کیا جاتا ہے تاکہ کھال کراری اور ذائقہ دار رہے۔"
        ),
        history = RecipeHistory(
            originRegion = LocalizedText("East Asia & Buffalo, NY", "مشرقی ایشیا اور بفیلو، نیویارک"),
            era = LocalizedText("1964 – 1990s", "1964ء تا 1990ء"),
            story = LocalizedText(
                "Crispy chicken wings transformed from humble bar snacks into a global obsession after Buffalo, New York popularized tossing fried wings in bold sauce in 1964. Asian street-food chefs later elevated them with rich soy, garlic, ginger, and sweet chili glazes — forming the modern Asian Wing favorite.",
                "1964ء میں بفیلو نیویارک میں تلی ہوئی ونگز کو ساس میں لپیٹنے کے بعد یہ پوری دنیا کی پسندیدہ ڈش بن گئیں۔ بعد میں ایشیائی شیفز نے انہیں سویا، لہسن، ادرک اور میٹھی مرچ کی ساس کے ساتھ نئی زندگی دی۔"
            ),
            bprTwist = LocalizedText(
                "Served in a sharing pack of 6 pieces with glossy house Asian sauce that hits sweet, umami, and mild heat.",
                "6 پیس کے شیئرنگ پیک میں بی پی آر کی خاص میٹھی، کھٹی اور ہلکی تیکھی ساس کے ساتھ پیش۔"
            )
        )
    ),

    // ───────── FRIES ─────────
    MenuItem(
        id = "plain_fries",
        category = MenuCategory.FRIES,
        visualType = DishVisualType.PLAIN_FRIES,
        name = LocalizedText("Plain Fries", "پلین فرائز"),
        shortDescription = LocalizedText(
            "Classic Crispy Salted Fries.",
            "کلاسک کرسپی اور نمکین گولڈن فرائز۔"
        ),
        priceSingle = 300,
        servingBadge = LocalizedText("CLASSIC", "کلاسک"),
        spiceLevel = 0,
        prepTimeMin = 8,
        whatsInside = listOf(
            DetailPoint(
                LocalizedText("Golden Straight-Cut Potatoes", "سنہرے اسٹریٹ کٹ آلو"),
                LocalizedText(
                    "Straight-cut golden fries lightly dusted with fine salt only.",
                    "صرف باریک نمک لگے ہوئے خستہ اور سنہرے سیدھے کٹ فرائز۔"
                )
            )
        ),
        whatsNotInside = listOf(
            DetailPoint(
                LocalizedText("NO Masala, NO Cheese, NO Sauce", "مصالحہ، چیز یا ساس نہیں"),
                LocalizedText(
                    "Completely plain and non-spicy. For spicy seasoning pick Masala Fries; for chicken & sauces pick Loaded Fries.",
                    "یہ بالکل سادہ اور بغیر مرچ کے ہیں۔ اگر مصالحہ پسند ہو تو مسالہ فرائز یا چکن کے لیے لوڈڈ فرائز لیں۔"
                )
            )
        ),
        tasteAndPrep = LocalizedText(
            "Crisp outside, fluffy potato inside, tossed lightly in salt right out of the fryer.",
            "باہر سے خستہ اور اندر سے نرم، فرائی ہوتے ہی ہلکا نمک چھڑک کر گرم گرم پیش۔"
        ),
        history = RecipeHistory(
            originRegion = LocalizedText("Belgium & France", "بیلجیئم اور فرانس"),
            era = LocalizedText("Late 1600s – 1700s", "سولہویں تا اٹھارویں صدی"),
            story = LocalizedText(
                "Historians trace fried potato sticks to late 17th-century Belgium along the Meuse River, where villagers fried sliced potatoes during icy winters when fish couldn't be caught. French street vendors popularized them as 'pommes frites', and American soldiers nicknamed them French Fries in WWI.",
                "تاریخ دانوں کے مطابق تلے ہوئے آلو کی ابتدا بیلجیئم سے ہوئی جب سردیوں میں دریا جمنے پر لوگ مچھلی کے بجائے آلو کے ٹکڑے تلنے لگے۔ پیرس میں یہ بے حد مقبول ہوئے اور پہلی جنگ عظیم میں فرنچ فرائز کے نام سے دنیا میں پھیل گئے۔"
            ),
            bprTwist = LocalizedText(
                "Freshly fried to a reliable crisp snap with balanced salt — the timeless companion to every BPR burger.",
                "ہر بی پی آر برگر کے ساتھ بہترین جوڑی کے لیے تازہ کرسپی اور متوازن نمک کے ساتھ تیار۔"
            )
        )
    ),
    MenuItem(
        id = "make_meal_plain",
        category = MenuCategory.FRIES,
        visualType = DishVisualType.MEAL_COMBO,
        name = LocalizedText("Make Your Meal (Plain Fries)", "میک یور میل (پلین فرائز)"),
        shortDescription = LocalizedText(
            "Make your meal complete! Add your favorite plain fries and drink to make it a perfect combo.",
            "اپنے کھانے کو مکمل کومبو بنائیں! پلین فرائز اور کولڈ ڈرنک شامل کریں۔"
        ),
        priceSingle = 300,
        servingBadge = LocalizedText("COMBO ADD-ON", "کومبو ایڈ آن"),
        spiceLevel = 0,
        prepTimeMin = 8,
        whatsInside = listOf(
            DetailPoint(
                LocalizedText("Plain Salted Fries + Chilled Drink Upgrade", "پلین فرائز + ٹھنڈی ڈرنک"),
                LocalizedText(
                    "Turns any single burger, wrap, or main item into a complete fries-and-drink combo meal.",
                    "کسی بھی برگر یا ریپ کو فرائز اور ٹھنڈی ڈرنک کے ساتھ مکمل میل کومبو میں تبدیل کرتا ہے۔"
                )
            )
        ),
        whatsNotInside = listOf(
            DetailPoint(
                LocalizedText("Main Burger NOT Included Here", "برگر اس قیمت میں شامل نہیں"),
                LocalizedText(
                    "This is a combo side upgrade — pair it with a Burger or Wrap order.",
                    "یہ صرف کومبو اپ گریڈ ہے۔ اسے اپنے برگر یا ریپ کے ساتھ آرڈر کریں۔"
                )
            ),
            DetailPoint(
                LocalizedText("NOT Curly or Waffle Fries", "کرلی یا وافل فرائز نہیں"),
                LocalizedText(
                    "Includes classic Plain Fries only. For Curly/Waffle select the Rs. 350 meal option.",
                    "اس میں صرف سادہ پلین فرائز شامل ہیں۔ کرلی یا وافل فرائز کے لیے 350 روپے والا میل آپشن لیں۔"
                )
            )
        ),
        tasteAndPrep = LocalizedText(
            "Hot crispy plain fries paired with a chilled soft drink for instant meal satisfaction.",
            "گرم کرسپی فرائز اور ٹھنڈی سافٹ ڈرنک کے ساتھ مکمل لنچ یا ڈنر تجربہ۔"
        ),
        history = RecipeHistory(
            originRegion = LocalizedText("United States", "امریکہ"),
            era = LocalizedText("1970s – 1980s", "1970ء تا 1980ء"),
            story = LocalizedText(
                "The fast-food 'combo meal' was pioneered in the late 1970s to simplify ordering: pairing a signature sandwich with fries and a cold beverage in one easy upgrade.",
                "فاسٹ فوڈ کومبو میل کا تصور 1970ء کی دہائی کے آخر میں شروع ہوا تاکہ گاہک آسانی سے اپنے برگر کے ساتھ فرائز اور ڈرنک ایک ہی آرڈر میں لے سکیں۔"
            ),
            bprTwist = LocalizedText(
                "Flexible meal builder letting you turn any BPR item into a full late-night feast.",
                "بی پی آر کے کسی بھی آئٹم کو مکمل رات کے کھانے میں بدلنے کا آسان آپشن۔"
            )
        )
    ),
    MenuItem(
        id = "curly_fries",
        category = MenuCategory.FRIES,
        visualType = DishVisualType.CURLY_FRIES,
        name = LocalizedText("Curly Fries", "کرلی فرائز"),
        shortDescription = LocalizedText(
            "Crispy, golden and irresistibly delicious. Crunchy on the outside, soft and fluffy inside.",
            "گولڈن، خستہ اور بے حد مزیدار کرلی فرائز — باہر سے کرکرے، اندر سے نرم۔"
        ),
        priceSingle = 350,
        servingBadge = LocalizedText("SPIRAL CUT", "اسپائرل کٹ"),
        spiceLevel = 1,
        prepTimeMin = 9,
        isPopular = true,
        whatsInside = listOf(
            DetailPoint(
                LocalizedText("Spiral-Cut Seasoned Fries", "اسپائرل کٹ مصالحہ دار فرائز"),
                LocalizedText(
                    "Fun corkscrew spirals coated with light savory seasoning for extra crunch on every curl.",
                    "اسپرنگ نما کٹے ہوئے آلو جن پر ہلکا ذائقہ دار مصالحہ اور اضافی کرنچ ہوتا ہے۔"
                )
            )
        ),
        whatsNotInside = listOf(
            DetailPoint(
                LocalizedText("NO Chicken or Melted Cheese", "چکن یا چیز شامل نہیں"),
                LocalizedText(
                    "Pure spiral fries — does not include chicken chunks, jalapeños, or heavy sauces.",
                    "یہ خالص کرلی فرائز ہیں، ان پر چکن، ہالی پینو یا ساس شامل نہیں۔"
                )
            ),
            DetailPoint(
                LocalizedText("NOT Extremely Spicy", "بہت زیادہ مرچ نہیں"),
                LocalizedText(
                    "Light aromatic zest — flavorful yet gentle enough for everyone.",
                    "ہلکی خوشبودار سیزننگ ہے، زیادہ تیز مرچ نہیں۔"
                )
            )
        ),
        tasteAndPrep = LocalizedText(
            "Because of their spiral surface area, curly fries fry crispier than straight cuts while keeping a soft, fluffy interior.",
            "گول اسپرنگ کٹنگ کی وجہ سے یہ عام فرائز سے زیادہ کرکرے تلے جاتے ہیں اور اندر سے ملائم رہتے ہیں۔"
        ),
        history = RecipeHistory(
            originRegion = LocalizedText("United States", "امریکہ"),
            era = LocalizedText("1970s – 1988", "1970ء تا 1988ء"),
            story = LocalizedText(
                "Spiral-cut potatoes were originally invented in the late 1800s, but seasoned curly fries exploded into pop culture in the 1980s when major US diners introduced them as a crunchier, zestier alternative to plain fries.",
                "آلو کو اسپرنگ کی شکل میں کاٹنے کی مشین انیسویں صدی میں ایجاد ہوئی، مگر مسالہ دار کرلی فرائز 1980ء کی دہائی میں عام فرائز کے کرارے متبادل کے طور پر بے حد مقبول ہوئے۔"
            ),
            bprTwist = LocalizedText(
                "Cooked to a crisp golden bounce with subtle savory seasoning — a fan favorite side at BPR.",
                "گولڈن کرنچ اور ہلکے مزیدار مصالحے کے ساتھ بی پی آر کا مقبول ترین سائیڈ آرڈر۔"
            )
        )
    ),
    MenuItem(
        id = "waffle_fries",
        category = MenuCategory.FRIES,
        visualType = DishVisualType.WAFFLE_FRIES,
        name = LocalizedText("Waffle Fries", "وافل فرائز"),
        shortDescription = LocalizedText(
            "Beautifully golden and crispy waffle-cut fries, fluffy and soft inside with a rich unique flavor.",
            "خوبصورت سنہرے وافل کٹ فرائز، باہر سے خستہ اور اندر سے نرم اور منفرد ذائقہ۔"
        ),
        priceSingle = 350,
        servingBadge = LocalizedText("WAFFLE CUT", "وافل کٹ"),
        spiceLevel = 0,
        prepTimeMin = 9,
        whatsInside = listOf(
            DetailPoint(
                LocalizedText("Criss-Cross Waffle-Cut Potatoes", "جالی دار وافل کٹ آلو"),
                LocalizedText(
                    "Thick lattice-cut potato slices designed to scoop up maximum dipping sauce in every bite.",
                    "موٹے جالی دار وافل کٹ آلو جو ڈپ ساس کو بہترین انداز میں اٹھاتے ہیں۔"
                )
            )
        ),
        whatsNotInside = listOf(
            DetailPoint(
                LocalizedText("NOT Sweet Dessert Waffles", "میٹھے وافل نہیں ہیں"),
                LocalizedText(
                    "These are savory crispy potatoes cut in a waffle grid — zero sugar or chocolate.",
                    "یہ میٹھے ڈیزرٹ وافلز نہیں بلکہ نمکین اور کرسپی آلو کے فرائز ہیں۔"
                )
            ),
            DetailPoint(
                LocalizedText("NO Heavy Spice or Chicken", "تیز مرچ یا چکن نہیں"),
                LocalizedText(
                    "Served pure and golden without spicy masala or chicken toppings.",
                    "یہ سادہ اور سنہرے پیش کیے جاتے ہیں، ان پر تیز مصالحہ یا چکن نہیں ہوتا۔"
                )
            )
        ),
        tasteAndPrep = LocalizedText(
            "Cut with a crisscross mandoline blade for alternating crunchy edges and soft potato pockets.",
            "جالی دار خاص کٹنگ کی وجہ سے ہر پیس کے کنارے کرکرے اور درمیانی حصہ نرم ہوتا ہے۔"
        ),
        history = RecipeHistory(
            originRegion = LocalizedText("France & Idaho (USA)", "فرانس اور ایڈاہو (امریکہ)"),
            era = LocalizedText("1970s – 1985", "1970ء تا 1985ء"),
            story = LocalizedText(
                "Known classically as 'pommes gaufrettes' in France, waffle fries entered modern fast food when Idaho potato producers developed durable lattice cutters in the early 1980s. Their honeycomb pockets quickly became prized for superior dip-holding crunch.",
                "فرانس میں انہیں پوم گوفریٹ کہا جاتا تھا۔ 1980ء کی دہائی میں امریکہ کی ریاست ایڈاہو میں جدید جالی دار کٹر بننے کے بعد وافل فرائز پوری دنیا کے فاسٹ فوڈ شائقین کی پہلی پسند بن گئے۔"
            ),
            bprTwist = LocalizedText(
                "Crisp lattice texture made specifically to scoop BPR's Signature Dip Sauce.",
                "خصوصی طور پر بی پی آر کی اسپیشل ڈپ ساس کے ساتھ کھانے کے لیے خستہ اور بہترین۔"
            )
        )
    ),
    MenuItem(
        id = "make_meal_curly_waffle",
        category = MenuCategory.FRIES,
        visualType = DishVisualType.MEAL_COMBO,
        name = LocalizedText("Make Your Meal (Curly / Waffle Fries)", "میک یور میل (کرلی / وافل فرائز)"),
        shortDescription = LocalizedText(
            "Make your meal complete! Add curly or waffle fries and a drink for the perfect combo.",
            "اپنے کھانے کو مکمل کومبو بنائیں! کرلی یا وافل فرائز اور ڈرنک شامل کریں۔"
        ),
        priceSingle = 350,
        servingBadge = LocalizedText("PREMIUM COMBO", "پریمیم کومبو"),
        spiceLevel = 1,
        prepTimeMin = 9,
        whatsInside = listOf(
            DetailPoint(
                LocalizedText("Choice of Curly or Waffle Fries + Drink", "کرلی یا وافل فرائز + کولڈ ڈرنک"),
                LocalizedText(
                    "Upgrades your main burger/wrap/order with gourmet-cut fries and a cold drink. Mention Curly or Waffle in order notes!",
                    "آپ کے برگر یا ریپ کو کرلی یا وافل فرائز اور ٹھنڈی ڈرنک کے ساتھ مکمل کومبو بناتا ہے۔ آرڈر نوٹ میں کرلی یا وافل لکھ دیں!"
                )
            )
        ),
        whatsNotInside = listOf(
            DetailPoint(
                LocalizedText("Main Item NOT Included", "اصل برگر یا ریپ شامل نہیں"),
                LocalizedText(
                    "Add this alongside any burger, tender, wrap, or pasta.",
                    "اسے کسی بھی برگر، ٹینڈر یا ریپ کے ساتھ اضافی طور پر شامل کریں۔"
                )
            )
        ),
        tasteAndPrep = LocalizedText(
            "Golden gourmet fries served hot alongside your chilled beverage.",
            "گرم گولڈن کرسپی فرائز اور ٹھنڈی ڈرنک کا بہترین امتزاج۔"
        ),
        history = RecipeHistory(
            originRegion = LocalizedText("United States", "امریکہ"),
            era = LocalizedText("1990s", "1990ء کی دہائی"),
            story = LocalizedText(
                "As diners realized guests craved more than straight-cut fries, premium combo upgrades with curly and lattice-cut potatoes became a modern fast-casual standard.",
                "جب گاہکوں نے عام فرائز کے علاوہ نئی شکلوں کے کرسپی فرائز پسند کرنا شروع کیے تو کرلی اور وافل کومبو اپ گریڈ جدید ریسٹورنٹس کا معیار بن گیا۔"
            ),
            bprTwist = LocalizedText(
                "Only Rs. 50 more than Plain Fries combo to elevate your whole meal experience.",
                "صرف 50 روپے اضافی میں اپنے کھانے کو کرلی یا وافل فرائز کے ساتھ خاص بنائیں۔"
            )
        )
    ),
    MenuItem(
        id = "masala_fries",
        category = MenuCategory.FRIES,
        visualType = DishVisualType.MASALA_FRIES,
        name = LocalizedText("Masala Fries", "مسالہ فرائز"),
        shortDescription = LocalizedText(
            "Crispy Fries seasoned with our House Special Masala.",
            "کرسپی فرائز جو ہمارے ہاؤس اسپیشل مسالہ سے تیار کیے گئے ہیں۔"
        ),
        priceSingle = 400,
        servingBadge = LocalizedText("HOUSE MASALA", "ہاؤس اسپیشل مسالہ"),
        spiceLevel = 2,
        prepTimeMin = 8,
        whatsInside = listOf(
            DetailPoint(
                LocalizedText("Crispy Fries + BPR Special Masala", "کرسپی فرائز + بی پی آر اسپیشل مسالہ"),
                LocalizedText(
                    "Tangy, savory, lightly spicy South Asian masala spice blend dusted generously over hot golden fries.",
                    "گرم گولڈن فرائز پر چٹپٹا اور خوشبودار دیسی ہاؤس اسپیشل مسالہ چھڑکا جاتا ہے۔"
                )
            )
        ),
        whatsNotInside = listOf(
            DetailPoint(
                LocalizedText("NO Chicken or Cheese Sauces", "چکن یا چیز ساس نہیں"),
                LocalizedText(
                    "Dry-seasoned tangy fries — if you want wet sauces and crispy chicken, choose Loaded Fries.",
                    "یہ خشک مصالحہ دار فرائز ہیں۔ اگر ساسز اور چکن چاہیے تو لوڈڈ فرائز آرڈر کریں۔"
                )
            )
        ),
        tasteAndPrep = LocalizedText(
            "Tossed immediately after draining so the tangy house masala sticks evenly to every crisp fry.",
            "فرائی ہونے کے فوراً بعد ٹاس کیا جاتا ہے تاکہ چٹپٹا مصالحہ ہر آلو پر برابر لگ جائے۔"
        ),
        history = RecipeHistory(
            originRegion = LocalizedText("Lahore & Karachi (Pakistan)", "لاہور اور کراچی (پاکستان)"),
            era = LocalizedText("1990s – Present", "1990ء تا حال"),
            story = LocalizedText(
                "Masala fries represent South Asia's iconic street-food adaptation of Belgian fries. Vendors across Lahore and Karachi blended chaat-style tang, roasted cumin, chili, and black salt over crisp fries — turning a Western side into a beloved Pakistani late-night snack.",
                "مسالہ فرائز مغربی فرائز کو پاکستانی اسٹریٹ فوڈ کے رنگ میں ڈھالنے کی بہترین مثال ہیں۔ لاہور اور کراچی کے ذائقوں میں چاٹ مصالحہ، زیرہ اور چٹپٹی مرچ شامل کر کے اسے ہر عمر کے لوگوں کی پسندیدہ ڈش بنایا گیا۔"
            ),
            bprTwist = LocalizedText(
                "BPR's proprietary tangy masala keeps the crunch crisp while delivering bold Lahori zing.",
                "بی پی آر کا خاص چٹپٹا مصالحہ فرائز کا کرنچ برقرار رکھتے ہوئے اصل لاہوری مزہ دیتا ہے۔"
            )
        )
    ),
    MenuItem(
        id = "loaded_fries",
        category = MenuCategory.FRIES,
        visualType = DishVisualType.LOADED_FRIES,
        name = LocalizedText("Loaded Fries", "لوڈڈ فرائز"),
        shortDescription = LocalizedText(
            "Crispy Fries loaded with Crispy Fried Chicken, Iceberg Lettuce, Jalapeños, Green Onions & Signature Sauces.",
            "کرسپی چکن، آئس برگ لیٹش، ہالی پینو، ہری پیاز اور اسپیشل ساسز سے بھرپور لوڈڈ فرائز۔"
        ),
        priceSingle = 750,
        servingBadge = LocalizedText("SHARING BOWL", "فل لوڈڈ باؤل"),
        spiceLevel = 2,
        prepTimeMin = 14,
        isPopular = true,
        supportsAddons = true,
        whatsInside = listOf(
            DetailPoint(
                LocalizedText("Crispy Golden Fries Base", "کرسپی گولڈن فرائز کی تہہ"),
                LocalizedText("Generous bed of crisp salted fries forming the hearty base.", "نیچے کرسپی گولڈن فرائز کی بھرپور تہہ ہوتی ہے۔")
            ),
            DetailPoint(
                LocalizedText("Crispy Fried Chicken Chunks", "کرسپی فرائیڈ چکن کے ٹکڑے"),
                LocalizedText("Topped with freshly fried bite-sized crispy chicken.", "اوپر تازہ تلے ہوئے کرسپی چکن کے ٹکڑے شامل کیے جاتے ہیں۔")
            ),
            DetailPoint(
                LocalizedText("Fresh Crunch & Heat Toppings", "تازہ سبزیاں اور ہالی پینو"),
                LocalizedText("Iceberg lettuce, tangy sliced jalapeños, and fresh green onions.", "آئس برگ لیٹش، چٹپٹے ہالی پینو اور تازہ ہری پیاز۔")
            ),
            DetailPoint(
                LocalizedText("BPR Signature Sauce Drizzle", "بی پی آر کی خاص ساسز"),
                LocalizedText("Generously drizzled with creamy, smoky signature sauces.", "کریمی اور دھواں دار اسپیشل ساسز کی بھرپور تہہ۔")
            )
        ),
        whatsNotInside = listOf(
            DetailPoint(
                LocalizedText("NO Beef Included", "بیف شامل نہیں ہے"),
                LocalizedText("Made strictly with crispy chicken — zero beef or red meat.", "یہ صرف کرسپی چکن سے بنائے جاتے ہیں، اس میں بیف بالکل نہیں ہے۔")
            ),
            DetailPoint(
                LocalizedText("NOT Dry Finger-Food", "خشک نہیں — کانٹے سے کھائیں"),
                LocalizedText("Richly sauced and topped — best eaten with a fork rather than by hand.", "یہ ساسز سے بھرپور ہوتے ہیں، انہیں کانٹے (فورک) سے کھانا بہتر رہتا ہے۔")
            )
        ),
        tasteAndPrep = LocalizedText(
            "Layered hot in a bowl right before dispatch so the lettuce stays crisp, jalapeños add sharp heat, and chicken stays crunchy under the sauces.",
            "تیاری کے آخر میں پرت در پرت گرم فرائز، چکن اور ٹھنڈی سبزیاں ڈال کر ساسز ڈالی جاتی ہیں تاکہ ہر لقمہ لذیذ رہے۔"
        ),
        history = RecipeHistory(
            originRegion = LocalizedText("California & Texas (USA)", "کیلیفورنیا اور ٹیکساس (امریکہ)"),
            era = LocalizedText("1990s", "1990ء کی دہائی"),
            story = LocalizedText(
                "Inspired by loaded nachos and Carne Asada Fries born in San Diego, loaded fries broke the rule that fries are just a side dish — transforming them into a complete meal bowl piled high with meat, crisp veggies, and bold sauces.",
                "لوڈڈ ناچوز اور سان ڈیاگو کے مشہور کارنے اساڈا فرائز سے متاثر ہو کر لوڈڈ فرائز نے ثابت کر دیا کہ فرائز صرف سائیڈ نہیں بلکہ چکن، سبزیوں اور ساسز کے ساتھ ایک مکمل کھانا ہیں۔"
            ),
            bprTwist = LocalizedText(
                "BPR swaps nacho chips for crispy chicken, crisp iceberg, bright green onions, jalapeños, and creamy house sauces.",
                "بی پی آر نے اس میں کرسپی چکن، تازہ آئس برگ، ہری پیاز، ہالی پینو اور سگنیچر ساسز کا لاجواب امتزاج بنایا ہے۔"
            )
        )
    ),

    // ───────── BEEF BURGERS ─────────
    MenuItem(
        id = "bpr_signature_beef",
        category = MenuCategory.BEEF_BURGERS,
        visualType = DishVisualType.BEEF_BURGER,
        name = LocalizedText("BPR Signature", "بی پی آر سگنیچر"),
        shortDescription = LocalizedText(
            "Juicy Beef Patty, Cheese Slice, Lettuce, Onions & Pickles topped with Signature Sauce in a toasted Brioche Bun.",
            "جوسی بیف پیٹی، چیز سلائس، لیٹش، پیاز، پکلز اور اسپیشل ساس، ٹوسٹڈ بریوش بن میں۔"
        ),
        priceSingle = 690,
        priceDouble = 990,
        servingBadge = LocalizedText("SINGLE / DOUBLE", "سنگل / ڈبل"),
        spiceLevel = 1,
        prepTimeMin = 15,
        isPopular = true,
        supportsAddons = true,
        whatsInside = listOf(
            DetailPoint(
                LocalizedText("Juicy Grilled Beef Patty (1 or 2)", "جوسی گرلڈ بیف پیٹی (1 یا 2)"),
                LocalizedText("Single comes with 1 thick juicy beef patty; Double packs 2 smashed beef patties with melted cheese.", "سنگل میں 1 جوسی بیف پیٹی جبکہ ڈبل میں 2 بیف پیٹیز اور چیز ہوتی ہیں۔")
            ),
            DetailPoint(
                LocalizedText("Melted Cheddar Cheese Slice", "پگھلا ہوا چیڈر چیز سلائس"),
                LocalizedText("Creamy melted cheddar draped directly over the hot beef.", "گرم بیف پر پگھلا ہوا چیڈر چیز سلائس۔")
            ),
            DetailPoint(
                LocalizedText("Lettuce, Onions & Tangy Pickles", "لیٹش، پیاز اور کھٹے پکلز"),
                LocalizedText("Fresh crunch from iceberg lettuce, onions, and bright acidic pickles.", "تازہ آئس برگ لیٹش، کچی پیاز اور کرنچ والے کھٹے پکلز۔")
            ),
            DetailPoint(
                LocalizedText("Toasted Brioche Bun & Signature Sauce", "ٹوسٹڈ بریوش بن اور سگنیچر ساس"),
                LocalizedText("Soft, buttery toasted brioche bun glazed inside with BPR's signature burger sauce.", "نرم مکھن والا ٹوسٹڈ بریوش بن اور بی پی آر کی خاص سگنیچر ساس۔")
            )
        ),
        whatsNotInside = listOf(
            DetailPoint(
                LocalizedText("NO Mushrooms & NO Jalapeños", "مشروم اور ہالی پینو نہیں"),
                LocalizedText("Classic clean profile — for sautéed mushrooms and jalapeños choose Butter Mushroom instead.", "اس میں مشروم اور ہالی پینو نہیں ہوتے؛ اگر وہ پسند ہوں تو بٹر مشروم برگر لیں۔")
            ),
            DetailPoint(
                LocalizedText("NO Chicken & NOT Spicy", "چکن نہیں اور زیادہ مرچ نہیں"),
                LocalizedText("100% pure beef burger with rich savory sauce, not spicy Nashville heat.", "یہ خالص بیف برگر ہے، چکن نہیں۔ اس کا ذائقہ بھرپور اور متوازن ہے، زیادہ تیز مرچ نہیں۔")
            ),
            DetailPoint(
                LocalizedText("Fries & Drink NOT Included", "فرائز اور ڈرنک شامل نہیں"),
                LocalizedText("Add a 'Make Your Meal' combo option if you want fries and a cold drink.", "فرائز اور ڈرنک کے لیے 'میک یور میل' کومبو علیحدہ شامل کریں۔")
            )
        ),
        tasteAndPrep = LocalizedText(
            "Beef patty is seared on a hot flat-top for caramelized edges and juicy center, melted with cheddar, and stacked in a butter-toasted brioche bun.",
            "بیف پیٹی کو تپتی گرل پر سیک کر جوس لاک کیا جاتا ہے، چیز پگھلا کر مکھن والے ٹوسٹڈ بریوش بن میں تیار۔"
        ),
        history = RecipeHistory(
            originRegion = LocalizedText("Hamburg, Germany & New Haven (USA)", "ہیمبرگ (جرمنی) اور نیو ہیون (امریکہ)"),
            era = LocalizedText("Late 1800s – 1900", "انیسویں صدی کا آخر"),
            story = LocalizedText(
                "Named after Hamburg's famous minced beef steak, the modern handheld burger took shape around 1900 in America when cooks placed seasoned seared beef patties between two slices of soft toasted bread. Pairing rich brioche with tangy pickles and house sauce later defined the gourmet smash-burger revival.",
                "ہیمبرگ جرمنی کے مشہور بیف اسٹیک سے متاثر ہو کر 1900ء کے قریب امریکہ میں اسے دو نرم ٹوسٹڈ بن کے درمیان رکھ کر برگر کی شکل دی گئی۔ بعد ازاں بریوش بن، پکلز اور اسپیشل ساس نے اسے گورمے برگر کی بلندی پر پہنچا دیا۔"
            ),
            bprTwist = LocalizedText(
                "BPR's flagship burger balances savory seared beef, bright pickle acidity, and buttery brioche softness.",
                "بی پی آر کی پہچان یہ برگر جوسی بیف، کھٹے پکلز اور نرم بریوش بن کا شاندار توازن پیش کرتا ہے۔"
            )
        )
    ),
    MenuItem(
        id = "butter_mushroom_beef",
        category = MenuCategory.BEEF_BURGERS,
        visualType = DishVisualType.MUSHROOM_BURGER,
        name = LocalizedText("Butter Mushroom", "بٹر مشروم برگر"),
        shortDescription = LocalizedText(
            "Juicy Beef Patty, Cheese, Lettuce, Onions, Jalapeños & Sautéed Mushrooms with Butter Mushroom Sauce in Brioche Bun.",
            "جوسی بیف پیٹی، چیز، لیٹش، پیاز، ہالی پینو اور سوتے مشروم، بٹر مشروم ساس اور بریوش بن میں۔"
        ),
        priceSingle = 750,
        priceDouble = 1050,
        servingBadge = LocalizedText("SINGLE / DOUBLE", "سنگل / ڈبل"),
        spiceLevel = 2,
        prepTimeMin = 16,
        isPopular = true,
        supportsAddons = true,
        whatsInside = listOf(
            DetailPoint(
                LocalizedText("Juicy Beef Patty (Single or Double)", "جوسی بیف پیٹی (سنگل یا ڈبل)"),
                LocalizedText("Rich seared beef patty (choose Single or Double) topped with melted cheddar.", "گرل کی ہوئی جوسی بیف پیٹی اور پگھلا ہوا چیڈر چیز۔")
            ),
            DetailPoint(
                LocalizedText("Sautéed Mushrooms & Butter Sauce", "سوتے مشروم اور بٹر مشروم ساس"),
                LocalizedText("Earthy pan-sautéed mushrooms drowned in rich, velvety butter mushroom sauce.", "مکھن میں بھنے ہوئے نرم مشروم اور گاڑھی کریمی بٹر مشروم ساس۔")
            ),
            DetailPoint(
                LocalizedText("Jalapeños, Lettuce & Onions", "ہالی پینو، لیٹش اور پیاز"),
                LocalizedText("Sliced jalapeños cut through the creamy richness alongside crisp lettuce and onions.", "کریمی مکھن کے ذائقے کو متوازن کرنے کے لیے ہالی پینو، لیٹش اور پیاز۔")
            ),
            DetailPoint(
                LocalizedText("Toasted Brioche Bun", "ٹوسٹڈ بریوش بن"),
                LocalizedText("Warm pillowy brioche bun that holds the rich butter sauce cleanly.", "نرم اور گرم بریوش بن جو ساس کے ذائقے کو سموئے رکھتا ہے۔")
            )
        ),
        whatsNotInside = listOf(
            DetailPoint(
                LocalizedText("NO Sweet Pickles", "میٹھے پکلز نہیں"),
                LocalizedText("Uses jalapeños and earthy mushrooms instead of standard dill pickles.", "اس میں عام پکلز کی جگہ ہالی پینو اور سوتے مشروم استعمال ہوتے ہیں۔")
            ),
            DetailPoint(
                LocalizedText("NO Chicken — 100% Beef", "چکن نہیں — خالص بیف"),
                LocalizedText("Prepared strictly with juicy beef patty and mushroom cream sauce.", "یہ مکمل بیف برگر ہے، اس میں چکن شامل نہیں ہے۔")
            )
        ),
        tasteAndPrep = LocalizedText(
            "Fresh button mushrooms are sautéed in butter with aromatics until tender, blended into creamy mushroom sauce, and poured generously over sizzling beef.",
            "تازہ مشروم کو مکھن اور مصالحوں میں بھون کر گاڑھی کریمی ساس بنائی جاتی ہے اور گرم بیف پیٹی پر انڈیلا جاتا ہے۔"
        ),
        history = RecipeHistory(
            originRegion = LocalizedText("European Bistro & US Steakhouses", "یورپی بسٹرو اور امریکی اسٹیک ہاؤس"),
            era = LocalizedText("1950s", "1950ء کی دہائی"),
            story = LocalizedText(
                "Born from the classic French pairing of pan-roasted beef steak with butter-sautéed mushrooms (like Steak au Poivre and Swiss-Mushroom melts), American steakhouses brought that velvety luxury directly into gourmet burgers during the mid-20th century.",
                "فرانسیسی کھانوں میں بیف اسٹیک اور مکھن میں بھنے ہوئے مشروم کے تاریخی جوڑ سے متاثر ہو کر 1950ء کی دہائی میں اسٹیک ہاؤسز نے یہ شاہانہ ذائقہ برگرز میں متعارف کروایا۔"
            ),
            bprTwist = LocalizedText(
                "Adding sliced jalapeños turns rich butter mushroom creaminess into an unforgettable sweet-savory-spicy Lahori bite.",
                "بی پی آر نے کریمی بٹر مشروم ساس کے ساتھ ہالی پینو شامل کر کے ایک بے مثال توازن تخلیق کیا ہے۔"
            )
        )
    ),

    // ───────── CHICKEN BURGERS ─────────
    MenuItem(
        id = "zinga_burger",
        category = MenuCategory.CHICKEN_BURGERS,
        visualType = DishVisualType.ZINGA_BURGER,
        name = LocalizedText("Zinga", "زنگا برگر"),
        shortDescription = LocalizedText(
            "Crispy Fried Chicken Thigh, Iceberg Lettuce, Garlic Sauce & Chipotle Sauce in a toasted Bun.",
            "کرسپی فرائیڈ چکن تھائی، آئس برگ لیٹش، گارلک ساس اور چپوٹلے ساس، ٹوسٹڈ بن میں۔"
        ),
        priceSingle = 490,
        servingBadge = LocalizedText("BEST VALUE", "بہترین قیمت"),
        spiceLevel = 2,
        prepTimeMin = 13,
        isPopular = true,
        supportsAddons = true,
        whatsInside = listOf(
            DetailPoint(
                LocalizedText("Crispy Fried Chicken Thigh", "کرسپی فرائیڈ چکن تھائی"),
                LocalizedText("Juicier and more flavorful than breast meat — golden crunchy outside, tender inside.", "بریسٹ سے زیادہ جوسی اور مزیدار فرائیڈ چکن تھائی، باہر سے کرکری اور اندر سے نرم۔")
            ),
            DetailPoint(
                LocalizedText("Dual Sauce: Garlic + Chipotle", "دو ساسز: گارلک اور چپوٹلے"),
                LocalizedText("Creamy garlic mayo paired with smoky, mildly tangy chipotle sauce.", "کریمی لہسن ساس کے ساتھ ہلکی اسموکی اور چٹپٹی چپوٹلے ساس۔")
            ),
            DetailPoint(
                LocalizedText("Fresh Iceberg & Toasted Bun", "تازہ آئس برگ اور ٹوسٹڈ بن"),
                LocalizedText("Crunchy shredded iceberg lettuce inside a softly toasted burger bun.", "کرسپی آئس برگ لیٹش اور نرم ٹوسٹڈ برگر بن۔")
            )
        ),
        whatsNotInside = listOf(
            DetailPoint(
                LocalizedText("Cheese Slice NOT Included by Default", "چیز سلائس پہلے سے شامل نہیں"),
                LocalizedText("Add a Cheese Slice (Rs. 100) or Extra Chicken Patty & Cheese (Rs. 300) below if you want cheese.", "اس قیمت میں چیز شامل نہیں — اگر آپ چاہیں تو نیچے سے چیز سلائس (100 روپے) یا ڈبل پیٹی شامل کر سکتے ہیں۔")
            ),
            DetailPoint(
                LocalizedText("NOT Dry Breast Meat & NO Beef", "خشک بریسٹ نہیں اور بیف نہیں"),
                LocalizedText("Always uses juicy dark-meat thigh fillet, never dry pressed nuggets or beef.", "ہمیشہ جوسی چکن تھائی استعمال ہوتی ہے، خشک بریسٹ یا بیف نہیں۔")
            )
        ),
        tasteAndPrep = LocalizedText(
            "Marinated boneless chicken thigh is hand-breaded in seasoned crunch flakes, fried fresh, and topped with crisp iceberg and dual creamy-smoky sauces.",
            "میرینیٹ شدہ بون لیس چکن تھائی کو کرنچی کوٹنگ میں لپیٹ کر فرائی کیا جاتا ہے اور ڈبل ساس کے ساتھ پیش کیا جاتا ہے۔"
        ),
        history = RecipeHistory(
            originRegion = LocalizedText("Global Fast-Food Classic (Popularized in South Asia)", "عالمی فاسٹ فوڈ (جنوبی ایشیا میں مقبول)"),
            era = LocalizedText("1997", "1997ء"),
            story = LocalizedText(
                "Inspired by the late-1990s craze for spicy, crispy boneless chicken thigh fillets (the Zinger style), Pakistan adopted and perfected the crunchy thigh burger with garlic mayo and smoky sauces — making it the #1 late-night burger across Lahore.",
                "1990ء کی دہائی کے آخر میں کرسپی چکن تھائی برگر پوری دنیا میں متعارف ہوا، مگر پاکستان بالخصوص لاہور نے گارلک میو اور اسموکی ساسز کے ساتھ اسے اپنا سب سے مقبول برگر بنا لیا۔"
            ),
            bprTwist = LocalizedText(
                "Dual garlic-plus-chipotle layering gives BPR's Zinga extra smokiness at an unbeatable Rs. 490 price.",
                "صرف 490 روپے میں گارلک اور اسموکی چپوٹلے ساس کے ساتھ بے مثال کرنچ اور ذائقہ۔"
            )
        )
    ),
    MenuItem(
        id = "nashville_zinga",
        category = MenuCategory.CHICKEN_BURGERS,
        visualType = DishVisualType.NASHVILLE_ZINGA,
        name = LocalizedText("Nashville Zinga", "نیش وِل زنگا"),
        shortDescription = LocalizedText(
            "Crispy Fried Chicken Thigh dipped in Nashville heat, Iceberg Lettuce, Garlic Sauce & Chipotle Sauce in toasted Bun.",
            "کرسپی چکن تھائی نیش وِل اسپائس کے ساتھ، آئس برگ لیٹش، گارلک اور چپوٹلے ساس، ٹوسٹڈ بن میں۔"
        ),
        priceSingle = 690,
        servingBadge = LocalizedText("SPICY HIT", "اسپائسی ہٹ"),
        spiceLevel = 4,
        prepTimeMin = 15,
        isPopular = true,
        supportsAddons = true,
        whatsInside = listOf(
            DetailPoint(
                LocalizedText("Nashville-Spiced Crispy Chicken Thigh", "نیش وِل مصالحہ دار کرسپی چکن تھائی"),
                LocalizedText("Juicy boneless fried chicken thigh tossed in bold cayenne Nashville hot spice oil.", "جوسی بون لیس چکن تھائی جسے تیز سرخ مرچ والے نیش وِل آئل میں تیار کیا جاتا ہے۔")
            ),
            DetailPoint(
                LocalizedText("Cooling Garlic & Chipotle Sauces", "گارلک اور چپوٹلے ساسز"),
                LocalizedText("Creamy garlic sauce cools the fiery heat while chipotle deepens the smoky kick.", "کریمی گارلک ساس مرچ کو متوازن رکھتی ہے اور چپوٹلے اسموکی ذائقہ بڑھاتی ہے۔")
            ),
            DetailPoint(
                LocalizedText("Iceberg Lettuce & Toasted Bun", "آئس برگ لیٹش اور ٹوسٹڈ بن"),
                LocalizedText("Crisp lettuce inside a softly toasted bun that cradles the hot fillet.", "تازہ کرسپی آئس برگ اور نرم ٹوسٹڈ برگر بن۔")
            )
        ),
        whatsNotInside = listOf(
            DetailPoint(
                LocalizedText("NOT Mild Like Regular Zinga", "سادہ زنگا کی طرح ہلکا نہیں"),
                LocalizedText("Significantly spicier than regular Zinga — made for real chili lovers.", "یہ عام زنگا برگر کے مقابلے میں کافی زیادہ تیز مصالحے دار ہے۔")
            ),
            DetailPoint(
                LocalizedText("Cheese NOT Included by Default", "چیز پہلے سے شامل نہیں"),
                LocalizedText("You can easily add a Cheese Slice (+Rs. 100) or Extra Chicken Patty & Cheese (+Rs. 300).", "چیز شامل کرنے کے لیے نیچے ایڈ آن سے چیز سلائس (100 روپے) منتخب کریں۔")
            ),
            DetailPoint(
                LocalizedText("NO Beef & NO Bones", "بیف نہیں اور ہڈی نہیں"),
                LocalizedText("100% boneless crispy chicken thigh fillet.", "مکمل بون لیس کرسپی چکن تھائی سے تیار۔")
            )
        ),
        tasteAndPrep = LocalizedText(
            "Fried chicken thigh comes straight from the oil into BPR's spicy Nashville chili infusion before layering with cool garlic sauce and crisp lettuce.",
            "فرائیڈ چکن تھائی کو گرم تیل سے نکالتے ہی نیش وِل اسپائس آئل میں ڈبو کر ٹھنڈی گارلک ساس اور کرسپی لیٹش کے ساتھ لگایا جاتا ہے۔"
        ),
        history = RecipeHistory(
            originRegion = LocalizedText("Nashville, Tennessee × Lahore Fusion", "نیش وِل (امریکہ) × لاہوری فیوژن"),
            era = LocalizedText("2010s", "2010ء کی دہائی"),
            story = LocalizedText(
                "As Nashville Hot Chicken swept across the globe in the 2010s, gourmet burger shops began tucking cayenne-soaked boneless thighs into soft toasted buns with cooling creamy sauces — creating the viral Nashville Hot Sandwich craze.",
                "2010ء کی دہائی میں جب نیش وِل ہاٹ چکن دنیا بھر میں مشہور ہوا تو جدید برگر ریسٹورنٹس نے اس تیز مصالحہ دار کرسپی تھائی کو نرم بن اور ٹھنڈی کریمی ساس کے ساتھ پیش کر کے وائرل کر دیا۔"
            ),
            bprTwist = LocalizedText(
                "Pairs smoky chipotle and Lahori-loved garlic sauce against fiery Nashville crust — maximum crunch, zero dryness.",
                "اسموکی چپوٹلے اور گارلک ساس کا ٹھنڈا لمس تیز نیش وِل کرنچ کو لاجواب بنا دیتا ہے۔"
            )
        )
    )
)
