package com.example.loginapp

import android.adservices.ondevicepersonalization.EventInput
import android.adservices.ondevicepersonalization.RenderInput
import android.os.Bundle
import android.util.Log
import android.widget.Button
import android.widget.EditText
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.constraintlayout.motion.utils.StopLogic
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {

    lateinit var usernameInput: EditText
    lateinit var passwordInput: EditText
    lateinit var loginBtn: Button
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        usernameInput = findViewById(R.id.username_input)
        passwordInput = findViewById(R.id.password_toggle_input)
        loginBtn = findViewById(R.id.login_btn)

        loginBtn.setOnClickListener {
            val usernameInput = usernameInput.text.toString()
            val passwordInput = passwordInput.text.toString()
            Log.i("Test credentails ", "username : username  and password : $passwordInput")

        }
    }
}