
package com.pulse.messenger

import android.app.Activity
import android.os.Bundle
import android.graphics.Color
import android.view.Gravity
import android.widget.*

class MainActivity : Activity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        window.statusBarColor = Color.WHITE
        window.navigationBarColor = Color.WHITE
        window.decorView.systemUiVisibility =
            android.view.View.SYSTEM_UI_FLAG_LIGHT_STATUS_BAR or
            android.view.View.SYSTEM_UI_FLAG_LIGHT_NAVIGATION_BAR

        val root = LinearLayout(this)
        root.orientation = LinearLayout.VERTICAL
        root.setPadding(20, 30, 20, 10)
        root.setBackgroundColor(Color.WHITE)

        val title = TextView(this)
        title.text = "PULSE"
        title.textSize = 30f
        title.setTextColor(Color.rgb(35, 105, 240))
        root.addView(title)

        val subtitle = TextView(this)
        subtitle.text = "Your world. Your conversations."
        subtitle.textSize = 14f
        subtitle.setTextColor(Color.GRAY)
        root.addView(subtitle)

        val search = EditText(this)
        search.hint = "Search messages and people"
        search.singleLine = true
        root.addView(search)

        val heading = TextView(this)
        heading.text = "Messages"
        heading.textSize = 23f
        heading.setTextColor(Color.BLACK)
        heading.setPadding(0, 25, 0, 15)
        root.addView(heading)

        val names = listOf(
            "PULSE News",
            "Alex",
            "Design Community",
            "Maria",
            "Global Chat"
        )

        for (name in names) {
            val chat = TextView(this)
            chat.text = "●    $name\n       Tap to open conversation"
            chat.textSize = 17f
            chat.setTextColor(Color.DKGRAY)
            chat.setPadding(8, 20, 8, 20)
            root.addView(chat)
        }

        val space = Space(this)
        root.addView(space,
            LinearLayout.LayoutParams(1, 0, 1f))

        val nav = TextView(this)
        nav.text = "Chats       Contacts       Calls       Settings"
        nav.textSize = 13f
        nav.gravity = Gravity.CENTER
        nav.setTextColor(Color.rgb(35, 105, 240))
        nav.setPadding(0, 20, 0, 20)
        root.addView(nav)

        setContentView(root)
    }
}
