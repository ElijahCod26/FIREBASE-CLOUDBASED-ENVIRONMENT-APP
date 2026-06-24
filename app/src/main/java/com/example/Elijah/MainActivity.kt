package com.example.Elijah

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.google.firebase.database.FirebaseDatabase

class MainActivity : AppCompatActivity() {

    private lateinit var etUID: EditText
    private lateinit var etName: EditText
    private lateinit var etEmail: EditText
    private lateinit var btnSubmit: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        etUID = findViewById(R.id.etUID)
        etName = findViewById(R.id.etName)
        etEmail = findViewById(R.id.etEmail)
        btnSubmit = findViewById(R.id.btnSubmit)

        btnSubmit.setOnClickListener {
            val sUID = etUID.text.toString().trim()
            val sName = etName.text.toString().trim()
            val sEmail = etEmail.text.toString().trim()

            if (sUID.isEmpty() || sName.isEmpty() || sEmail.isEmpty()) {
                Toast.makeText(this, "Please fill all fields", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val student = Student(sUID, sName, sEmail)
            val database = FirebaseDatabase.getInstance("https://myapplication-f8718-default-rtdb.firebaseio.com").getReference("Students")

            database.child(sUID).setValue(student).addOnCompleteListener {
                if (it.isSuccessful) {
                    Toast.makeText(this, "Student added successfully", Toast.LENGTH_SHORT).show()
                    etUID.text.clear()
                    etName.text.clear()
                    etEmail.text.clear()
                } else {
                    val errorMessage = it.exception?.message ?: "Unknown error"
                    Toast.makeText(this, "Failed to add student: $errorMessage", Toast.LENGTH_LONG).show()
                }
            }
        }
    }
}
