package ci.nsu.mobile.main.viewmodel

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow

class FirstStepVIewModel: ViewModel() {
    private val _initialAmount = MutableStateFlow("")
    val initialAmount: StateFlow<String> = _initialAmount

    private val _periodMonths = MutableStateFlow("")
    val periodMonths: StateFlow<String> = _periodMonths

    private val _error = MutableStateFlow<String?>(null)
    val error: StateFlow<String?> = _error


    fun updateInialAmount(value: String){
        _initialAmount.value = value
        validate()
    }

    fun updatePeriodMonths(value: String){
        _periodMonths.value = value
        validate()
    }

    private fun validate(){
        if(_initialAmount.value.isEmpty() || _periodMonths.value.isEmpty()){
            _error.value = "Заполните все поля"
            return
        }
        val amount = _initialAmount.value.toDoubleOrNull()
        val months = _periodMonths.value.toIntOrNull()

        if(amount == null || amount <= 0){
            _error.value = "Неверная сумма"
        }else if(months == null || months <= 0){
            _error.value = "Неверный срок"
        }else{
            _error.value = null
        }
    }


    fun isValid(): Boolean{
        validate()
        return _error.value == null
    }


    fun getData(): Pair<Double, Int>?{
        if(isValid()){
            return Pair(_initialAmount.value.toDouble(), _periodMonths.value.toInt())
        }else{
            return null
        }
    }
}