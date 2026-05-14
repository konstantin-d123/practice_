package ci.nsu.mobile.main.data.database

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import kotlinx.coroutines.flow.Flow


@Dao
interface DepositDao {
    @Query("select * from deposits order by date desc")
    fun getAll(): Flow<List<DepositEntity>>

    @Insert
    suspend fun insert(deposit: DepositEntity)
}