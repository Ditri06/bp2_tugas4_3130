package com.example.a3130_login

import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity

class RegisterActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_register)

        val rgGender: RadioGroup = findViewById(R.id.rg_gender)
        val cbAgree: CheckBox = findViewById(R.id.cb_agree)
        val btnRegister: Button = findViewById(R.id.btn_submit_register)
        val spinnerDomisili: Spinner = findViewById(R.id.spinner_domisili)
        val etUsername: EditText = findViewById(R.id.et_username_register)
        val etPassword: EditText = findViewById(R.id.et_password_register)

        btnRegister.setOnClickListener {
            val username = etUsername.text.toString()
            val password = etPassword.text.toString()
            val selectedId = rgGender.checkedRadioButtonId

            if (username.isEmpty() || password.isEmpty()) {
                Toast.makeText(this, "Isi Username dan Password dulu!", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            if (selectedId == -1) {
                Toast.makeText(this, "Silahkan memilih jenis kelamin terlebih dahulu!", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val selectedRadioButton: RadioButton = findViewById(selectedId)
            val gender = selectedRadioButton.text.toString()
            val isAgreed = cbAgree.isChecked
            val domisili = spinnerDomisili.selectedItem.toString()

            if (!isAgreed) {
                Toast.makeText(this, "Harap setujui syarat dan ketentuan!", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            Toast.makeText(
                this,
                "Username: $username\nGender: $gender\nDomisili: $domisili\nSetuju: $isAgreed",
                Toast.LENGTH_LONG
            ).show()
        }
    }
}

