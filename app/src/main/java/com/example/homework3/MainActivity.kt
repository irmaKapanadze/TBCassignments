package com.example.homework3

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.homework3.databinding.ActivityMainBinding
import android.graphics.LinearGradient
import android.graphics.Shader
import android.widget.TextView
import androidx.core.content.ContextCompat
class MainActivity : AppCompatActivity() {
    private lateinit var binding: ActivityMainBinding
    val anagramList: MutableList<String> = mutableListOf()
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)
        applyFadingGradient()
    }
    fun applyFadingGradient() {
        val textView = findViewById<TextView>(R.id.final_text)

        textView.post {
            val startColor = ContextCompat.getColor(this, R.color.text2_color)
            val endColor = ContextCompat.getColor(this, R.color.text2_2_color)
            val shader = LinearGradient(
                0f, 0f,
                textView.width.toFloat(), // გრადიენტი განივად წავა
                0f,
                intArrayOf(startColor, endColor),
                null,
                Shader.TileMode.CLAMP
            )
            textView.paint.shader = shader
            textView.invalidate()
        }
    }
}


