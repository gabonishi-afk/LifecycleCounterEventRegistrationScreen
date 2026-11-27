package com.example.lifecyclecountereventregistrationscreen

import android.annotation.SuppressLint
import android.content.Intent
import android.os.Bundle
import android.util.Log
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    private val tagName = "ONISHI"
    private val keyCount = "saved_count"
    private val startCount = 0
    private val firstName = "KEN"

    private var count: Int = startCount
    private lateinit var countText: TextView
    private lateinit var countButton: Button
    private lateinit var btnOpenLinear: Button
    private lateinit var btnOpenRelative: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        Log.d(tagName, "onCreate")
        setContentView(R.layout.activity_main)

        countText = findViewById(R.id.count_text)
        countButton = findViewById(R.id.count_button)
        btnOpenLinear = findViewById(R.id.btn_open_linear)
        btnOpenRelative = findViewById(R.id.btn_open_relative)

        if (savedInstanceState != null) {
            count = savedInstanceState.getInt(keyCount, startCount)
        }

        renderCount()

        countButton.setOnClickListener {
            count += 1
            renderCount()
        }

        btnOpenLinear.setOnClickListener {
            val intent = Intent(this, EventRegistrationActivity::class.java).apply {
                putExtra(EventRegistrationActivity.EXTRA_LAYOUT_TYPE, EventRegistrationActivity.LAYOUT_LINEAR)
            }
            startActivity(intent)
        }

        btnOpenRelative.setOnClickListener {
            val intent = Intent(this, EventRegistrationActivity::class.java).apply {
                putExtra(EventRegistrationActivity.EXTRA_LAYOUT_TYPE, EventRegistrationActivity.LAYOUT_RELATIVE)
            }
            startActivity(intent)
        }
    }

    override fun onStart() {
        super.onStart()
        Log.d(tagName, "onStart")
    }

    override fun onResume() {
        super.onResume()
        Log.d(tagName, "onResume")
    }

    override fun onPause() {
        super.onPause()
        Log.d(tagName, "onPause")
    }

    override fun onStop() {
        super.onStop()
        Log.d(tagName, "onStop")
    }

    override fun onRestart() {
        super.onRestart()
        Log.d(tagName, "onRestart")
    }

    override fun onSaveInstanceState(outState: Bundle) {
        super.onSaveInstanceState(outState)
        Log.d(tagName, "onSaveInstanceState")
        outState.putInt(keyCount, count)
    }

    @SuppressLint("SetTextI18n")
    private fun renderCount() {
        countText.text = "$firstName\'s Count: $count"
    }
}
