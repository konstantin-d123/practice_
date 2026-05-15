package ci.nsu.mobile.main.viewmodel

import androidx.lifecycle.ViewModel
import ci.nsu.mobile.main.utils.Calculator

class ResultVIewModel: ViewModel() {
    var initialAmount: Double = 0.0
    var periodMonths: Int = 0
    var interestRate: Double = 0.0
    var mountlyToUp: Double? = null
    var finalAmount: Double = 0.0
    var interestEarned: Double = 0.0


    fun calculate(){
        val result = Calculator.calculate(initialAmount, periodMonths, interestRate, mountlyToUp)
        finalAmount = result.first
        interestEarned = result.second
    }
}