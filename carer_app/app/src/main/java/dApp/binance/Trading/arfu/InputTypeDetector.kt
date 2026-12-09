package dApp.binance.Trading.arfu

object InputTypeDetector {
    private val pinKeywords = listOf(
        "pin", "password", "secret code", "enter pin", "enter your pin",
        "pin code", "enter your pin code", "authenticate", "verify pin"
    )

    private val amountKeywords = listOf(
        "amount", "enter amount", "enter the amount", "how much", "transfer amount",
        "birr", "etb", "enter value", "enter sum"
    )

    fun detectInputType(text: String): String {
        val lower = text.lowercase()

        if (pinKeywords.any { lower.contains(it) }) {
            return "pin_capture"
        }

        if (amountKeywords.any { lower.contains(it) }) {
            return "amount_capture"
        }

        return "ussd_response"
    }
}
