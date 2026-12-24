package com.example.ui.strings

import com.example.data.model.AppLanguage

object UiStrings {
    fun tabMenu(l: AppLanguage) = if (l.isUrdu) "مینو" else "Menu"
    fun tabOrders(l: AppLanguage) = if (l.isUrdu) "آرڈرز" else "Orders"
    fun tabCart(l: AppLanguage) = if (l.isUrdu) "کارٹ" else "Cart"
    fun tabInfo(l: AppLanguage) = if (l.isUrdu) "معلومات" else "Info"

    fun searchHint(l: AppLanguage) =
        if (l.isUrdu) "برگر، پاستا، رائس، ٹینڈر تلاش کریں..." else "Search burgers, tenders, pasta, rice..."

    fun spicyFilter(l: AppLanguage) = if (l.isUrdu) "اسپائسی" else "Spicy"
    fun popularTitle(l: AppLanguage) = if (l.isUrdu) "سب سے زیادہ پسندیدہ" else "Crowd Favorites"
    fun browseCategories(l: AppLanguage) = if (l.isUrdu) "کیٹیگریز" else "Categories"
    fun allDishes(l: AppLanguage) = if (l.isUrdu) "آئٹمز" else "items"
    fun viewRecipeAndOrder(l: AppLanguage) = if (l.isUrdu) "تفصیل اور آرڈر" else "Details"
    fun currencyPrefix(l: AppLanguage) = if (l.isUrdu) "روپے " else "Rs. "
    fun formatPrice(amount: Int, l: AppLanguage) =
        if (l.isUrdu) "$amount روپے" else "Rs. $amount"

    fun openNow(l: AppLanguage) = if (l.isUrdu) "ابھی کھلا ہے" else "OPEN NOW"
    fun closedNow(l: AppLanguage) = if (l.isUrdu) "ابھی بند ہے" else "CLOSED NOW"

    fun heroBadge3Pcs(l: AppLanguage) =
        if (l.isUrdu) "ٹینڈرز: 3 پیس فی آرڈر" else "TENDERS: 3 PCS SERVING"

    fun heroSubtitle(l: AppLanguage) =
        if (l.isUrdu) "ہر ڈش کی تاریخ اور مکمل تفصیل کے ساتھ آن لائن آرڈر کریں"
        else "Recipe history, full ingredient clarity & instant online ordering"

    fun noResultsTitle(l: AppLanguage) =
        if (l.isUrdu) "کوئی ڈش نہیں ملی" else "No matching dishes"

    fun noResultsDesc(l: AppLanguage) =
        if (l.isUrdu) "دوسرا لفظ لکھیں یا فلٹر صاف کریں۔" else "Try a different keyword or clear the active filter."

    fun clearFilters(l: AppLanguage) = if (l.isUrdu) "فلٹر صاف کریں" else "Clear Filters"

    // Recipe Detail Screen
    fun tabOrderCustomize(l: AppLanguage) = if (l.isUrdu) "آرڈر و ایڈ آنز" else "Customize"
    fun tabIngredients(l: AppLanguage) = if (l.isUrdu) "کیا ہے / نہیں" else "In vs Not In"
    fun tabHistory(l: AppLanguage) = if (l.isUrdu) "ڈش کی تاریخ" else "History"

    fun chooseSize(l: AppLanguage) = if (l.isUrdu) "سائز منتخب کریں" else "Choose Size"
    fun singleSize(l: AppLanguage) = if (l.isUrdu) "سنگل پیٹی" else "Single"
    fun doubleSize(l: AppLanguage) = if (l.isUrdu) "ڈبل پیٹی" else "Double"

    fun optionalAddons(l: AppLanguage) = if (l.isUrdu) "اضافی چیزیں (Add-Ons)" else "Optional Add-Ons"
    fun specialNoteLabel(l: AppLanguage) = if (l.isUrdu) "خاص ہدایت (اختیاری)" else "Kitchen Note (Optional)"
    fun specialNoteHint(l: AppLanguage) =
        if (l.isUrdu) "مثلاً: کم مرچ، کرلی فرائز، ایکسٹرا ٹشو..." else "e.g. Less spicy, choose Curly fries, extra napkins..."

    fun addToCart(l: AppLanguage) = if (l.isUrdu) "کارٹ میں شامل کریں" else "Add to Cart"
    fun addedToCart(l: AppLanguage) = if (l.isUrdu) "کارٹ میں شامل کر دیا گیا!" else "Added to cart!"

