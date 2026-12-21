package com.example.lab12

import android.app.Activity
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast

class SetTaskActivity : Activity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_set_task)

        val editA = findViewById<EditText>(R.id.editA)
        val editB = findViewById<EditText>(R.id.editB)
        val btnCheck = findViewById<Button>(R.id.btnCheck)
        val textResult = findViewById<TextView>(R.id.textResult)

        btnCheck.setOnClickListener {
            try {
                val a = razobrat(editA.text.toString())
                val b = razobrat(editB.text.toString())

                if (a.isEmpty() || b.isEmpty()) {
                    Toast.makeText(this, "Множества не должны быть пустыми", Toast.LENGTH_SHORT).show()
                    return@setOnClickListener
                }

                textResult.text = superset(a, b)
            } catch (e: Exception) {
                Toast.makeText(this, "Вводи числа через запятую", Toast.LENGTH_SHORT).show()
            }
        }
    }

    private fun razobrat(s: String): Set<Int> {
        return s.split(",", " ")
            .filter { it.isNotBlank() }
            .map { it.toInt() }
            .toSet()
    }

    private fun superset(a: Set<Int>, b: Set<Int>): String {
        return when {
            a == b -> "Множества равны"
            a.containsAll(b) -> "Объект $a является чистым супермножеством"
            b.containsAll(a) -> "Объект $b является чистым супермножеством"
            else -> "Супермножество не обнаружено"
        }
    }
}
