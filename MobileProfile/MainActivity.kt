package kz.edu.mobileprofile

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.profile)

        val name = findViewById<EditText>(R.id.name)
        val email = findViewById<EditText>(R.id.email)
        val phone = findViewById<EditText>(R.id.phone)
        val saveButton = findViewById<Button>(R.id.saveButton)

        saveButton.setOnClickListener {
            val userName = name.text.toString()
            val userEmail = email.text.toString()
            val userPhone = phone.text.toString()

            Toast.makeText(
                this,
                "Профиль сақталды: $userName",
                Toast.LENGTH_SHORT
            ).show()
        }
    }
}
