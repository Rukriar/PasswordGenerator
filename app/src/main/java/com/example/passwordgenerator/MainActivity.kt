package com.example.passwordgenerator

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import kotlin.random.Random

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val tvPassword = findViewById<TextView>(R.id.tvPassword)
        val btnGenerate = findViewById<Button>(R.id.btnGenerate)

        btnGenerate.setOnClickListener {
            val generatedPassword = generatePassword()
            tvPassword.text = generatedPassword
        }
    }

    private fun generatePassword(): String {
        val letters = "abcdefghijklmnopqrstuvwxyz"
        val numbers = "0123456789"
        var password = ""

        for (i in 1..5) {
            val randomLetter = letters[Random.nextInt(letters.length)]
            val randomNumber = numbers[Random.nextInt(numbers.length)]

            password += randomLetter
            password += randomNumber
        }

        return password
    }
}