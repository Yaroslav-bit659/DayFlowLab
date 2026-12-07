package ru.vsu.dayflowlab.ui

import android.graphics.Color
import android.graphics.Typeface
import android.text.InputFilter
import android.widget.*
import androidx.activity.ComponentActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import kotlin.math.roundToInt

abstract class LabActivity : ComponentActivity() {
    protected lateinit var body: LinearLayout

    protected fun dp(value: Int) = (value * resources.displayMetrics.density).roundToInt()

    protected fun screen(title: String, back: Boolean = true) {
        val scroll = ScrollView(this)
        body = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(dp(20), dp(16), dp(20), dp(24))
        }
        scroll.addView(body)
        ViewCompat.setOnApplyWindowInsetsListener(scroll) { view, insets ->
            val bars = insets.getInsets(WindowInsetsCompat.Type.systemBars() or WindowInsetsCompat.Type.displayCutout())
            val keyboard = insets.getInsets(WindowInsetsCompat.Type.ime())
            view.setPadding(bars.left, bars.top, bars.right, maxOf(bars.bottom, keyboard.bottom))
            insets
        }
        setContentView(scroll)
        if (back) button("‹  Назад") { finish() }
        label(title, 29).setTypeface(null, Typeface.BOLD)
    }

    protected fun label(text: String, size: Int = 16, parent: LinearLayout = body): TextView =
        TextView(this).apply {
            this.text = text
            textSize = size.toFloat()
            setTextColor(Color.rgb(24, 49, 43))
            setPadding(0, dp(8), 0, dp(8))
            parent.addView(this)
        }

    protected fun button(text: String, parent: LinearLayout = body, action: () -> Unit): Button =
        Button(this).apply {
            this.text = text
            isAllCaps = false
            setOnClickListener { action() }
            parent.addView(this)
        }

    protected fun group(): LinearLayout = LinearLayout(this).apply {
        orientation = LinearLayout.VERTICAL
        body.addView(this)
    }

    protected fun input(hint: String, limit: Int): EditText = EditText(this).apply {
        this.hint = hint
        filters = arrayOf(InputFilter.LengthFilter(limit))
        body.addView(this)
    }

    protected fun message(text: String) = Toast.makeText(this, text, Toast.LENGTH_SHORT).show()
}
