package ci.nsu.mobile.main.data.database

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "deposits")
data class DepositEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,
    val inialAmount: Double,
    val periodMouths: Int,
    val interestRate: Double,
    val monthlyToUp: Double?,
    val finalAmount: Double,
    val interestEarned: Double,
    val date: Long = System.currentTimeMillis()
)