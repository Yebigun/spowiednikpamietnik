package logex.pamietak.domain.repository

import kotlinx.coroutines.flow.Flow
import logex.pamietak.domain.model.PokutaModel

interface PokutaRepository {

    fun getAllPokuty(): Flow<List<PokutaModel>>
    suspend fun addPokuta(pokuta: PokutaModel)
    suspend fun updatePokuta(pokuta: PokutaModel)
    suspend fun deletePokuta(pokuta: PokutaModel)
}