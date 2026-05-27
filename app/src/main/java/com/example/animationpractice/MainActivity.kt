package com.example.animationpractice

import android.animation.ValueAnimator
import android.os.Bundle
import android.view.animation.AccelerateInterpolator
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.animationpractice.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {
    private lateinit var binding: ActivityMainBinding
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        binding= ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)
        binding.text.text="0"
        binding.text.setOnClickListener {
            animator()
        }

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }
    private fun animator(){
        val valueAnimator= ValueAnimator.ofInt(0,2000).apply {
            duration=2000
            repeatCount=1
            interpolator= AccelerateInterpolator()
            addUpdateListener {animator ->
                val currentValue=animator.animatedValue as Int
                binding.text.text=currentValue.toString()
            }
        }
        valueAnimator.start()

    }
}