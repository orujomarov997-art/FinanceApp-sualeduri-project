package com.example.financeapp

class FinanceManager {
    fun calculate(model: FinanceModel): Pair<Double, Double> {
        val totalExpenses = model.rent + model.food
        val balance = model.salary - totalExpenses

        val savingsPercent = 8.0
        val savings = (model.salary * savingsPercent) / 100

        return Pair(balance, savings)
    }
}