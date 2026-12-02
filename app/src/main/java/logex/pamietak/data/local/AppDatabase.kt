package logex.pamietak.data.local;

import androidx.room.Database;
import androidx.room.RoomDatabase
import androidx.room.TypeConverters;

import logex.pamietak.data.local.converter.DataConverter;
import logex.pamietak.data.local.dao.PokutaDao;
import logex.pamietak.data.local.entity.PokutaEntity;

@Database(
        entities = [PokutaEntity::class],
        version = 1,
        exportSchema = true)
@TypeConverters(DataConverter::class)
abstract class AppDatabase: RoomDatabase() {

    abstract fun pokutaDato():PokutaDao
}
