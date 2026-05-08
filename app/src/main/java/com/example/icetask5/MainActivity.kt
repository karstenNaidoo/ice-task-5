package com.example.icetask5

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class MainActivity : AppCompatActivity() {

    private lateinit var adapter: StudentAdapter
    private val studentList = ArrayList<Student>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val nameInput = findViewById<EditText>(R.id.editTextName)
        val numberInput = findViewById<EditText>(R.id.editTextStudentNumber)
        val courseInput = findViewById<EditText>(R.id.editTextCourse)

        val addButton = findViewById<Button>(R.id.buttonAdd)

        val recyclerView = findViewById<RecyclerView>(R.id.recyclerView)

        adapter = StudentAdapter(studentList)

        recyclerView.layoutManager = LinearLayoutManager(this)
        recyclerView.adapter = adapter

        addButton.setOnClickListener {
            val name = nameInput.text.toString()
            val number = numberInput.text.toString()
            val course = courseInput.text.toString()

            if (name.isNotEmpty() && number.isNotEmpty() && course.isNotEmpty()) {
                val student = Student(name, number, course)
                studentList.add(student)
                adapter.notifyDataSetChanged()

                nameInput.text.clear()
                numberInput.text.clear()
                courseInput.text.clear()
            }
        }
    }
}
