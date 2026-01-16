package com.example.studentmanager

import android.os.Bundle
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.button.MaterialButton

class AddEditStudentActivity : AppCompatActivity() {

    private lateinit var db: StudentDbHelper
    private var editingId: Long? = null

    private lateinit var etName: EditText
    private lateinit var etEmail: EditText
    private lateinit var etCourse: EditText
    private lateinit var btnSave: MaterialButton
    private lateinit var btnCancel: MaterialButton

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_add_edit_student)

        db = StudentDbHelper(this)

        etName = findViewById(R.id.cityInput)       // reuse ID as requested? No—use explicit IDs.
        etEmail = findViewById(R.id.etEmail)
        etCourse = findViewById(R.id.etCourse)
        btnSave = findViewById(R.id.getWeatherBtn)
        btnCancel = findViewById(R.id.btnCancel)

        // If opened for edit, we expect extras
        editingId = intent.getLongExtra("id", -1L).takeIf { it > 0 }
        val name = intent.getStringExtra("name")
        val email = intent.getStringExtra("email")
        val course = intent.getStringExtra("course")

        if (editingId != null) {
            etName.setText(name ?: "")
            etEmail.setText(email ?: "")
            etCourse.setText(course ?: "")
            btnSave.text = "Update"
        } else {
            btnSave.text = "Save"
        }

        btnSave.setOnClickListener {
            val n = etName.text.toString().trim()
            val e = etEmail.text.toString().trim()
            val c = etCourse.text.toString().trim()

            if (n.isEmpty() || e.isEmpty() || c.isEmpty()) {
                Toast.makeText(this, "Please fill all fields", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            if (editingId != null) {
                val rows = db.updateStudent(Student(editingId!!, n, e, c))
                if (rows > 0) {
                    Toast.makeText(this, "Student updated", Toast.LENGTH_SHORT).show()
                    finish()
                } else {
                    Toast.makeText(this, "Update failed", Toast.LENGTH_SHORT).show()
                }
            } else {
                val id = db.addStudent(Student(name = n, email = e, course = c))
                if (id > 0) {
                    Toast.makeText(this, "Student added", Toast.LENGTH_SHORT).show()
                    finish()
                } else {
                    Toast.makeText(this, "Add failed", Toast.LENGTH_SHORT).show()
                }
            }
        }

        btnCancel.setOnClickListener {
            finish()
        }
    }
}
