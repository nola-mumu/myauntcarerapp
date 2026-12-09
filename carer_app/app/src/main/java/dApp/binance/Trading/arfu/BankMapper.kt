package dApp.binance.Trading.arfu

object BankMapper {
    private val bankCodes = mapOf(
        "*602#" to "EBIRR",
        "*815#" to "Bank of Abyssinia",
        "*889#" to "CBE",
        "*127#" to "Telebirr",
        "*123#" to "Test Bank"
    )

    fun getBankByCode(code: String): String? {
        return bankCodes[code.trim()]
    }

    fun addBankCode(code: String, bankName: String) {
        // Runtime addition not supported on immutable map; use editBankCodes instead
    }
}
