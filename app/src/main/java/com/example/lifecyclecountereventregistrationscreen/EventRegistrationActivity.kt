package com.example.lifecyclecountereventregistrationscreen

import android.os.Bundle
import android.view.MenuItem
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class EventRegistrationActivity : AppCompatActivity() {

    companion object {
        const val EXTRA_LAYOUT_TYPE = "extra_layout_type"
        const val LAYOUT_LINEAR = "linear"
        const val LAYOUT_RELATIVE = "relative"
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val layoutType = intent.getStringExtra(EXTRA_LAYOUT_TYPE) ?: LAYOUT_LINEAR
        if (layoutType == LAYOUT_RELATIVE) {
            setContentView(R.layout.activity_event_relative)
        } else {
            setContentView(R.layout.activity_event_linear)
        }

        supportActionBar?.setDisplayHomeAsUpEnabled(true)

        val emailInput = findViewById<EditText>(R.id.email_input)
        val registerButton = findViewById<Button>(R.id.register_button)
        val statusLabel = findViewById<TextView>(R.id.status_label)
        val returnButton = findViewById<Button>(R.id.btn_return)

        registerButton.setOnClickListener {
            val email = emailInput.text.toString().trim()
            if (email.isEmpty()) {
                statusLabel.text = getString(R.string.error_empty_email)
            } else {
                statusLabel.text = "${getString(R.string.registered_prefix)}$email"
            }
        }

        returnButton.setOnClickListener {
            finish()
        }
    }

    override fun onOptionsItemSelected(item: MenuItem): Boolean {
        if (item.itemId == android.R.id.home) {
            finish()
            return true
        }
        return super.onOptionsItemSelected(item)
    }
}
