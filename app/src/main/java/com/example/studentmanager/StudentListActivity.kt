package com.example.studentmanager

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.DividerItemDecoration
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class StudentListActivity : AppCompatActivity(), StudentAdapter.StudentActions {

    private lateinit var db: StudentDbHelper
    private lateinit var recycler: RecyclerView
    private lateinit var adapter: StudentAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_student_list)

        db = StudentDbHelper(this)
        recycler = findViewById(R.id.recyclerStudents)

        adapter = StudentAdapter(mutableListOf(), this)
        recycler.layoutManager = LinearLayoutManager(this)
        recycler.adapter = adapter
        recycler.addItemDecoration(DividerItemDecoration(this, DividerItemDecoration.VERTICAL))
    }

    override fun onResume() {
        super.onResume()
        adapter.updateData(db.getAllStudents())
    }

    override fun onEdit(student: Student) {
        val intent = Intent(this, AddEditStudentActivity::class.java).apply {
            putExtra("id", student.id)
            putExtra("name", student.name)
            putExtra("email", student.email)
            putExtra("course", student.course)
        }
        startActivity(intent)
    }

    override fun onDelete(student: Student) {
        val rows = db.deleteStudent(student.id)
        if (rows > 0) {
            Toast.makeText(this, "Deleted", Toast.LENGTH_SHORT).show()
            adapter.updateData(db.getAllStudents())
        } else {
            Toast.makeText(this, "Delete failed", Toast.LENGTH_SHORT).show()
        }
    }
}
