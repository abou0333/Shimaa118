package com.example.androidlabs

import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class NameActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_name)

        val textWelcome = findViewById<TextView>(R.id.textWelcome)
        val buttonThankYou = findViewById<Button>(R.id.buttonThankYou)
        val buttonDontCall = findViewById<Button>(R.id.buttonDontCall)

        val name = intent.getStringExtra(MainActivity.EXTRA_NAME)
        if (name != null && !name.isEmpty()) {
            textWelcome.text = getString(R.string.welcome_name, name)
        } else {
            textWelcome.setText(R.string.welcome_plain)
        }

        buttonDontCall.setOnClickListener { v: View? ->
            setResult(0)
            finish()
        }
        buttonThankYou.setOnClickListener { v: View? ->
            setResult(1)
            finish()
        }
    }
}