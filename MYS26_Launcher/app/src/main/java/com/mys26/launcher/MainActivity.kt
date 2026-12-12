package com.mys26.launcher

import android.app.Activity
import android.app.WallpaperManager
import android.content.ComponentName
import android.content.Intent
import android.content.pm.PackageManager
import android.graphics.Color
import android.graphics.Typeface
import android.graphics.drawable.GradientDrawable
import android.os.Bundle
import android.view.Gravity
import android.view.View
import android.view.ViewGroup
import android.widget.BaseAdapter
import android.widget.EditText
import android.widget.GridView
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.TextView
import android.widget.Toast
import java.util.Locale

data class LaunchApp(
    val label: String,
    val packageName: String,
    val activityName: String,
    val icon: android.graphics.drawable.Drawable
)

class MainActivity : Activity() {
    private val bg = Color.rgb(5, 9, 20)
    private val panel = Color.rgb(13, 27, 49)
    private val blue = Color.rgb(69, 184, 255)
    private val white = Color.WHITE
    private val muted = Color.rgb(177, 199, 222)

    private lateinit var grid: GridView
    private lateinit var search: EditText
    private lateinit var apps: List<LaunchApp>
    private lateinit var adapter: AppsAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        window.statusBarColor = bg
        window.navigationBarColor = bg
        buildUi()
        loadApps()
    }

    private fun dp(v: Int): Int =
        (v * resources.displayMetrics.density).toInt()

    private fun rounded(color: Int, radius: Int): GradientDrawable =
        GradientDrawable().apply {
            setColor(color)
            cornerRadius = dp(radius).toFloat()
        }

    private fun label(value: String, size: Float, color: Int, bold: Boolean = false): TextView {
        return TextView(this).apply {
            text = value
            textSize = size
            setTextColor(color)
            if (bold) setTypeface(null, Typeface.BOLD)
        }
    }

    private fun buildUi() {
        val root = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(dp(18), dp(26), dp(18), dp(14))
            background = getDrawable(com.mys26.launcher.R.drawable.bg_launcher)
        }

        val top = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(0, dp(8), 0, dp(18))
        }
        top.addView(label("MY S26", 28f, white, true))
        top.addView(label("ULTRA DARK  •  BLACK & BLUE", 11f, blue, true).apply {
            setPadding(0, dp(4), 0, 0)
        })
        root.addView(top)

        val clock = label(
            java.text.SimpleDateFormat("HH:mm", Locale.getDefault()).format(java.util.Date()),
            42f, white, true
        )
        clock.gravity = Gravity.CENTER
        root.addView(clock, LinearLayout.LayoutParams(
            ViewGroup.LayoutParams.MATCH_PARENT, dp(76)
        ))

        val date = label(
            java.text.SimpleDateFormat("EEEE, d MMMM", Locale.getDefault()).format(java.util.Date()),
            13f, muted
        )
        date.gravity = Gravity.CENTER
        date.setPadding(0, 0, 0, dp(20))
        root.addView(date)

        search = EditText(this).apply {
            hint = "Search apps"
            setHintTextColor(muted)
            setTextColor(white)
            textSize = 15f
            singleLine = true
            setPadding(dp(16), 0, dp(16), 0)
            background = rounded(panel, 22)
            addTextChangedListener(object : android.text.TextWatcher {
                override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
                override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {
                    adapter.filter(s?.toString().orEmpty())
                }
                override fun afterTextChanged(s: android.text.Editable?) {}
            })
        }
        root.addView(search, LinearLayout.LayoutParams(
            ViewGroup.LayoutParams.MATCH_PARENT, dp(48)
        ).apply { bottomMargin = dp(16) })

        root.addView(label("YOUR APPS", 12f, blue, true).apply {
            setPadding(dp(3), dp(3), 0, dp(10))
        })

        grid = GridView(this).apply {
            numColumns = 4
            verticalSpacing = dp(14)
            horizontalSpacing = dp(5)
            stretchMode = GridView.STRETCH_COLUMN_WIDTH
            selector = android.graphics.drawable.ColorDrawable(Color.TRANSPARENT)
            isVerticalScrollBarEnabled = true
        }
        root.addView(grid, LinearLayout.LayoutParams(
            ViewGroup.LayoutParams.MATCH_PARENT, 0, 1f
        ))

        val bottom = label("Long-press Home screen is not required • Tap an app to open", 10f, muted)
        bottom.gravity = Gravity.CENTER
        bottom.setPadding(0, dp(12), 0, 0)
        root.addView(bottom)

        setContentView(root)
    }

    @Suppress("DEPRECATION")
    private fun loadApps() {
        val intent = Intent(Intent.ACTION_MAIN, null).addCategory(Intent.CATEGORY_LAUNCHER)
        val pm = packageManager
        val list = pm.queryIntentActivities(intent, PackageManager.MATCH_ALL)
            .mapNotNull { info ->
                try {
                    LaunchApp(
                        info.loadLabel(pm).toString(),
                        info.activityInfo.packageName,
                        info.activityInfo.name,
                        info.loadIcon(pm)
                    )
                } catch (_: Exception) { null }
            }
            .distinctBy { it.packageName + "/" + it.activityName }
            .sortedBy { it.label.lowercase(Locale.getDefault()) }

        apps = list
        adapter = AppsAdapter(list)
        grid.adapter = adapter
    }

    private inner class AppsAdapter(private val all: List<LaunchApp>) : BaseAdapter() {
        private var shown: List<LaunchApp> = all

        fun filter(query: String) {
            shown = if (query.isBlank()) all else all.filter {
                it.label.contains(query, ignoreCase = true)
            }
            notifyDataSetChanged()
        }

        override fun getCount() = shown.size
        override fun getItem(position: Int) = shown[position]
        override fun getItemId(position: Int) = position.toLong()

        override fun getView(position: Int, convertView: View?, parent: ViewGroup): View {
            val app = getItem(position)
            val item = convertView as? LinearLayout ?: LinearLayout(this@MainActivity).apply {
                orientation = LinearLayout.VERTICAL
                gravity = Gravity.CENTER
                setPadding(dp(3), dp(7), dp(3), dp(7))
            }

            item.removeAllViews()
            val icon = ImageView(this@MainActivity).apply {
                setImageDrawable(app.icon)
                scaleType = ImageView.ScaleType.FIT_CENTER
            }
            item.addView(icon, LinearLayout.LayoutParams(dp(42), dp(42)))

            val name = label(app.label, 10f, white)
            name.gravity = Gravity.CENTER
            name.maxLines = 2
            name.ellipsize = android.text.TextUtils.TruncateAt.END
            name.setPadding(0, dp(5), 0, 0)
            item.addView(name, LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT, dp(32)
            ))

            item.setOnClickListener { openApp(app) }
            return item
        }
    }

    private fun openApp(app: LaunchApp) {
        try {
            val intent = Intent(Intent.ACTION_MAIN).apply {
                addCategory(Intent.CATEGORY_LAUNCHER)
                component = ComponentName(app.packageName, app.activityName)
                flags = Intent.FLAG_ACTIVITY_NEW_TASK
            }
            startActivity(intent)
        } catch (_: Exception) {
            Toast.makeText(this, "Unable to open app", Toast.LENGTH_SHORT).show()
        }
    }
}
