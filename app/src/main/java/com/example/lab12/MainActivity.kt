package com.example.lab12

import android.app.Activity
import android.content.Intent
import android.os.Bundle
import android.widget.Button

class MainActivity : Activity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        findViewById<Button>(R.id.btnList).setOnClickListener {
            startActivity(Intent(this, ListTaskActivity::class.java))
        }

        findViewById<Button>(R.id.btnSet).setOnClickListener {
            startActivity(Intent(this, SetTaskActivity::class.java))
        }

        findViewById<Button>(R.id.btnMap).setOnClickListener {
            startActivity(Intent(this, MapTaskActivity::class.java))
        }
    }
}