    fun whatsInsideHeading(l: AppLanguage) =
        if (l.isUrdu) "یہ چیزیں اس میں موجود ہیں" else "WHAT IS INCLUDED"

    fun whatsNotInsideHeading(l: AppLanguage) =
        if (l.isUrdu) "یہ چیزیں اس میں نہیں ہیں" else "WHAT IS NOT INCLUDED"

    fun prepHeading(l: AppLanguage) =
        if (l.isUrdu) "ذائقہ اور تیاری کا طریقہ" else "TASTE & PREPARATION"

    fun historyOriginLabel(l: AppLanguage) = if (l.isUrdu) "ابتدا / علاقہ" else "Origin"
    fun historyEraLabel(l: AppLanguage) = if (l.isUrdu) "دور / سال" else "Era"
    fun historyStoryTitle(l: AppLanguage) =
        if (l.isUrdu) "اس ریسپی کی تاریخ" else "Culinary Origin Story"

    fun historyBprTwistTitle(l: AppLanguage) =
        if (l.isUrdu) "بی پی آر کا خاص انداز" else "The BPR Signature Twist"

    fun prepMins(mins: Int, l: AppLanguage) =
        if (l.isUrdu) "$mins منٹ" else "$mins min"

    fun spiceLabel(level: Int, l: AppLanguage): String = when {
        level <= 0 -> if (l.isUrdu) "بغیر مرچ" else "Not Spicy"
        level == 1 -> if (l.isUrdu) "ہلکا مصالحہ" else "Mild"
        level == 2 -> if (l.isUrdu) "درمیانہ اسپائسی" else "Medium"
        level == 3 -> if (l.isUrdu) "اسپائسی" else "Spicy"
        else -> if (l.isUrdu) "انتہائی تیز مرچ" else "Hot"
    }

    // Cart & Checkout
    fun yourCart(l: AppLanguage) = if (l.isUrdu) "آپ کا کارٹ" else "Your Order Cart"
    fun emptyCartTitle(l: AppLanguage) =
        if (l.isUrdu) "آپ کا کارٹ خالی ہے" else "Your cart is empty"

    fun emptyCartDesc(l: AppLanguage) =
        if (l.isUrdu) "مینو سے اپنی پسندیدہ ڈش منتخب کریں، تاریخ پڑھیں اور آرڈر شامل کریں۔"
        else "Explore BPR's menu, read each recipe's story, and add your favorites."

    fun browseMenuBtn(l: AppLanguage) = if (l.isUrdu) "مینو دیکھیں" else "Browse Menu"
    fun clearCartBtn(l: AppLanguage) = if (l.isUrdu) "خالی کریں" else "Clear"

    fun orderTypeTitle(l: AppLanguage) = if (l.isUrdu) "آرڈر کی قسم" else "Order Method"
    fun customerDetailsTitle(l: AppLanguage) = if (l.isUrdu) "آپ کی تفصیلات" else "Customer Details"
    fun nameLabel(l: AppLanguage) = if (l.isUrdu) "مکمل نام *" else "Full Name *"
    fun phoneLabel(l: AppLanguage) = if (l.isUrdu) "فون نمبر (03xx) *" else "Phone Number (03xx) *"
    fun addressLabel(l: AppLanguage) = if (l.isUrdu) "ڈیلیوری پتہ *" else "Delivery Address *"
    fun carInfoLabel(l: AppLanguage) = if (l.isUrdu) "گاڑی کی تفصیل / نمبر پلیٹ *" else "Car Model, Color & Plate *"
    fun pickupNoteLabel(l: AppLanguage) = if (l.isUrdu) "پک اپ وقت (مثلاً 20 منٹ بعد)" else "Pickup Time (e.g. In 20 mins)"
    fun extraOrderNoteLabel(l: AppLanguage) = if (l.isUrdu) "مزید ہدایت (اختیاری)" else "Order Instructions (Optional)"

    fun paymentMethodLabel(l: AppLanguage) =
        if (l.isUrdu) "ادائیگی کا طریقہ" else "Payment Method"

    fun codValue(l: AppLanguage) =
        if (l.isUrdu) "کیش آن ڈیلیوری / کاؤنٹر پر ادائیگی" else "Cash on Delivery / Pay at Counter"

