
package com.zamzam.launcher

import android.app.Activity
import android.os.Bundle
import android.graphics.Color
import android.view.Gravity
import android.widget.LinearLayout
import android.widget.TextView
import android.widget.Button

class MainActivity : Activity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val layout = LinearLayout(this)
        layout.orientation = LinearLayout.VERTICAL
        layout.gravity = Gravity.CENTER
        layout.setPadding(30, 30, 30, 30)
        layout.setBackgroundColor(Color.rgb(15, 20, 15))

        val title = TextView(this)
        title.text = "ZAMZAM LAUNCHER"
        title.textSize = 30f
        title.setTextColor(Color.GREEN)
        title.gravity = Gravity.CENTER

        val subtitle = TextView(this)
        subtitle.text = "MINECRAFT JAVA EDITION"
        subtitle.textSize = 16f
        subtitle.setTextColor(Color.WHITE)
        subtitle.gravity = Gravity.CENTER

        val button = Button(this)
        button.text = "START GAME"
        button.setOnClickListener {
            subtitle.text = "ZAMZAM ENGINE - COMING SOON"
        }

        layout.addView(title)
        layout.addView(subtitle)
        layout.addView(button)

        setContentView(layout)
    }
}
