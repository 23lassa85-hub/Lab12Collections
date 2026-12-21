package com.example.lab12

import android.app.Activity
import android.os.Bundle
import android.widget.Button
import android.widget.TextView

data class Kot(val klichka: String, val vozrast: Int, val imya: String, val familiya: String)

class MapTaskActivity : Activity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_map_task)

        val textResult = findViewById<TextView>(R.id.textResult)
        val btnMax = findViewById<Button>(R.id.btnMax)
        val textMax = findViewById<TextView>(R.id.textMax)

        val koty = listOf(
            Kot("Мурка", 3, "Иван", "Петров"),
            Kot("Барсик", 5, "Анна", "Сидорова"),
            Kot("Рыжик", 2, "Иван", "Петров"),
            Kot("Снежок", 7, "Олег", "Кузнецов"),
            Kot("Васька", 4, "Анна", "Сидорова"),
            Kot("Пушок", 1, "Олег", "Кузнецов"),
            Kot("Луна", 6, "Иван", "Петров")
        )

        val poVladeltsam = mutableMapOf<String, MutableList<Kot>>()

        for (kot in koty) {
            val vlad = kot.imya + " " + kot.familiya
            if (!poVladeltsam.containsKey(vlad)) {
                poVladeltsam[vlad] = mutableListOf()
            }
            poVladeltsam[vlad]!!.add(kot)
        }

        var tekst = "Пациенты клиники по владельцам:\n\n"
        for ((vlad, spisokKotov) in poVladeltsam) {
            tekst += vlad + " — котов: " + spisokKotov.size + "\n"
            for (kot in spisokKotov) {
                tekst += "   " + kot.klichka + ", возраст " + kot.vozrast + "\n"
            }
            tekst += "\n"
        }
        textResult.text = tekst

        btnMax.setOnClickListener {
            var maxVlad = ""
            var maxKolvo = 0
            for ((vlad, spisokKotov) in poVladeltsam) {
                if (spisokKotov.size > maxKolvo) {
                    maxKolvo = spisokKotov.size
                    maxVlad = vlad
                }
            }
            textMax.text = "Больше всего котов у $maxVlad — $maxKolvo"
        }
    }
}