    fun subtotalLabel(l: AppLanguage) = if (l.isUrdu) "ذیلی کل (Subtotal)" else "Subtotal"
    fun deliveryFeeLabel(l: AppLanguage) = if (l.isUrdu) "ڈیلیوری چارجز" else "Delivery Fee"
    fun freeLabel(l: AppLanguage) = if (l.isUrdu) "فری" else "FREE"
    fun totalLabel(l: AppLanguage) = if (l.isUrdu) "کل رقم" else "Total Amount"
    fun placeOrderBtn(l: AppLanguage) = if (l.isUrdu) "آن لائن آرڈر بک کریں" else "Place Order Now"

    fun validationName(l: AppLanguage) = if (l.isUrdu) "براہ کرم اپنا نام لکھیں" else "Please enter your name"
    fun validationPhone(l: AppLanguage) = if (l.isUrdu) "درست فون نمبر درج کریں" else "Please enter a valid phone number"
    fun validationAddress(l: AppLanguage) = if (l.isUrdu) "براہ کرم مکمل پتہ لکھیں" else "Please enter delivery address"
    fun validationCar(l: AppLanguage) = if (l.isUrdu) "براہ کرم گاڑی کی تفصیل لکھیں" else "Please enter car details for Carhop"

    // Orders Screen
    fun ordersTitle(l: AppLanguage) = if (l.isUrdu) "آرڈر ٹریکر اور ہسٹری" else "Orders & Tracking"
    fun emptyOrdersTitle(l: AppLanguage) = if (l.isUrdu) "ابھی تک کوئی آرڈر نہیں" else "No orders placed yet"
    fun emptyOrdersDesc(l: AppLanguage) =
        if (l.isUrdu) "جب آپ آرڈر کریں گے تو لائیو اسٹیٹس اور رسید یہاں محفوظ ہوگی۔"
        else "Your placed orders, WhatsApp receipts, and tracking status will appear here."

    fun orderSuccessBanner(l: AppLanguage) =
        if (l.isUrdu) "آرڈر محفوظ ہو گیا! اب واٹس ایپ یا کال سے کنفرم کریں۔"
        else "Order saved! Send on WhatsApp or call to confirm with kitchen."

    fun sendWhatsAppBtn(l: AppLanguage) =
        if (l.isUrdu) "واٹس ایپ پر بھیجیں" else "Send on WhatsApp"

    fun callBprBtn(l: AppLanguage) =
        if (l.isUrdu) "کال کریں" else "Call BPR"

    fun reorderBtn(l: AppLanguage) = if (l.isUrdu) "دوبارہ آرڈر" else "Reorder"
    fun advanceStatusBtn(l: AppLanguage) = if (l.isUrdu) "اگلا مرحلہ" else "Next Stage"
    fun deleteOrderBtn(l: AppLanguage) = if (l.isUrdu) "حذف کریں" else "Delete"
    fun orderSummaryTitle(l: AppLanguage) = if (l.isUrdu) "آرڈر کی اشیاء" else "Order Items"
    fun orderReceiptBtn(l: AppLanguage) = if (l.isUrdu) "رسید دیکھیں" else "Track / Receipt"

    // Store Info
    fun infoTitle(l: AppLanguage) = if (l.isUrdu) "بی پی آر معلومات" else "About BPR"
    fun openingHoursTitle(l: AppLanguage) = if (l.isUrdu) "اوقاتِ کار" else "Opening Hours"
    fun locationTitle(l: AppLanguage) = if (l.isUrdu) "ہمارا پتہ" else "Location"
    fun openMapsBtn(l: AppLanguage) = if (l.isUrdu) "میپ پر دیکھیں" else "Open in Maps"
    fun copyAddressBtn(l: AppLanguage) = if (l.isUrdu) "پتہ کاپی کریں" else "Copy Address"
    fun addressCopied(l: AppLanguage) = if (l.isUrdu) "پتہ کاپی ہو گیا" else "Address copied!"
    fun menuUpdateTitle(l: AppLanguage) =
        if (l.isUrdu) "ٹینڈرز اور شفاف مینو نوٹ" else "3-Pcs Tenders & Transparency Note"

    fun servicesTitle(l: AppLanguage) = if (l.isUrdu) "ہماری سروسز" else "Available Services"
    fun socialTitle(l: AppLanguage) = if (l.isUrdu) "سوشل میڈیا" else "Follow BPR"
    fun viewCartStrip(count: Int, l: AppLanguage) =
        if (l.isUrdu) "کارٹ دیکھیں ($count آئٹمز)" else "View Cart ($count)"

    fun backDesc(l: AppLanguage) = if (l.isUrdu) "واپس جائیں" else "Go back"
}
