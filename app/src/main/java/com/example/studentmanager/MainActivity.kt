package com.example.studentmanager

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.button.MaterialButton

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val btnAdd = findViewById<MaterialButton>(R.id.btnAddStudent)
        val btnView = findViewById<MaterialButton>(R.id.btnViewStudents)

        btnAdd.setOnClickListener {
            startActivity(Intent(this, AddEditStudentActivity::class.java))
        }

        btnView.setOnClickListener {
            startActivity(Intent(this, StudentListActivity::class.java))
        }
    }
}
