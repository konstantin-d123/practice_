package ci.nsu.mobile.main.utils

object Calculator {
    fun getInterestRate(months: Int): Double{
        return when{
            months < 6 -> 15.0
            months < 12 -> 10.0
            else -> 5.0
        }
    }

    fun calculate(initial: Double, months: Int, rate: Double, MonthlyToUp: Double?): Pair<Double, Double>{
        var amount = initial
        val monthlyRate = rate / 100 / 12
        repeat(months){
            amount += amount * monthlyRate
            MonthlyToUp?.let { amount += it }
        }

        val totalToUp = (MonthlyToUp?:0.0) * months
        val interest = amount - initial - totalToUp
        return Pair(amount, interest)
    }

}