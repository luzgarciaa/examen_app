package com.example.examen_app

import android.os.Bundle
import android.util.Patterns
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.core.widget.addTextChangedListener
import com.example.examen_app.databinding.ActivitySignupBinding

class SignupActivity : AppCompatActivity() {

    private lateinit var binding: ActivitySignupBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivitySignupBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.btnSignup.setOnClickListener { validateSignup() }
        binding.btnBack.setOnClickListener {
            finish()
            overridePendingTransition(android.R.anim.slide_in_left, android.R.anim.slide_out_right)
        }


        binding.etName.addTextChangedListener {
            val texto = it.toString()
            if (!texto.matches(Regex("^[a-zA-ZáéíóúÁÉÍÓÚñÑ ]*$"))) {
                binding.etName.setText(texto.replace(Regex("[^a-zA-ZáéíóúÁÉÍÓÚñÑ ]"), ""))
                binding.etName.setSelection(binding.etName.text!!.length)
            }
        }
    }

    private fun validateSignup() {
        val name = binding.etName.text.toString().trim()
        val email = binding.etEmail.text.toString().trim()
        val password = binding.etPassword.text.toString().trim()
        val confirm = binding.etConfirm.text.toString().trim()
        var valid = true

        if (name.isEmpty()) {
            binding.layoutName.error = "El nombre es requerido"
            valid = false
        } else if (!name.matches(Regex("^[a-zA-ZáéíóúÁÉÍÓÚñÑ ]+$"))) {
            binding.layoutName.error = "El nombre solo puede contener letras"
            valid = false
        } else binding.layoutName.error = null

        if (email.isEmpty()) {
            binding.layoutEmail.error = "El email es requerido"
            valid = false
        } else if (!Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
            binding.layoutEmail.error = "Formato de correo inválido"
            valid = false
        } else binding.layoutEmail.error = null

        if (password.isEmpty()) {
            binding.layoutPassword.error = "La contraseña es requerida"
            valid = false
        } else binding.layoutPassword.error = null

        if (confirm.isEmpty()) {
            binding.layoutConfirm.error = "La confirmación es requerida"
            valid = false
        } else if (confirm != password) {
            binding.layoutConfirm.error = "Las contraseñas no coinciden"
            valid = false
        } else binding.layoutConfirm.error = null

        if (valid) {
            Toast.makeText(this, "Cuenta creada correctamente", Toast.LENGTH_SHORT).show()
            finish()
            overridePendingTransition(android.R.anim.fade_in, android.R.anim.fade_out)
        }
    }
}
