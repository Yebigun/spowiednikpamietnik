package logex.pamietak.data.repository

import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import logex.pamietak.data.local.dao.PokutaDao
import logex.pamietak.data.local.entity.PokutaEntity
import logex.pamietak.domain.model.PokutaModel
import logex.pamietak.domain.repository.PokutaRepository

class PokutaRepositoryImpl(
    private val dao: PokutaDao
): PokutaRepository{
    override fun getAllPokuty(): Flow<List<PokutaModel>> {
        return dao.getAllPokuty().map { entities ->
            entities.map { it.toDomain() }
        }
    }

    override suspend fun addPokuta(pokuta: PokutaModel) {
        dao.insert(pokuta.toEntity())
    }

    override suspend fun updatePokuta(pokuta: PokutaModel) {
        dao.update(pokuta.toEntity())
    }

    override suspend fun deletePokuta(pokuta: PokutaModel) {
        dao.delete(pokuta.toEntity())
    }

    private fun PokutaEntity.toDomain() = PokutaModel(
        id = id,
        date = date,
        pokuta = pokuta,
        czyOdpokutowane = czyOdpokutowane
    )

    private fun PokutaModel.toEntity() = PokutaEntity(
        id = id,
        date = date,
        pokuta = pokuta,
        czyOdpokutowane = czyOdpokutowane
    )

}