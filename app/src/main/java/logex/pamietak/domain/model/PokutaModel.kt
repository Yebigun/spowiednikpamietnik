package logex.pamietak.domain.model

import java.time.LocalDate

data class PokutaModel(
    val id: Int = 0,
    val date: LocalDate,
    val pokuta: String,
    val czyOdpokutowane: Boolean = false
    )