package ci.nsu.mobile.main.data.repository

import android.content.Context
import ci.nsu.mobile.main.data.database.AppDatabase
import ci.nsu.mobile.main.data.database.DepositEntity
import kotlinx.coroutines.flow.Flow

class DepositRepository(context: Context) {
    private val dao = AppDatabase.getInstance(context).depositDao()

    fun getAllDeposits(): Flow<List<DepositEntity>> = dao.getAll()

    suspend fun saveDeposit(deposit: DepositEntity){
        dao.insert(deposit)
    }
}