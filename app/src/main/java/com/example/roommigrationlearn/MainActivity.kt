package com.example.roommigrationlearn

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.lifecycle.lifecycleScope
import com.example.roommigrationlearn.database.NoteDatabase
import com.example.roommigrationlearn.model.Note
import com.example.roommigrationlearn.model.School
import kotlinx.coroutines.launch

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        val dao = NoteDatabase.getDatabase(this).getNoteDao()

        lifecycleScope.launch {
            val list = dao.getAllSchool()
            println("anusha" + list)
        }
        /* lifecycleScope.launch {
             for (i in 1..10) {
                 val note = Note(name = "test$i@test")
                 dao.insert(note)
             }
         }*/


        lifecycleScope.launch {
            for (i in 1..10) {
                val note = School(id = i, name = "test$i@test")
                dao.insertSchool(note)
            }
        }


        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }
}