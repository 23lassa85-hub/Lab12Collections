package com.example.lab12

import android.app.Activity
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast

class ListTaskActivity : Activity() {

    private val spisok = mutableListOf(4, 8, 15, 16, 23, 42)

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_list_task)

        val textSpisok = findViewById<TextView>(R.id.textSpisok)
        val editK = findViewById<EditText>(R.id.editK)
        val editC = findViewById<EditText>(R.id.editC)
        val btnRun = findViewById<Button>(R.id.btnRun)
        val textResult = findViewById<TextView>(R.id.textResult)

        pokazatSpisok(textSpisok)

        btnRun.setOnClickListener {
            val k = editK.text.toString().toIntOrNull()
            val c = editC.text.toString().toIntOrNull()

            if (k == null || c == null) {
                Toast.makeText(this, "Введи числа k и C", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            if (k < 0 || k > spisok.size - 1) {
                Toast.makeText(this, "k должно быть от 0 до ${spisok.size - 1}", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            spisok.add(0)

            for (i in spisok.size - 1 downTo k + 1) {
                spisok[i] = spisok[i - 1]
            }
            spisok[k] = c

            textResult.text = "Вставили $c на позицию с индексом $k, остальные сдвинулись вправо"
            pokazatSpisok(textSpisok)
        }
    }

    private fun pokazatSpisok(textSpisok: TextView) {
        textSpisok.text = "Список: " + spisok.joinToString(", ")
    }
}
