package ci.nsu.mobile.main.viewmodel

import androidx.lifecycle.ViewModel
import ci.nsu.mobile.main.utils.Calculator

class SecondStepVIewModel: ViewModel() {
    var periodMonths: Int = 0
    var interestRate: Double = 0.0
    var monthlyToUp: String = ""

    fun calculateRate(){
        interestRate = Calculator.getInterestRate(periodMonths)
    }

    fun getMonthlyToUpValue(): Double? {
        if(monthlyToUp.isEmpty()){
            return  null
        }
        return monthlyToUp.toDoubleOrNull()
    }
}