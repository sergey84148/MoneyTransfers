package ru.netology
import java.util.Scanner

fun main() {
    print("Введите сумму перевода: ")
    val scanner = Scanner(System.`in`)
    val amount = scanner.nextDouble()
    val commission = calculateCommission(amount)
    println("Размер комиссии: ${String.format("%.2f", commission)} руб.")
}

private fun calculateCommission(amount: Double): Double {
    return maxOf(amount * 0.0075, 35.0)
}