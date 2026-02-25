package com.example.basiccalculator

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val value1 = findViewById<EditText>(R.id.value1)
        val value2 = findViewById<EditText>(R.id.value2)
        val result = findViewById<TextView>(R.id.result)

        val btnAdd = findViewById<Button>(R.id.btnAdd)
        val btnSub = findViewById<Button>(R.id.btnSub)
        val btnMul = findViewById<Button>(R.id.btnMul)
        val btnDiv = findViewById<Button>(R.id.btnDiv)
        val btnMod = findViewById<Button>(R.id.btnMod)

        fun calculate(operator: String) {

            if (value1.text.isEmpty() || value2.text.isEmpty()) {
                Toast.makeText(this, "Enter both values", Toast.LENGTH_SHORT).show()
                return
            }

            val num1 = value1.text.toString().toDouble()
            val num2 = value2.text.toString().toDouble()
            var res = 0.0

            when (operator) {
                "+" -> res = num1 + num2
                "-" -> res = num1 - num2
                "*" -> res = num1 * num2
                "/" -> {
                    if (num2 == 0.0) {
                        Toast.makeText(this, "Cannot divide by zero", Toast.LENGTH_SHORT).show()
                        return
                    }
                    res = num1 / num2
                }
                "%" -> res = num1 % num2
            }

            result.text = "Result: $res"
        }

        btnAdd.setOnClickListener { calculate("+") }
        btnSub.setOnClickListener { calculate("-") }
        btnMul.setOnClickListener { calculate("*") }
        btnDiv.setOnClickListener { calculate("/") }
        btnMod.setOnClickListener { calculate("%") }
    }
}