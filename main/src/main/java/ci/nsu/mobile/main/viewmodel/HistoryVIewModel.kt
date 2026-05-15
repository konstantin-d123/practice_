package ci.nsu.mobile.main.viewmodel

import androidx.lifecycle.ViewModel
import ci.nsu.mobile.main.data.repository.DepositRepository
import ci.nsu.mobile.main.data.database.DepositEntity
import kotlinx.coroutines.flow.MutableStateFlow


class HistoryVIewModel(private val repository: DepositRepository): ViewModel() {
    private val _deposits = MutableStateFlow<List<DepositEntity>>(emptyList())


}