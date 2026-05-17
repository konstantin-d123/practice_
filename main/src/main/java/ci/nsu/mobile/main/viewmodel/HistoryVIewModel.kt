package ci.nsu.mobile.main.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import ci.nsu.mobile.main.data.repository.DepositRepository
import ci.nsu.mobile.main.data.database.DepositEntity
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch


class HistoryVIewModel(private val repository: DepositRepository): ViewModel() {
    private val _deposits = MutableStateFlow<List<DepositEntity>>(emptyList())
    val deposits: StateFlow<List<DepositEntity>> = _deposits

    init {
        viewModelScope.launch {
            repository.getAllDeposits().collect {
                list ->
                _deposits.value = list
            }
        }
    }


}