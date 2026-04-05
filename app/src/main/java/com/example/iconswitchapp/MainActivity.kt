package com.example.iconswitchapp

import android.os.Bundle
import android.widget.ImageView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.content.res.AppCompatResources

class MainActivity : AppCompatActivity() {

    // Boolean to track which icon is currently showing
    private var isHeart = true

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val image = findViewById<ImageView>(R.id.myImageView)

        // Step 4: Short Click to alternate icons
        image.setOnClickListener {
            if (isHeart) {
                // Use R.drawable to access your SVG files
                image.setImageDrawable(AppCompatResources.getDrawable(this, R.drawable.ic_star))
            } else {
                image.setImageDrawable(AppCompatResources.getDrawable(this, R.drawable.ic_heart))
            }
            // Flip the boolean state
            isHeart = !isHeart
        }

        // Step 4: Long Touch event to change to the third state
        image.setOnLongClickListener {
            image.setImageDrawable(AppCompatResources.getDrawable(this, R.drawable.ic_face))
            Toast.makeText(this, "Special Icon Activated!", Toast.LENGTH_SHORT).show()

            // 'true' prevents the regular onClick from firing immediately after
            true
        }
    }
}