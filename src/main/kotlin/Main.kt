package ru.netology

fun main() {
    // Примеры использования
    println("Commission for 1000 rubles on Visa: ${calculatePrice(1000, 1, 0, "Visa")} rubles")
    println("Commission for 500 rubles on Mastercard: ${calculatePrice(500, 1, 0, "Mastercard")} rubles")
    println("Commission for 100 rubles on Maestro: ${calculatePrice(100, 1, 0, "Maestro")} rubles")
    println("Commission for 300 rubles on Mir: ${calculatePrice(300, 1, 0, "Мир")} rubles")
    println("Commission for 100000 rubles on Visa: ${calculatePrice(100000, 1, 50000, "Visa")} rubles")
}

fun calculatePrice(
    amount: Int,
    monthTransferCount: Int,
    monthTransferAmount: Int,
    cardType: String
): Int {

    return when (cardType) {

        "Visa", "Мир" -> {
            val commissionAmount = (amount * 0.0075).toInt()
            if (commissionAmount < 35) 35 else commissionAmount
        }

        "Mastercard", "Maestro" -> {
            if (monthTransferAmount in 300..75_000 && monthTransferCount <= 5) {
                0
            } else {
                (amount * 0.006 + 20).toInt()
            }
        }

        else -> 0
    }
}