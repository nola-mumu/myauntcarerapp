package dApp.binance.Trading.arfu

object BankDetector {
    private val bankKeywords = mapOf(
        "cbe" to "CBE",
        "commercial bank" to "CBE",
        "bank of abyssinia" to "Bank of Abyssinia",
        "boab" to "Bank of Abyssinia",
        "dashen" to "Dashen Bank",
        "telebirr" to "Telebirr",
        "hello cash" to "HelloCash",
        "amole" to "Amole"
    )

    fun detectBank(text: String): String? {
        val lower = text.lowercase()
        return bankKeywords.entries
            .firstOrNull { lower.contains(it.key) }
            ?.value
    }
}
