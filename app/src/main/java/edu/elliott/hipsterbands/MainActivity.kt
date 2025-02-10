package edu.elliott.hipsterbands

import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    private lateinit var submitButton: Button
    private lateinit var firstNameText: EditText
    private lateinit var lastNameText: EditText
    private lateinit var bandNameText: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // Wire up widgets
        submitButton = findViewById(R.id.submit_button)
        firstNameText = findViewById(R.id.first_name_edit_text)
        lastNameText = findViewById(R.id.last_name_edit_text)
        bandNameText = findViewById(R.id.band_name_text_view)

        // Set onClickListener for button
        submitButton.setOnClickListener {
            val firstName = firstNameText.text.toString()
            val lastName = lastNameText.text.toString()

            if (firstName.isNotEmpty() && lastName.isNotEmpty()) {
                val bandName = BandName(firstName, lastName)
                bandNameText.text = bandName.name
            } else {
                bandNameText.text = "Please enter your first and last name."
            }
        }
    }
}
