package com.example.roommigrationlearn.database

import android.content.Context
import androidx.room.AutoMigration
import androidx.room.Database
import androidx.room.RenameColumn
import androidx.room.Room
import androidx.room.RoomDatabase
import androidx.room.migration.AutoMigrationSpec
import androidx.room.migration.Migration
import androidx.sqlite.db.SupportSQLiteDatabase
import com.example.roommigrationlearn.dao.NoteDao
import com.example.roommigrationlearn.model.Note

@Database(
    entities = arrayOf(Note::class),
    version = 4,
    autoMigrations = [AutoMigration(1, 2), AutoMigration(
        2,
        3,
        spec = NoteDatabase.Migration3To4::class
    )]
)
abstract class NoteDatabase : RoomDatabase() {

    abstract fun getNoteDao(): NoteDao

    companion object {
        // Singleton prevents multiple instances of database opening at the
        // same time.
        @Volatile
        private var INSTANCE: NoteDatabase? = null

        fun getDatabase(context: Context): NoteDatabase {
            // if the INSTANCE is not null, then return it,
            // if it is, then create the database
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext, NoteDatabase::class.java, "word_database1"
                ).addMigrations(migration4to5).build()
                INSTANCE = instance
                // return instance
                instance
            }
        }


        val migration4to5 = object : Migration(3, 4) {
            override fun migrate(db: SupportSQLiteDatabase) {
                super.migrate(db)
                db.execSQL("create table if not exists school (name char not null primary key")
            }
        }
    }

    @RenameColumn(
        tableName = "notes_table",
        fromColumnName = "createdAt",
        toColumnName = "createdOn"
    )
    class Migration2To3 : AutoMigrationSpec

    @RenameColumn(
        tableName = "notes_table",
        fromColumnName = "createdOn",
        toColumnName = "created"
    )
    class Migration3To4 : AutoMigrationSpec

}