package com.example.androidlabs

import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.CheckBox
import android.widget.CompoundButton
import android.widget.EditText
import android.widget.ImageButton
import android.widget.Switch
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.snackbar.Snackbar

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // 👇 Change this line to test different layouts
        // setContentView(R.layout.activity_main_linear);
        // setContentView(R.layout.activity_main_grid);
        setContentView(R.layout.activity_main_constraint)

        // Hook up widgets by ID
        val textView = findViewById<TextView>(R.id.textview)
        val flagButton = findViewById<ImageButton>(R.id.flagButton)
        val switch1 = findViewById<Switch>(R.id.switch1)
        val button = findViewById<Button>(R.id.button)
        val checkBox = findViewById<CheckBox>(R.id.checkbox)
        val editText = findViewById<EditText>(R.id.edittext)

        // Example interactions

        // 1) Toast when Button clicked
        button?.setOnClickListener { v: View? ->
            Toast.makeText(
                this,
                "Button clicked!",
                Toast.LENGTH_SHORT
            ).show()
        }

        // 2) Snackbar with Undo when CheckBox clicked
        checkBox?.setOnCheckedChangeListener { compoundButton: CompoundButton?, isChecked: Boolean ->
            val message = if (isChecked) "Checkbox checked" else "Checkbox unchecked"
            Snackbar.make(compoundButton!!, message, Snackbar.LENGTH_LONG)
                .setAction("Undo", View.OnClickListener { checkBox.toggle() }).show()
        }

        // 3) Switch changes TextView text
        if (switch1 != null && textView != null) {
            switch1.setOnCheckedChangeListener { compoundButton: CompoundButton?, isChecked: Boolean ->
                if (isChecked) {
                    textView.text = getString(R.string.switch_on)
                } else {
                    textView.text = getString(R.string.switch_off)
                }
            }
        }

        // 4) Flag button interaction (optional)
        flagButton?.setOnClickListener { v: View? ->
            Toast.makeText(
                this,
                "Flag clicked!",
                Toast.LENGTH_SHORT
            ).show()
        }
    }
}