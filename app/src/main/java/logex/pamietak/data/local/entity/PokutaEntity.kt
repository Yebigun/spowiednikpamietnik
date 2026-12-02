package logex.pamietak.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey
import java.time.LocalDate

@Entity
data class PokutaEntity (
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val date: LocalDate,
    val pokuta: String,
    val czyOdpokutowane: Boolean = false
)