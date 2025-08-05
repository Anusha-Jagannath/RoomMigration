package com.example.roommigrationlearn.dao

import androidx.lifecycle.LiveData
import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.example.roommigrationlearn.model.Note
import com.example.roommigrationlearn.model.School

@Dao
interface NoteDao {

    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun insert(note: Note)


    @Delete
    suspend fun delete(note: Note)


    @Query("select * from notes_table order by id asc")
    suspend fun getAllNotes(): List<Note>


    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun insertSchool(school: School)


    @Delete
    suspend fun deleteSchool(school: School)


    @Query("select * from school order by id asc")
    suspend fun getAllSchool(): List<School>
}