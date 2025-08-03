package com.example.inchestocentimeter

import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat


class MainActivity : AppCompatActivity() {
    private lateinit var button: Button
    private lateinit var plainTextView: TextView
    private lateinit var editText: EditText
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        button = findViewById(R.id.button)
        plainTextView = findViewById(R.id.textView)
        editText = findViewById(R.id.editText)
        button.text = getString(R.string.button)
        button.setOnClickListener{
            if(!editText.text.toString().isBlank()){
                var input = editText.text.toString().toDouble() * 2.54
                plainTextView.visibility = View.VISIBLE
                plainTextView.text = input.toString()
            }else{
                plainTextView.visibility = View.VISIBLE
                plainTextView.text = getString(R.string.edit_text)
            }
        }
    }
}