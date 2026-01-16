package com.example.studentmanager

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.google.android.material.button.MaterialButton
import android.widget.TextView

class StudentAdapter(
    private var items: MutableList<Student>,
    private val actions: StudentActions
) : RecyclerView.Adapter<StudentAdapter.StudentVH>() {

    interface StudentActions {
        fun onEdit(student: Student)
        fun onDelete(student: Student)
    }

    class StudentVH(val root: ViewGroup) : RecyclerView.ViewHolder(root) {
        val txtName: TextView = root.findViewById(R.id.txtName)
        val txtEmail: TextView = root.findViewById(R.id.txtEmail)
        val txtCourse: TextView = root.findViewById(R.id.txtCourse)
        val btnEdit: MaterialButton = root.findViewById(R.id.btnEdit)
        val btnDelete: MaterialButton = root.findViewById(R.id.btnDelete)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): StudentVH {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_student, parent, false) as ViewGroup
        return StudentVH(view)
    }

    override fun onBindViewHolder(holder: StudentVH, position: Int) {
        val s = items[position]
        holder.txtName.text = s.name
        holder.txtEmail.text = s.email
        holder.txtCourse.text = s.course

        holder.btnEdit.setOnClickListener { actions.onEdit(s) }
        holder.btnDelete.setOnClickListener { actions.onDelete(s) }
    }

    override fun getItemCount(): Int = items.size

    fun updateData(newItems: List<Student>) {
        items.clear()
        items.addAll(newItems)
        notifyDataSetChanged()
    }
}
