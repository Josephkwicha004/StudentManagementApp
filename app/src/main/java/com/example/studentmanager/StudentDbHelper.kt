package com.example.studentmanager

import android.content.ContentValues
import android.content.Context
import android.database.Cursor
import android.database.sqlite.SQLiteDatabase
import android.database.sqlite.SQLiteOpenHelper

class StudentDbHelper(context: Context) :
    SQLiteOpenHelper(context, DATABASE_NAME, null, DATABASE_VERSION) {

    companion object {
        const val DATABASE_NAME = "students.db"
        const val DATABASE_VERSION = 1
        const val TABLE_STUDENTS = "students"
        const val COL_ID = "id"
        const val COL_NAME = "name"
        const val COL_EMAIL = "email"
        const val COL_COURSE = "course"
    }

    override fun onCreate(db: SQLiteDatabase) {
        val createTable = """
            CREATE TABLE $TABLE_STUDENTS (
                $COL_ID INTEGER PRIMARY KEY AUTOINCREMENT,
                $COL_NAME TEXT NOT NULL,
                $COL_EMAIL TEXT NOT NULL UNIQUE,
                $COL_COURSE TEXT NOT NULL
            )
        """.trimIndent()
        db.execSQL(createTable)
    }

    override fun onUpgrade(db: SQLiteDatabase, oldVersion: Int, newVersion: Int) {
        db.execSQL("DROP TABLE IF EXISTS $TABLE_STUDENTS")
        onCreate(db)
    }

    fun addStudent(student: Student): Long {
        val db = writableDatabase
        val values = ContentValues().apply {
            put(COL_NAME, student.name)
            put(COL_EMAIL, student.email)
            put(COL_COURSE, student.course)
        }
        return db.insert(TABLE_STUDENTS, null, values)
    }

    fun getAllStudents(): List<Student> {
        val list = mutableListOf<Student>()
        val db = readableDatabase
        val cursor: Cursor = db.query(
            TABLE_STUDENTS, null,
            null, null, null, null, "$COL_ID DESC"
        )

        cursor.use {
            while (it.moveToNext()) {
                val id = it.getLong(it.getColumnIndexOrThrow(COL_ID))
                val name = it.getString(it.getColumnIndexOrThrow(COL_NAME))
                val email = it.getString(it.getColumnIndexOrThrow(COL_EMAIL))
                val course = it.getString(it.getColumnIndexOrThrow(COL_COURSE))
                list.add(Student(id, name, email, course))
            }
        }
        return list
    }

    fun updateStudent(student: Student): Int {
        val db = writableDatabase
        val values = ContentValues().apply {
            put(COL_NAME, student.name)
            put(COL_EMAIL, student.email)
            put(COL_COURSE, student.course)
        }
        return db.update(
            TABLE_STUDENTS,
            values,
            "$COL_ID=?",
            arrayOf(student.id.toString())
        )
    }

    fun deleteStudent(id: Long): Int {
        val db = writableDatabase
        return db.delete(TABLE_STUDENTS, "$COL_ID=?", arrayOf(id.toString()))
    }
}
