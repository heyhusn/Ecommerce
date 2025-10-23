package com.example.testapp.activity

import android.content.Intent
import android.os.Bundle
import android.view.LayoutInflater
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.testapp.MainActivity
import com.example.testapp.R
import com.example.testapp.databinding.ActivityIntroBinding

class IntroActivity : AppCompatActivity() {
    private lateinit var binding: ActivityIntroBinding
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_intro)
        binding= ActivityIntroBinding.inflate(layoutInflater)
        setContentView(binding.root)
        binding.StartButton.setOnClickListener(){
            startActivity(Intent(this@IntroActivity, MainActivity::class.java))

        }
    }
}