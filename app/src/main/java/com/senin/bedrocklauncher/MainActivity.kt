package com.senin.bedrocklauncher

import android.content.Intent
import android.graphics.Color
import android.net.Uri
import android.os.Bundle
import android.view.Gravity
import android.widget.Button
import android.widget.LinearLayout
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val root = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            gravity = Gravity.CENTER
            setBackgroundColor(Color.parseColor("#111418"))
            setPadding(48, 48, 48, 48)
        }

        val title = TextView(this).apply {
            text = "BEDROCK LAUNCHER"
            textSize = 24f
            setTextColor(Color.WHITE)
            gravity = Gravity.CENTER
            setPadding(0, 0, 0, 48)
        }

        val playBtn = Button(this).apply {
            text = "OYNA"
            textSize = 18f
            setBackgroundColor(Color.parseColor("#2EA043"))
            setTextColor(Color.WHITE)
            setPadding(64, 32, 64, 32)
            setOnClickListener { openMinecraft() }
        }

        root.addView(title)
        root.addView(playBtn)
        setContentView(root)
    }

    private fun openMinecraft() {
        val byPackage = packageManager.getLaunchIntentForPackage("com.mojang.minecraftpe")
        if (byPackage != null) {
            startActivity(byPackage)
            return
        }

        try {
            startActivity(Intent(Intent.ACTION_VIEW, Uri.parse("minecraft://")).apply {
                addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
            })
        } catch (_: Exception) {
            Toast.makeText(this, "Telefonda Minecraft Bedrock kurulu değil", Toast.LENGTH_LONG).show()
        }
    }
}
