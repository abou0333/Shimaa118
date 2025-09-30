package com.example.androidlabs   // keep your actual package name

import android.os.Bundle
import android.widget.TextView
import android.widget.EditText
import android.widget.Button
import android.widget.CheckBox
import android.widget.ImageButton
import android.widget.Switch
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        // Pick ONE layout at a time (Linear, Grid, or Constraint)
        setContentView(R.layout.activity_main_constraint)

        // Link UI elements with their IDs from XML
        val textView: TextView = findViewById(R.id.textView)
        val editText: EditText = findViewById(R.id.edittext)
        val button: Button = findViewById(R.id.button)
        val checkBox: CheckBox = findViewById(R.id.checkbox)
        val flagButton: ImageButton = findViewById(R.id.flagButton)
        val switch1: Switch = findViewById(R.id.switch1)

        // Button → update TextView and show Toast
        button.setOnClickListener {
            val newText = editText.text.toString()
            textView.text = newText
            Toast.makeText(
                this,
                getString(R.string.toast_message),
                Toast.LENGTH_SHORT
            ).show()
        }

        // Checkbox → toggle TextView text
        checkBox.setOnCheckedChangeListener { _, isChecked ->
            if (isChecked) {
                textView.text = getString(R.string.checkbox_checked)
            } else {
                textView.text = getString(R.string.checkbox_unchecked)
            }
        }

        // Switch → change TextView text
        switch1.setOnCheckedChangeListener { _, isChecked ->
            if (isChecked) {
                textView.text = getString(R.string.switch_on)
            } else {
                textView.text = getString(R.string.switch_off)
            }
        }

        // Flag button → show a short Toast
        flagButton.setOnClickListener {
            Toast.makeText(
                this,
                getString(R.string.flag_clicked),
                Toast.LENGTH_SHORT
            ).show()
        }
    }
}
