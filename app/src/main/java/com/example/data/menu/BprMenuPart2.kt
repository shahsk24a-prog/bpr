package com.example.data.menu

import com.example.data.model.DetailPoint
import com.example.data.model.DishVisualType
import com.example.data.model.LocalizedText
import com.example.data.model.MenuCategory
import com.example.data.model.MenuItem
import com.example.data.model.RecipeHistory

val bprMenuPart2: List<MenuItem> = listOf(
    // ───────── WRAPS ─────────
    MenuItem(
        id = "chipotle_wrap",
        category = MenuCategory.WRAPS,
        visualType = DishVisualType.WRAP,
        name = LocalizedText("Chipotle Wrap", "چپوٹلے ریپ"),
        shortDescription = LocalizedText(
            "Toasted Tortilla Bread packed with Crispy Chicken Tenders, Fries, Iceberg, Jalapeños, Onions & Chipotle Sauce.",
            "ٹوسٹڈ ٹارٹلا بریڈ میں کرسپی چکن ٹینڈرز، فرائز، آئس برگ، ہالی پینو، پیاز اور سگنیچر چپوٹلے ساس۔"
        ),
        priceSingle = 790,
        servingBadge = LocalizedText("FULL MEAL WRAP", "مکمل میل ریپ"),
        spiceLevel = 2,
        prepTimeMin = 13,
        isPopular = true,
        supportsAddons = true,
        whatsInside = listOf(
            DetailPoint(
                LocalizedText("Crispy Chicken Tenders & Fries Inside", "اندر کرسپی ٹینڈرز اور فرائز"),
                LocalizedText("No separate side needed — crunchy chicken tenders and fries are wrapped right inside!", "کرسپی چکن ٹینڈرز اور فرائز دونوں ریپ کے اندر ہی بھرے ہوئے ہیں!")
            ),
            DetailPoint(
                LocalizedText("Toasted Tortilla Wrap", "ٹوسٹڈ ٹارٹلا بریڈ"),
                LocalizedText("Soft flour tortilla grilled lightly on the outside for warm sealed edges.", "نرم ٹارٹلا روٹی جسے باہر سے ہلکا ٹوسٹ کر کے کرکرا کیا جاتا ہے۔")
            ),
            DetailPoint(
                LocalizedText("Jalapeños, Lettuce, Onions & Chipotle", "ہالی پینو، لیٹش، پیاز اور چپوٹلے ساس"),
                LocalizedText("Crunchy iceberg, fresh onions, tangy jalapeños, and generous smoky chipotle sauce.", "تازہ آئس برگ، پیاز، ہالی پینو اور اسموکی چپوٹلے ساس۔")
            )
        ),
        whatsNotInside = listOf(
            DetailPoint(
                LocalizedText("NO Burger Bun & NO Beef", "برگر بن اور بیف نہیں"),
                LocalizedText("Wrapped in flat toasted tortilla bread with 100% boneless chicken tenders.", "یہ موٹے برگر بن میں نہیں بلکہ پتلی ٹوسٹڈ ٹارٹلا میں ہے اور صرف بون لیس چکن سے بنتا ہے۔")
            ),
            DetailPoint(
                LocalizedText("NOT Extremely Spicy", "بہت زیادہ تیز مرچ نہیں"),
                LocalizedText("Smoky medium warmth from chipotle and jalapeños — rich and tangy, not burning hot.", "چپوٹلے اور ہالی پینو سے درمیانی اسموکی مرچ آتی ہے، ناقابل برداشت تیز نہیں۔")
            )
        ),
        tasteAndPrep = LocalizedText(
            "Tightly rolled so every bite delivers crispy chicken, warm fries, crunchy lettuce, tangy jalapeño, and smoky chipotle evenly.",
            "مضبوطی سے رول کر کے ہلکا گرل کیا جاتا ہے تاکہ ہر بائٹ میں کرسپی چکن، فرائز، سبزی اور اسموکی ساس یکساں ملے۔"
        ),
        history = RecipeHistory(
            originRegion = LocalizedText("California (USA) & Mexico", "کیلیفورنیا (امریکہ) اور میکسیکو"),
            era = LocalizedText("1990s", "1990ء کی دہائی"),
            story = LocalizedText(
                "Inspired by traditional Mexican burritos and smoky dried-jalapeño 'chipotle' chilies used since Aztec times, California sandwich shops popularized toasted flour tortilla wraps in the 1990s as a cleaner, portable meal-in-one.",
                "میکسیکو کے روایتی بریٹو اور دھوئیں میں خشک کی گئی مرچ 'چپوٹلے' سے متاثر ہو کر 1990ء کی دہائی میں کیلیفورنیا میں ٹوسٹڈ ٹارٹلا ریپس ایک مکمل اور آسان کھانے کے طور پر مشہور ہوئے۔"
            ),
            bprTwist = LocalizedText(
                "Adding crispy fries right inside with boneless tenders makes BPR's Chipotle Wrap a true Carhop favorite.",
                "اندر ہی فرائز اور کرسپی ٹینڈرز بھر کر اسے کار ہاپ اور سفر کے لیے بہترین مکمل کھانا بنایا گیا ہے۔"
            )
        )
    ),

    // ───────── RICE BOWLS ─────────
    MenuItem(
        id = "red_dragon_rice",
        category = MenuCategory.RICE_BOWLS,
        visualType = DishVisualType.RED_DRAGON_RICE,
        name = LocalizedText("Red Dragon", "ریڈ ڈریگن رائس باؤل"),
        shortDescription = LocalizedText(
            "Steamed Rice & Crispy Fried Chicken in Zesty Red Dragon Sauce with Green Beans, Sweet Corn, Basil & Sesame.",
            "ابلے چاول اور کرسپی چکن، زبردست ریڈ ڈریگن ساس، ہری پھلی، سویٹ کارن، بیزل اور سفید تل کے ساتھ۔"
        ),
        priceSingle = 950,
        servingBadge = LocalizedText("RICE BOWL", "رائس باؤل"),
        spiceLevel = 3,
        prepTimeMin = 16,
        isPopular = true,
        whatsInside = listOf(
            DetailPoint(
                LocalizedText("Steamed Fluffy Rice Base", "ابلے ہوئے نرم چاول"),
                LocalizedText("Warm plain steamed white rice engineered to soak up glossy Red Dragon sauce.", "گرم اور کھلے ہوئے سفید ابلے چاول جو ساس کو بخوبی جذب کرتے ہیں۔")
            ),
            DetailPoint(
                LocalizedText("Crispy Fried Chicken in Red Dragon Sauce", "ریڈ ڈریگن ساس میں کرسپی چکن"),
                LocalizedText("Crunchy fried chicken pieces tossed in a bold, zesty, bright-red sweet-spicy glaze.", "کرسپی چکن کے ٹکڑے تیکھی، چٹپٹی اور ہلکی میٹھی سرخ ڈریگن ساس میں۔")
            ),
            DetailPoint(
                LocalizedText("Green Beans, Sweet Corn & Herbs", "ہری پھلی، سویٹ کارن اور بیزل"),
                LocalizedText("Served with crisp fresh green beans, sweet corn, fresh basil leaves, and toasted white sesame seeds.", "تازہ ہری پھلی، میٹھے مکئی کے دانے، تازہ بیزل اور سفید تل کی گارنش۔")
            )
        ),
        whatsNotInside = listOf(
            DetailPoint(
                LocalizedText("NOT Biryani or Fried Egg Rice", "بریانی یا ایگ فرائیڈ رائس نہیں"),
                LocalizedText("Clean steamed white rice base — no biryani masala, no fried egg, and no noodles.", "اس کے نیچے سادہ ابلے سفید چاول ہیں — بریانی مصالحہ، انڈا یا نوڈلز نہیں ہیں۔")
            ),
            DetailPoint(
                LocalizedText("NO Peanuts & NO Cream Sauce", "مونگ پھلی اور کریم ساس نہیں"),
                LocalizedText("Nut-free and dairy-free glossy red glaze. For nutty flavor choose Kung Pao; for creamy white choose Jalapeño Spark.", "اس میں مونگ پھلی یا سفید کریم نہیں۔ نٹی ذائقے کے لیے کُنگ پاؤ اور کریمی کے لیے ہالی پینو اسپارک منتخب کریں۔")
            )
        ),
        tasteAndPrep = LocalizedText(
            "Crispy chicken is tossed fresh in fiery-zesty red chili dragon sauce with bright basil aroma and placed over hot steamed rice beside blanched veggies.",
            "تیز چٹپٹی سرخ ساس میں تازہ ٹاس کیا گیا چکن، بیزل اور تل کی خوشبو کے ساتھ گرم چاولوں پر پیش۔"
        ),
        history = RecipeHistory(
            originRegion = LocalizedText("Sichuan & Indo-Chinese Fusion", "سچوان اور انڈو-چائنیز فیوژن"),
            era = LocalizedText("1990s – 2000s", "1990ء تا 2000ء"),
            story = LocalizedText(
                "Named after the vibrant ruby-red chili lacquer prized in Chinese wok cooking, Red Dragon chicken emerged from modern Indo-Chinese and urban Pan-Asian kitchens seeking bold tang, garlic warmth, and glossy sesame visual appeal.",
                "چینی کھانوں کی مشہور سرخ چمکدار مرچ ساس سے نام پا کر ریڈ ڈریگن چکن انڈو-چائنیز اور جدید ایشیائی کچنز سے ابھرا، جہاں تیکھے پن، لہسن اور تل کی خوشبو کو یکجا کیا گیا۔"
            ),
            bprTwist = LocalizedText(
                "Fresh basil and sweet corn brighten the fiery red glaze so every spoonful balances heat and freshness.",
                "تازہ بیزل اور میٹھے مکئی کے دانے تیکھی سرخ ساس کو تازگی اور لاجواب ذائقہ دیتے ہیں۔"
            )
        )
    ),
    MenuItem(
        id = "kung_pao_rice",
        category = MenuCategory.RICE_BOWLS,
        visualType = DishVisualType.KUNG_PAO_RICE,
        name = LocalizedText("Kung Pao", "کُنگ پاؤ رائس باؤل"),
        shortDescription = LocalizedText(
            "Steamed Rice & Crispy Chicken in savory nutty Kung Pao Sauce with Green Beans, Sweet Corn, Peanuts & Green Onions.",
            "ابلے چاول اور کرسپی چکن، خوشبودار نٹی کُنگ پاؤ ساس، ہری پھلی، سویٹ کارن، بھنی مونگ پھلی اور ہری پیاز کے ساتھ۔"
        ),
        priceSingle = 950,
        servingBadge = LocalizedText("CONTAINS PEANUTS", "مونگ پھلی شامل"),
        spiceLevel = 2,
        prepTimeMin = 16,
        whatsInside = listOf(
            DetailPoint(
                LocalizedText("Savory, Nutty & Aromatic Sauce", "ذائقہ دار، نٹی اور خوشبودار ساس"),
                LocalizedText("Dark glossy umami Kung Pao glaze infused with garlic, soy, and toasted aromatics.", "لہسن، سویا اور خوشبودار مصالحوں سے بنی گہری ذائقہ دار کُنگ پاؤ ساس۔")
            ),
            DetailPoint(
                LocalizedText("Roasted Peanuts & Green Onions", "بھنی ہوئی مونگ پھلی اور ہری پیاز"),
                LocalizedText("Finished generously with crunchy roasted peanuts and crisp green onion slices.", "کرسپی بھنی مونگ پھلی اور تازہ کٹی ہری پیاز کی بھرپور سجاوٹ۔")
            ),
            DetailPoint(
                LocalizedText("Steamed Rice, Green Beans & Corn", "ابلے چاول، ہری پھلی اور سویٹ کارن"),
                LocalizedText("Balanced bowl with crispy fried chicken, white rice, green beans, and sweet corn.", "کرسپی چکن، گرم ابلے چاول، ہری پھلی اور سویٹ کارن کے ساتھ مکمل باؤل۔")
            )
        ),
        whatsNotInside = listOf(
            DetailPoint(
                LocalizedText("Allergy Alert: CONTAINS PEANUTS", "الرجی نوٹ: اس میں مونگ پھلی ہے"),
                LocalizedText("Not suitable for peanut-allergic guests. Please choose Red Dragon, Moroccan, or Jalapeño Spark instead.", "اگر آپ کو مونگ پھلی سے الرجی ہے تو یہ مت کھائیں؛ اس کے بجائے ریڈ ڈریگن یا مراکن رائس باؤل لیں۔")
            ),
            DetailPoint(
                LocalizedText("NOT Creamy & NOT Extreme Spicy", "کریمی نہیں اور بہت تیز مرچ نہیں"),
                LocalizedText("Dark savory soy-based glaze — no milk/cream and gentler heat than Red Dragon.", "یہ دودھ یا کریم والی ساس نہیں بلکہ سویا بیسڈ گہری ساس ہے اور اس کی مرچ متوازن ہے۔")
            )
        ),
        tasteAndPrep = LocalizedText(
            "Crispy chicken meets savory aromatic wok sauce, layered over steamed rice and topped right before serving so roasted peanuts stay super crunchy.",
            "کرسپی چکن کو خوشبودار کُنگ پاؤ ساس میں ٹاس کر کے چاولوں پر رکھا جاتا ہے اور آخر میں کرنچی بھنی مونگ پھلی ڈالی جاتی ہے۔"
        ),
        history = RecipeHistory(
            originRegion = LocalizedText("Sichuan Province, China", "صوبہ سچوان، چین"),
            era = LocalizedText("Qing Dynasty (1870s)", "چنگ خاندان (1870ء کی دہائی)"),
            story = LocalizedText(
                "Named after Ding Baozhen, a late Qing Dynasty governor of Sichuan titled 'Gōngbǎo' (Palace Guardian). His household chefs invented the iconic stir-fry balancing tender diced chicken, tangy vinegar-soy glaze, chilies, and crunchy roasted peanuts — now celebrated worldwide.",
                "یہ ڈش چین کے صوبہ سچوان کے گورنر ڈنگ باؤژین (لقب: گونگ باؤ یعنی محل کا محافظ) کے نام پر مشہور ہوئی۔ ان کے شاہی باورچیوں نے چکن، خوشبودار سویا سرکہ ساس اور بھنی مونگ پھلی کا یہ لازوال امتزاج تخلیق کیا۔"
            ),
            bprTwist = LocalizedText(
                "Crispy coated chicken upgrades the classic stir-fry texture while fresh sweet corn balances the rich nutty glaze.",
                "بی پی آر نے روایتی چکن کے بجائے کرسپی چکن اور سویٹ کارن شامل کر کے نیا کرنچ دیا ہے۔"
            )
        )
    ),
    MenuItem(
        id = "moroccan_rice",
        category = MenuCategory.RICE_BOWLS,
        visualType = DishVisualType.MOROCCAN_RICE,
        name = LocalizedText("Moroccan", "مراکن رائس باؤل"),
        shortDescription = LocalizedText(
            "Steamed Rice & Crispy Chicken drenched in Rich Creamy Spicy Moroccan Sauce with Green Beans & Sweet Corn.",
            "ابلے چاول اور کرسپی چکن، گاڑھی کریمی اسپائسی مراکن ساس، ہری پھلی اور سویٹ کارن کے ساتھ۔"
        ),
        priceSingle = 950,
        servingBadge = LocalizedText("CREAMY SPICY", "کریمی اسپائسی"),
        spiceLevel = 3,
        prepTimeMin = 17,
        isPopular = true,
        whatsInside = listOf(
            DetailPoint(
                LocalizedText("Rich Creamy Spicy Moroccan Sauce", "گاڑھی کریمی اسپائسی مراکن ساس"),
                LocalizedText("Velvety tomato-cream sauce spiced with warm North African paprika, cumin, garlic, and chili.", "پیپریکا، زیرہ، لہسن اور مرچ سے مہکتی مخملی اور چٹپٹی کریمی مراکن ساس۔")
            ),
            DetailPoint(
                LocalizedText("Crispy Fried Chicken & Steamed Rice", "کرسپی چکن اور ابلے چاول"),
                LocalizedText("Crispy golden chicken generously drenched in orange-amber sauce atop warm steamed rice.", "گرم ابلے چاولوں کے اوپر گاڑھی مراکن ساس میں ڈوبا ہوا کرسپی چکن۔")
            ),
            DetailPoint(
                LocalizedText("Green Beans & Sweet Corn", "ہری پھلی اور سویٹ کارن"),
                LocalizedText("Side pairing of crisp fresh green beans and golden sweet corn.", "ساتھ میں تازہ ہری پھلی اور میٹھے مکئی کے دانے۔")
            )
        ),
        whatsNotInside = listOf(
            DetailPoint(
                LocalizedText("NO Peanuts & NO White Alfredo Base", "مونگ پھلی اور سادہ سفید کریم نہیں"),
                LocalizedText("Nut-free. Unlike white Jalapeño Spark, Moroccan sauce is vibrant warm-spiced orange/red cream.", "اس میں مونگ پھلی نہیں ہے اور یہ سادہ سفید ساس نہیں بلکہ سرخ-نارنجی مصالحہ دار کریمی ساس ہے۔")
            ),
            DetailPoint(
                LocalizedText("NOT Plain Boiled — Richly Spiced", "پھیکا نہیں — بھرپور مصالحہ دار"),
                LocalizedText("Delivers bold aromatic spice warmth, ideal for Pakistani taste buds.", "پاکستانی ذائقے کے عین مطابق بھرپور، گرم اور چٹپٹا ذائقہ۔")
            )
        ),
        tasteAndPrep = LocalizedText(
            "Slow-simmered spiced Moroccan cream coats crispy chicken right before layering over fluffy white rice and crisp side vegetables.",
            "آہستہ پکی ہوئی خوشبودار مراکن کریم ساس کو کرسپی چکن اور گرم چاولوں پر ڈال کر پیش کیا جاتا ہے۔"
        ),
        history = RecipeHistory(
            originRegion = LocalizedText("Morocco (North Africa) × Modern Fusion", "مراکش (شمالی افریقہ) × جدید فیوژن"),
            era = LocalizedText("Ancient Spice Routes – Modern Era", "قدیم مصالحہ جاتی راستے"),
            story = LocalizedText(
                "Inspired by Morocco's centuries-old spice traditions blending roasted cumin, sweet paprika, coriander, and fiery chili peppers, modern café chefs in South Asia and Europe transformed those fragrant tagine notes into a velvety creamy rice-bowl sauce.",
                "مراکش کی صدیوں پرانی مصالحہ جاتی روایت جس میں زیرہ، پیپریکا، دھنیا اور تیکھی مرچ شامل ہے، جدید شیفز نے اسے کریمی ٹچ دے کر رائس باؤل کی سب سے پسندیدہ ساس بنا دیا۔"
            ),
            bprTwist = LocalizedText(
                "Bold Lahori-approved spice warmth inside silky creaminess — BPR's most comforting spicy bowl.",
                "مخملی کریمی پن اور تیکھے مسالوں کا شاندار امتزاج جو ہر چمچ کو یادگار بناتا ہے۔"
            )
        )
    ),
    MenuItem(
        id = "jalapeno_spark_rice",
        category = MenuCategory.RICE_BOWLS,
        visualType = DishVisualType.JALAPENO_RICE,
        name = LocalizedText("Jalapeño Spark", "ہالی پینو اسپارک رائس باؤل"),
        shortDescription = LocalizedText(
            "Steamed Rice & Crispy Chicken in Creamy Sautéed Jalapeño White Sauce with Green Beans, Sweet Corn & Jalapeños.",
            "ابلے چاول اور کرسپی چکن، کریمی سوتے ہالی پینو وائٹ ساس، ہری پھلی، سویٹ کارن اور سلائس ہالی پینو کے ساتھ۔"
        ),
        priceSingle = 950,
        servingBadge = LocalizedText("WHITE CREAMY", "کریمی وائٹ ساس"),
        spiceLevel = 2,
        prepTimeMin = 17,
        whatsInside = listOf(
            DetailPoint(
                LocalizedText("Creamy Sautéed Jalapeño White Sauce", "کریمی سوتے ہالی پینو وائٹ ساس"),
                LocalizedText("Silky white garlic-cream sauce infused with pan-sautéed jalapeños for tangy sparkle.", "لہسن اور کریم سے بنی سفید مخملی ساس جس میں ہالی پینو کا چٹپٹا تڑکا لگایا جاتا ہے۔")
            ),
            DetailPoint(
                LocalizedText("Crispy Chicken & Sliced Jalapeños", "کرسپی چکن اور ہالی پینو سلائس"),
                LocalizedText("Golden chicken pieces simmered gently in the white sauce and topped with fresh sliced jalapeños.", "کرسپی چکن کے ٹکڑے کریمی ساس میں، اوپر سے ہالی پینو کے تازہ سلائس۔")
            ),
            DetailPoint(
                LocalizedText("Steamed Rice, Green Beans & Corn", "ابلے چاول، ہری پھلی اور سویٹ کارن"),
                LocalizedText("Classic BPR rice bowl base with crisp veggies for balanced texture.", "گرم ابلے چاول، ہری پھلی اور سویٹ کارن کے ساتھ۔")
            )
        ),
        whatsNotInside = listOf(
            DetailPoint(
                LocalizedText("NO Red Chili Glaze & NO Peanuts", "سرخ گلیز اور مونگ پھلی نہیں"),
                LocalizedText("Bright creamy white sauce (not sweet Asian red) and completely peanut-free.", "یہ چمکدار سفید کریمی ساس ہے، میٹھی سرخ ایشین ساس نہیں اور مونگ پھلی سے پاک ہے۔")
            ),
            DetailPoint(
                LocalizedText("NOT Extremely Hot", "شدید مرچ نہیں"),
                LocalizedText("Mild-to-medium zesty jalapeño spark softened beautifully by rich cream.", "ہالی پینو کا ہلکا اور چٹپٹا مزہ کریم کی بدولت بہت متوازن رہتا ہے۔")
            )
        ),
        tasteAndPrep = LocalizedText(
            "Jalapeños are gently sautéed to release bright green warmth into rich white cream sauce, then paired with crispy chicken and steamed rice.",
            "ہالی پینو کو ہلکا سوتے کر کے سفید کریم ساس میں شامل کیا جاتا ہے اور کرسپی چکن و گرم چاولوں کے ساتھ پیش۔"
        ),
        history = RecipeHistory(
            originRegion = LocalizedText("Veracruz, Mexico & Tex-Mex Kitchens", "ویراکروز (میکسیکو) اور ٹیکس میکس"),
            era = LocalizedText("1970s – Present", "1970ء تا حال"),
            story = LocalizedText(
                "Named after Xalapa, Mexico, the vibrant green jalapeño pepper became a cornerstone of Tex-Mex comfort cooking. Pairing sautéed green chilies with velvety cream sauce created a cool-yet-sparkling contrast now popular in rice bowls and steaks.",
                "میکسیکو کے شہر شالاپا سے منسوب ہالی پینو مرچ ٹیکس میکس کھانوں کی جان بن گئی۔ اسے مکھن اور سفید کریم ساس کے ساتھ ملا کر ایک تازہ، ٹھنڈا مگر چٹپٹا ذائقہ تیار ہوا۔"
            ),
            bprTwist = LocalizedText(
                "Offers a smooth white-sauce alternative for guests who want creaminess with a lively green chili spark.",
                "ان مہمانوں کے لیے بہترین انتخاب جو سفید کریمی ساس میں ہلکی سبز مرچ کا مزہ چاہتے ہیں۔"
            )
        )
    ),

    // ───────── PASTAS ─────────
    MenuItem(
        id = "alfredo_pasta",
        category = MenuCategory.PASTAS,
        visualType = DishVisualType.ALFREDO_PASTA,
        name = LocalizedText("Alfredo Pasta", "الفریڈو پاستا"),
        shortDescription = LocalizedText(
            "Penne Pasta in rich creamy White Sauce with Sautéed Mushrooms, Fried Chicken, Special Spices & Parsley.",
            "پینی پاستا گاڑھی کریمی وائٹ ساس، سوتے مشروم، فرائیڈ چکن، ہاؤس اسپیشل مصالحوں اور پارسلے کے ساتھ۔"
        ),
        priceSingle = 1050,
        servingBadge = LocalizedText("CREAMY PENNE", "کریمی پینی"),
        spiceLevel = 1,
        prepTimeMin = 17,
        isPopular = true,
        whatsInside = listOf(
            DetailPoint(
                LocalizedText("Penne Pasta in Velvety White Sauce", "پینی پاستا اور گاڑھی وائٹ ساس"),
                LocalizedText("Tube-shaped penne cooked al dente so rich white cream sauce fills every hollow piece.", "پینی پاستا اس انداز میں تیار کہ گاڑھی سفید کریم ساس ہر پیس کے اندر تک بھر جاتی ہے۔")
            ),
            DetailPoint(
                LocalizedText("Sautéed Mushrooms & Fried Chicken", "سوتے مشروم اور فرائیڈ چکن"),
                LocalizedText("Savory golden mushrooms paired with tender crispy-coated fried chicken bites.", "مکھن میں بھنے مشروم اور نرم و کرسپی فرائیڈ چکن کے ٹکڑے۔")
            ),
            DetailPoint(
                LocalizedText("House Spices & Dried Parsley", "ہاؤس مصالحے اور پارسلے"),
                LocalizedText("Finished with fragrant dried parsley and subtle BPR black-pepper house seasoning.", "خوشبودار خشک پارسلے اور ہلکے خاص مصالحوں سے سجا ہوا۔")
            )
        ),
        whatsNotInside = listOf(
            DetailPoint(
                LocalizedText("NOT Spicy & NO Red Sauce", "تیز مرچ اور سرخ ساس نہیں"),
                LocalizedText("Classic comforting creamy white pasta — zero red bird chilies. For spicy creamy pasta choose BPR Pasta.", "یہ ہلکا اور کریمی سفید پاستا ہے؛ اگر آپ کو تیز مصالحے والا کریمی پاستا چاہیے تو 'بی پی آر پاستا' لیں۔")
            ),
            DetailPoint(
                LocalizedText("NOT Macaroni & NO Pickles", "میکرونی اور پکلز نہیں"),
                LocalizedText("Uses penne tubes (not elbow macaroni) and never includes pickles.", "اس میں پینی پاستا استعمال ہوتا ہے، ایلبو میکرونی یا پکلز نہیں۔")
            )
        ),
        tasteAndPrep = LocalizedText(
            "Penne is tossed in simmering butter-garlic cream sauce with golden mushrooms and freshly fried chicken, dusted lightly with dried parsley.",
            "مکھن، لہسن اور کریم کی گاڑھی ساس میں پینی پاستا، مشروم اور فرائیڈ چکن کو ملا کر گرم گرم پیش کیا جاتا ہے۔"
        ),
        history = RecipeHistory(
            originRegion = LocalizedText("Rome, Italy", "روم، اٹلی"),
            era = LocalizedText("1908", "1908ء"),
            story = LocalizedText(
                "Created in 1908 by Roman restaurateur Alfredo di Lelio to restore his pregnant wife Ines's appetite, the original dish tossed hot pasta purely with rich sweet butter and aged Parmesan. Hollywood stars Mary Pickford and Douglas Fairbanks fell in love with it on their honeymoon in the 1920s and made 'Alfredo' world-famous.",
                "1908ء میں روم کے ریسٹورنٹ مالک الفریڈو ڈی لیلیو نے یہ پاستا اپنی اہلیہ کے لیے خاص مکھن اور پنیر سے تیار کیا تھا۔ 1920ء میں ہالی وڈ کے مشہور اداکاروں نے اسے چکھا اور پوری دنیا میں مشہور کر دیا۔"
            ),
            bprTwist = LocalizedText(
                "Elevated for Lahore with ridged penne, sautéed mushrooms, crispy fried chicken, and warm savory herbs.",
                "لاہور کے ذائقے کے لیے اس میں سوتے مشروم، فرائیڈ چکن اور خوشبودار ہربز شامل کر کے شاندار بنایا گیا ہے۔"
            )
        )
    ),
    MenuItem(
        id = "bpr_pasta",
        category = MenuCategory.PASTAS,
        visualType = DishVisualType.BPR_PASTA,
        name = LocalizedText("BPR Pasta", "بی پی آر اسپیشل پاستا"),
        shortDescription = LocalizedText(
            "Penne Pasta in Creamy Spicy Signature Sauce with Fried Chicken, Special Spices & Red Thai Bird Chilies.",
            "پینی پاستا کریمی اسپائسی سگنیچر ساس، فرائیڈ چکن، ہاؤس مصالحوں اور ریڈ تھائی برڈ چلی کے ساتھ۔"
        ),
        priceSingle = 1050,
        servingBadge = LocalizedText("SIGNATURE SPICY", "اسپیشل اسپائسی"),
        spiceLevel = 4,
        prepTimeMin = 17,
        isPopular = true,
        whatsInside = listOf(
            DetailPoint(
                LocalizedText("Creamy Spicy Signature Sauce", "کریمی اسپائسی سگنیچر ساس"),
                LocalizedText("Rich velvety sauce infused with BPR's secret bold spicy blend.", "گاڑھی مخملی ساس جس میں بی پی آر کے خاص تیز مصالحے شامل ہیں۔")
            ),
            DetailPoint(
                LocalizedText("Fried Chicken & Red Thai Bird Chilies", "فرائیڈ چکن اور تھائی سرخ مرچ"),
                LocalizedText("Topped with golden fried chicken chunks and sharp fiery Red Thai Bird Chilies.", "کرسپی فرائیڈ چکن اور تیز سرخ تھائی برڈ مرچوں کی گارنش۔")
            ),
            DetailPoint(
                LocalizedText("Penne Pasta & House Spices", "پینی پاستا اور ہاؤس مصالحے"),
                LocalizedText("Ridged penne holding glossy spicy cream inside every bite.", "پینی پاستا جو ہر لقمے میں گاڑھی اسپائسی کریم کو بھرپور انداز میں سموئے رکھتا ہے۔")
            )
        ),
        whatsNotInside = listOf(
            DetailPoint(
                LocalizedText("NOT Mild Alfredo", "سادہ الفریڈو جیسا ہلکا نہیں"),
                LocalizedText("Real spicy heat from Red Thai Bird Chilies — avoid if sensitive to spice.", "یہ الفریڈو کی طرح پھیکا نہیں بلکہ تیز مرچ والا اسپیشل پاستا ہے۔")
            ),
            DetailPoint(
                LocalizedText("NO Mushrooms Included", "مشروم شامل نہیں"),
                LocalizedText("Unlike Alfredo Pasta, BPR Pasta focuses purely on bold spicy cream and fried chicken (no mushrooms).", "الفریڈو پاستا کے برعکس اس میں مشروم نہیں ہوتے، بلکہ صرف چکن اور اسپائسی کریم ہوتی ہے۔")
            )
        ),
        tasteAndPrep = LocalizedText(
            "Silky cream sauce meets crushed Thai bird chili warmth and house spices, tossed with penne and fried chicken right before plating.",
            "کریمی ساس میں تھائی سرخ مرچ اور خاص مصالحوں کا تڑکا لگا کر پینی پاستا اور فرائیڈ چکن کے ساتھ تیار۔"
        ),
        history = RecipeHistory(
            originRegion = LocalizedText("Italy × Southeast Asia × Lahore", "اٹلی × تھائی لینڈ × لاہور"),
            era = LocalizedText("Contemporary Signature", "دورِ حاضر کی خاص ایجاد"),
            story = LocalizedText(
                "Drawing inspiration from Italy's fiery Penne all'Arrabbiata and modern café creamy rosé pastas, BPR developed its own house-signature pasta using potent Thai Bird's Eye chilies ('phrik khi nu') that deliver crisp, clean heat through luxurious cream.",
                "اٹلی کے مشہور تیکھے پاستا 'ارابیاتا' اور جدید کریمی پاستا سے متاثر ہو کر بی پی آر نے تیز تھائی سرخ مرچ کے ساتھ اپنی خصوصی سگنیچر ریسپی تیار کی۔"
            ),
            bprTwist = LocalizedText(
                "BPR's namesake bowl — created specifically for Lahore diners who love creamy pasta with unapologetic spice.",
                "خاص طور پر ان لاہور والوں کے لیے جو کریمی پاستا میں بھرپور اور کرارا مصالحہ پسند کرتے ہیں۔"
            )
        )
    ),
    MenuItem(
        id = "mac_n_cheese",
        category = MenuCategory.PASTAS,
        visualType = DishVisualType.MAC_N_CHEESE,
        name = LocalizedText("Mac N Cheese", "میک اینڈ چیز"),
        shortDescription = LocalizedText(
            "Macaroni in rich Cheese Sauce with Fried Chicken & Special Spices, topped with Pickles & Buttery Sauce drizzle.",
            "میکرونی گاڑھی چیز ساس، فرائیڈ چکن اور ہاؤس مصالحوں کے ساتھ، اوپر سے پکلز اور بٹری ساس کی ڈرزل۔"
        ),
        priceSingle = 1050,
        servingBadge = LocalizedText("CHEESY COMFORT", "چیزی کمفرٹ"),
        spiceLevel = 1,
        prepTimeMin = 17,
        whatsInside = listOf(
            DetailPoint(
                LocalizedText("Macaroni in Rich Cheese Sauce", "گاڑھی چیز ساس میں میکرونی"),
                LocalizedText("Classic curved macaroni generously enveloped in silky golden cheddar cheese sauce.", "کلاسک ایلبو میکرونی جو گاڑھی اور سنہری چیز ساس میں ڈوبی ہوتی ہے۔")
            ),
            DetailPoint(
                LocalizedText("Fried Chicken & House Spices", "فرائیڈ چکن اور خاص مصالحے"),
                LocalizedText("Savory golden fried chicken pieces mixed in with BPR's warming spice blend.", "فرائیڈ چکن کے ٹکڑے اور بی پی آر کے خاص ذائقہ دار مصالحے۔")
            ),
            DetailPoint(
                LocalizedText("Pickles & Buttery Sauce Drizzle", "پکلز اور بٹری ساس کی تہہ"),
                LocalizedText("Finished with crisp tangy pickles and a glossy drizzle of rich buttery sauce.", "ذائقے کو متوازن کرنے کے لیے کھٹے پکلز اور مکھن والی ساس۔")
            )
        ),
        whatsNotInside = listOf(
            DetailPoint(
                LocalizedText("NO Mushrooms & NO Thai Chilies", "مشروم اور تیز سرخ مرچ نہیں"),
                LocalizedText("Cheese-forward comfort bowl — no mushrooms and not fiery hot.", "یہ مکمل چیز کے ذائقے والا پاستا ہے، اس میں مشروم یا تیز تھائی مرچ نہیں ہے۔")
            ),
            DetailPoint(
                LocalizedText("NOT Vegetarian (Contains Chicken)", "سبزی خور نہیں (چکن شامل ہے)"),
                LocalizedText("Includes savory fried chicken — not a plain cheese-only macaroni.", "یہ صرف سادہ چیز میکرونی نہیں بلکہ اس میں فرائیڈ چکن شامل ہے۔")
            )
        ),
        tasteAndPrep = LocalizedText(
            "Curved macaroni simmers in velvety melted cheese sauce until glossy, finished with fried chicken, tangy pickles, and warm butter drizzle.",
            "میکرونی کو گاڑھی پگھلی ہوئی چیز ساس میں پکا کر فرائیڈ چکن، پکلز اور بٹری ساس کے ساتھ پیش۔"
        ),
        history = RecipeHistory(
            originRegion = LocalizedText("Italy, England & Colonial America", "اٹلی، انگلینڈ اور امریکہ"),
            era = LocalizedText("14th Century – 1780s", "چودہویں صدی تا 1780ء"),
            story = LocalizedText(
                "One of the world's oldest comfort dishes: a recipe for 'de lasanis' layered with pasta and cheese appeared in Italy's 14th-century cookbook Liber de Coquina. In the late 1700s, Thomas Jefferson brought a pasta machine and recipe from Europe to America, where Mac N Cheese became an iconic classic.",
                "یہ دنیا کے قدیم ترین لذیذ کھانوں میں سے ایک ہے۔ چودہویں صدی کی اطالوی کتاب میں پاستا اور چیز کی پہلی ریسپی ملی تھی، اور 1780ء میں امریکی صدر تھامس جیفرسن اسے یورپ سے امریکہ لے آئے۔"
            ),
            bprTwist = LocalizedText(
                "Tangy pickles cut brilliantly through rich melted cheddar and buttery sauce, alongside crispy fried chicken.",
                "پگھلی ہوئی چیز اور بٹری ساس کے گاڑھے پن کو کھٹے پکلز کا کرنچ ایک حیران کن ذائقہ دیتا ہے۔"
            )
        )
    ),

    // ───────── DRINKS ─────────
    MenuItem(
        id = "soft_drink_regular",
        category = MenuCategory.DRINKS,
        visualType = DishVisualType.SOFT_DRINK,
        name = LocalizedText("Soft Drink (Regular)", "سافٹ ڈرنک (ریگولر)"),
        shortDescription = LocalizedText(
            "Chilled carbonated soft drink cup / regular glass.",
            "ٹھنڈی اور تروتازہ ریگولر سافٹ ڈرنک۔"
        ),
        priceSingle = 120,
        servingBadge = LocalizedText("CHILLED", "ٹھنڈی"),
        spiceLevel = 0,
        prepTimeMin = 2,
        whatsInside = listOf(
            DetailPoint(
                LocalizedText("Chilled Carbonated Soft Drink", "ٹھنڈی گیس والی سافٹ ڈرنک"),
                LocalizedText("Refreshing cold soda served chilled to wash down spicy burgers and fries.", "برگر اور فرائز کے ساتھ تازگی بخش ٹھنڈی سافٹ ڈرنک۔")
            )
        ),
        whatsNotInside = listOf(
            DetailPoint(
                LocalizedText("NOT a Sealed Tin Can", "سیل بند کین نہیں"),
                LocalizedText("Regular fountain/bottle serving. For a sealed aluminum tin choose Soft Drink (Can) Rs. 160.", "یہ ریگولر گلاس/بوتل سرونگ ہے۔ اگر آپ کو سیل بند کین چاہیے تو 160 روپے والا کین منتخب کریں۔")
            )
        ),
        tasteAndPrep = LocalizedText(
            "Kept icy chilled and poured fresh for instant fizz alongside hot orders.",
            "فوری ٹھنڈک اور تیز فِز کے لیے برف جیسی ٹھنڈی رکھی جاتی ہے۔"
        ),
        history = RecipeHistory(
            originRegion = LocalizedText("Europe & Atlanta (USA)", "یورپ اور اٹلانٹا (امریکہ)"),
            era = LocalizedText("1767 – 1886", "1767ء تا 1886ء"),
            story = LocalizedText(
                "Carbonated water was invented by Joseph Priestley in 1767, and by the late 1880s soda fountains began pairing effervescent bubbles with caramel and citrus syrups — creating the classic mealtime soft drink.",
                "کاربونیٹڈ پانی 1767ء میں ایجاد ہوا اور 1886ء کے قریب اس میں لذیذ فلیورز ملا کر سافٹ ڈرنکس تیار کی گئیں جو آج ہر کھانے کا لازمی حصہ ہیں۔"
            ),
            bprTwist = LocalizedText(
                "Budget-friendly chilled refresher for any solo burger, wrap, or tender platter.",
                "صرف 120 روپے میں ہر برگر اور ٹینڈر کے ساتھ بہترین ٹھنڈا ساتھ۔"
            )
        )
    ),
    MenuItem(
        id = "soft_drink_can",
        category = MenuCategory.DRINKS,
        visualType = DishVisualType.DRINK_CAN,
        name = LocalizedText("Soft Drink (Can)", "سافٹ ڈرنک (کین)"),
        shortDescription = LocalizedText(
            "Factory-sealed chilled aluminum soda can (250ml).",
            "ٹھنڈا سیل بند سافٹ ڈرنک کین (250 ملی لیٹر)۔"
        ),
        priceSingle = 160,
        servingBadge = LocalizedText("SEALED CAN", "سیل بند کین"),
        spiceLevel = 0,
        prepTimeMin = 1,
        whatsInside = listOf(
            DetailPoint(
                LocalizedText("Sealed Chilled Aluminum Can", "سیل بند ٹھنڈا کین"),
                LocalizedText("Ideal for delivery and carhop orders — stays maximum cold and fizzy until you pop it open.", "ڈیلیوری اور کار ہاپ کے لیے بہترین — کھلنے تک بھرپور ٹھنڈا اور گیس برقرار رہتی ہے۔")
            )
        ),
        whatsNotInside = listOf(
            DetailPoint(
                LocalizedText("NOT Open Cup / NOT 500ml", "کھلا کپ نہیں / بڑی بوتل نہیں"),
                LocalizedText("Standard single-serve sealed tin can (approx. 250ml).", "یہ سنگل سرونگ سیل بند کین ہے، کھلا گلاس یا بڑی بوتل نہیں۔")
            )
        ),
        tasteAndPrep = LocalizedText(
            "Stored in deep chillers and packed carefully away from hot food bags during delivery.",
            "گہرے کولر میں ٹھنڈا رکھ کر ڈیلیوری کے دوران گرم کھانے سے الگ پیک کیا جاتا ہے۔"
        ),
        history = RecipeHistory(
            originRegion = LocalizedText("United States", "امریکہ"),
            era = LocalizedText("1953 – 1963", "1953ء تا 1963ء"),
            story = LocalizedText(
                "Canned soft drinks took off in the 1950s and transformed takeout culture when Ermal Fraze invented the convenient pull-tab lid in 1959 — allowing cold drinks to travel effortlessly without spilling.",
                "1950ء کی دہائی میں کین والی ڈرنکس آئیں اور 1959ء میں پُل ٹیب ڈھکن کی ایجاد نے انہیں ٹیک اوے اور سفر کے لیے دنیا کی آسان ترین ڈرنک بنا دیا۔"
            ),
            bprTwist = LocalizedText(
                "Recommended option for Delivery and Carhop so every sip stays crisply carbonated.",
                "ڈیلیوری اور کار ہاپ آرڈرز کے لیے بہترین انتخاب۔"
            )
        )
    ),
    MenuItem(
        id = "mineral_water",
        category = MenuCategory.DRINKS,
        visualType = DishVisualType.WATER,
        name = LocalizedText("Mineral Water (500ml)", "منرل واٹر (500 ملی لیٹر)"),
        shortDescription = LocalizedText(
            "Sealed purified chilled mineral water bottle (500ml).",
            "ٹھنڈی اور صاف سیل بند منرل واٹر کی بوتل (500 ملی لیٹر)۔"
        ),
        priceSingle = 100,
        servingBadge = LocalizedText("500 ML", "500 ملی لیٹر"),
        spiceLevel = 0,
        prepTimeMin = 1,
        whatsInside = listOf(
            DetailPoint(
                LocalizedText("Purified 500ml Sealed Bottle", "صاف 500 ملی لیٹر سیل بند بوتل"),
                LocalizedText("Clean, balanced mineral water — served chilled or ask for normal temperature in order notes.", "صاف اور متوازن منرل واٹر، ٹھنڈی دستیاب ہے یا آرڈر نوٹ میں نارمل لکھ دیں۔")
            )
        ),
        whatsNotInside = listOf(
            DetailPoint(
                LocalizedText("NO Sugar, NO Gas, NO Calories", "چینی، گیس یا کیلوریز نہیں"),
                LocalizedText("100% still pure water — zero fizz or flavoring.", "یہ بالکل خالص سادہ پانی ہے، اس میں کوئی گیس یا فلیور نہیں۔")
            )
        ),
        tasteAndPrep = LocalizedText(
            "Sealed fresh and kept chilled for crisp hydration after spicy Nashville tenders or rice bowls.",
            "تیز مصالحہ دار نیش وِل ٹینڈرز یا رائس باؤلز کے بعد بہترین خالص تازگی۔"
        ),
        history = RecipeHistory(
            originRegion = LocalizedText("Europe & Worldwide", "یورپ اور دنیا بھر میں"),
            era = LocalizedText("1600s – Modern Era", "سترہویں صدی تا حال"),
            story = LocalizedText(
                "Bottled mineral spring water began in Europe in the 17th century as travelers valued clean, naturally balanced hydration on the move. Today, sealed purified water remains the healthiest pairing for rich meals.",
                "سترہویں صدی میں یورپ میں صاف چشموں کے پانی کو بوتلوں میں محفوظ کرنے کا رواج شروع ہوا۔ آج یہ ہر کھانے کے ساتھ صحت مند ترین انتخاب ہے۔"
            ),
            bprTwist = LocalizedText(
                "Always sealed and hygienically stored for every Dine-in, Takeaway, Delivery, and Carhop order.",
                "ہر آرڈر کے ساتھ صاف اور محفوظ سیل بند بوتل۔"
            )
        )
    )
)
