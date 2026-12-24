package com.example.data.model

enum class MenuCategory(
    val id: String,
    val title: LocalizedText,
    val shortTitle: LocalizedText
) {
    ALL(
        id = "all",
        title = LocalizedText("All Menu", "مکمل مینو"),
        shortTitle = LocalizedText("All", "سب")
    ),
    TENDERS_WINGS(
        id = "tenders_wings",
        title = LocalizedText("Tenders & Wings", "ٹینڈرز اور ونگز"),
        shortTitle = LocalizedText("Tenders", "ٹینڈرز")
    ),
    FRIES(
        id = "fries",
        title = LocalizedText("Fries", "فرائز"),
        shortTitle = LocalizedText("Fries", "فرائز")
    ),
    BEEF_BURGERS(
        id = "beef_burgers",
        title = LocalizedText("Beef Burgers", "بیف برگرز"),
        shortTitle = LocalizedText("Beef", "بیف")
    ),
    CHICKEN_BURGERS(
        id = "chicken_burgers",
        title = LocalizedText("Chicken Burgers", "چکن برگرز"),
        shortTitle = LocalizedText("Chicken", "چکن")
    ),
    WRAPS(
        id = "wraps",
        title = LocalizedText("Wraps", "ریپس"),
        shortTitle = LocalizedText("Wraps", "ریپس")
    ),
    RICE_BOWLS(
        id = "rice_bowls",
        title = LocalizedText("Rice Bowls", "رائس باؤلز"),
        shortTitle = LocalizedText("Rice", "رائس")
    ),
    PASTAS(
        id = "pastas",
        title = LocalizedText("Pastas", "پاستا"),
        shortTitle = LocalizedText("Pasta", "پاستا")
    ),
    DRINKS(
        id = "drinks",
        title = LocalizedText("Drinks", "مشروبات"),
        shortTitle = LocalizedText("Drinks", "ڈرنکس")
    )
}

enum class DishVisualType {
    CHICKEN_TENDER,
    NASHVILLE_TENDER,
    ASIAN_TENDER,
    ASIAN_WINGS,
    PLAIN_FRIES,
    CURLY_FRIES,
    WAFFLE_FRIES,
    MASALA_FRIES,
    LOADED_FRIES,
    MEAL_COMBO,
    BEEF_BURGER,
    MUSHROOM_BURGER,
    ZINGA_BURGER,
    NASHVILLE_ZINGA,
    WRAP,
    RED_DRAGON_RICE,
    KUNG_PAO_RICE,
    MOROCCAN_RICE,
    JALAPENO_RICE,
    ALFREDO_PASTA,
    BPR_PASTA,
    MAC_N_CHEESE,
    SOFT_DRINK,
    DRINK_CAN,
    WATER
}

data class DetailPoint(
    val title: LocalizedText,
    val detail: LocalizedText
)

data class RecipeHistory(
    val originRegion: LocalizedText,
    val era: LocalizedText,
    val story: LocalizedText,
    val bprTwist: LocalizedText
)

data class MenuAddon(
    val id: String,
    val name: LocalizedText,
    val description: LocalizedText,
    val price: Int
)

data class MenuItem(
    val id: String,
    val category: MenuCategory,
    val visualType: DishVisualType,
    val name: LocalizedText,
    val shortDescription: LocalizedText,
    val priceSingle: Int,
    val priceDouble: Int? = null,
    val servingBadge: LocalizedText,
    val spiceLevel: Int, // 0 = Not spicy, 1 = Mild, 2 = Medium, 3 = Hot, 4 = Extra Hot
    val prepTimeMin: Int,
    val isPopular: Boolean = false,
    val isTenderUpdatedTo3Pcs: Boolean = false,
    val supportsAddons: Boolean = false,
    val whatsInside: List<DetailPoint>,
    val whatsNotInside: List<DetailPoint>,
    val tasteAndPrep: LocalizedText,
    val history: RecipeHistory
)

enum class OrderType(
    val id: String,
    val title: LocalizedText,
    val subtitle: LocalizedText,
    val fee: Int
) {
    DELIVERY(
        id = "delivery",
        title = LocalizedText("Delivery", "ڈیلیوری"),
        subtitle = LocalizedText("To your doorstep • Rs. 150", "آپ کے دروازے تک • 150 روپے"),
        fee = 150
    ),
    TAKEAWAY(
        id = "takeaway",
        title = LocalizedText("Takeaway", "ٹیک اوے"),
        subtitle = LocalizedText("Pick up at counter • Free", "کاؤنٹر سے وصول کریں • فری"),
        fee = 0
    ),
    CARHOP(
        id = "carhop",
        title = LocalizedText("Carhop", "کار ہاپ"),
        subtitle = LocalizedText("Served to your car • Free", "آپ کی گاڑی میں پیشکش • فری"),
        fee = 0
    );

    companion object {
        fun fromId(id: String): OrderType = entries.find { it.id == id } ?: DELIVERY
    }
}

enum class OrderStatus(
    val id: String,
    val stepIndex: Int,
    val label: LocalizedText,
    val description: LocalizedText
) {
    RECEIVED(
        id = "received",
        stepIndex = 0,
        label = LocalizedText("Order Placed", "آرڈر موصول ہوا"),
        description = LocalizedText(
            "Confirm via WhatsApp or call 03-111-678-333 so our kitchen starts immediately.",
            "واٹس ایپ یا کال (03-111-678-333) کے ذریعے آرڈر کنفرم کریں تاکہ کچن فوراً تیاری شروع کرے۔"
        )
    ),
    PREPARING(
        id = "preparing",
        stepIndex = 1,
        label = LocalizedText("Preparing", "تیار ہو رہا ہے"),
        description = LocalizedText(
            "Our chefs are frying, grilling, and saucing your order fresh.",
            "ہمارے شیف آپ کا آرڈر تازہ تیار کر رہے ہیں۔"
        )
    ),
    READY(
        id = "ready",
        stepIndex = 2,
        label = LocalizedText("Ready / Dispatch", "تیار / روانہ"),
        description = LocalizedText(
            "Hot and packed! Ready for pickup, carhop, or rider dispatch.",
            "گرم اور پیک تیار ہے! پک اپ، کار ہاپ یا رائیڈر کے لیے تیار۔"
        )
    ),
    COMPLETED(
        id = "completed",
        stepIndex = 3,
        label = LocalizedText("Completed", "مکمل"),
        description = LocalizedText(
            "Enjoy your Next-Gen Flavor! Thank you for ordering from BPR.",
            "اپنے مزیدار کھانے سے لطف اندوز ہوں! بی پی آر سے آرڈر کرنے کا شکریہ۔"
        )
    );

    companion object {
        fun fromId(id: String): OrderStatus = entries.find { it.id == id } ?: RECEIVED
    }
}
