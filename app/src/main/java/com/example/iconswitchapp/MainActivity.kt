package com.example.iconswitchapp

import android.os.Bundle
import android.widget.ImageView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.content.res.AppCompatResources

class MainActivity : AppCompatActivity() {

    // Track the current state
    private var isFirstIcon = true

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val image = findViewById<ImageView>(R.id.myImageView)

        // 1. Short Click: Alternates between Icon 1 and Icon 2
        image.setOnClickListener {
            if (isFirstIcon) {
                image.setImageDrawable(AppCompatResources.getDrawable(this, R.id.ic_star))
            } else {
                image.setImageDrawable(AppCompatResources.getDrawable(this, R.id.ic_heart))
            }
            isFirstIcon = !isFirstIcon
        }

        // 2. Long Click: Changes to the 3rd "State" Icon
        image.setOnLongClickListener {
            image.setImageDrawable(AppCompatResources.getDrawable(this, R.id.ic_face))
            Toast.makeText(this, "Long Press Activated!", Toast.LENGTH_SHORT).show()

            // Return true means the click is "consumed" and won't trigger a normal click too
            true
        }
    }
}