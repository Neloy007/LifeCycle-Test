package com.example.lifecycle

import android.graphics.Color
import android.os.Bundle
import android.util.Log
import android.view.View
import android.widget.*
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    private val TAG = "LifecycleDemo"
    private lateinit var statusText: TextView
    private lateinit var buttonClick: Button
    private lateinit var buttonPauseSimulate: Button
    private lateinit var buttonDestroySimulate: Button
    private lateinit var buttonRestart: Button
    private lateinit var rootLayout: LinearLayout
    private lateinit var scrollView: ScrollView

    private var createCount = 0
    private var startCount = 0
    private var resumeCount = 0
    private var pauseCount = 0
    private var stopCount = 0
    private var destroyCount = 0
    private var restartCount = 0

    // Colors to cycle through for pause background changes
    private val pauseColors = listOf(
        Color.LTGRAY,
        Color.YELLOW,
        Color.CYAN,
        Color.MAGENTA,
        Color.GREEN
    )
    private var pauseColorIndex = 0

    // Colors to cycle through for destroy background changes
    private val destroyColors = listOf(
        Color.RED,
        Color.DKGRAY,
        Color.BLUE,
        Color.BLACK,
        Color.GRAY
    )
    private var destroyColorIndex = 0

    private fun logDisplayToast(method: String, count: Int) {
        val msg = "$method called ($count)"
        Log.d(TAG, msg)
        if (::statusText.isInitialized) {
            statusText.append("$msg\n")
            scrollView.post {
                scrollView.fullScroll(View.FOCUS_DOWN)  // Auto-scroll to bottom
            }
        }
        Toast.makeText(this, msg, Toast.LENGTH_SHORT).show()
    }

    // Simulate onPause called by button
    private fun simulateOnPause() {
        pauseCount++
        // Cycle background color for pause
        rootLayout.setBackgroundColor(pauseColors[pauseColorIndex])
        pauseColorIndex = (pauseColorIndex + 1) % pauseColors.size

        logDisplayToast("Simulated onPause", pauseCount)
    }

    // Simulate onDestroy called by button
    private fun simulateOnDestroy() {
        destroyCount++
        // Cycle background color for destroy
        rootLayout.setBackgroundColor(destroyColors[destroyColorIndex])
        destroyColorIndex = (destroyColorIndex + 1) % destroyColors.size

        logDisplayToast("Simulated onDestroy", destroyCount)
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        savedInstanceState?.let {
            createCount = it.getInt("createCount")
            startCount = it.getInt("startCount")
            resumeCount = it.getInt("resumeCount")
            pauseCount = it.getInt("pauseCount")
            stopCount = it.getInt("stopCount")
            destroyCount = it.getInt("destroyCount")
            restartCount = it.getInt("restartCount")
            pauseColorIndex = it.getInt("pauseColorIndex")
            destroyColorIndex = it.getInt("destroyColorIndex")
        }

        setContentView(R.layout.activity_main)

        statusText = findViewById(R.id.lifecycleStatus)
        buttonClick = findViewById(R.id.buttonClick)
        buttonPauseSimulate = findViewById(R.id.buttonPauseSimulate)
        buttonDestroySimulate = findViewById(R.id.buttonDestroySimulate)
        buttonRestart = findViewById(R.id.buttonRestart)
        rootLayout = findViewById(R.id.rootLayout)
        scrollView = findViewById(R.id.scrollView)

        buttonClick.setOnClickListener {
            statusText.append("Button clicked\n")
            scrollView.post { scrollView.fullScroll(View.FOCUS_DOWN) }
        }

        buttonPauseSimulate.setOnClickListener {
            simulateOnPause()
        }

        buttonDestroySimulate.setOnClickListener {
            simulateOnDestroy()
        }

        buttonRestart.setOnClickListener {
            statusText.append("Restarting activity...\n")
            scrollView.post { scrollView.fullScroll(View.FOCUS_DOWN) }
            recreate()
        }

        createCount++
        logDisplayToast("onCreate", createCount)
    }

    override fun onStart() {
        super.onStart()
        startCount++
        logDisplayToast("onStart", startCount)
    }

    override fun onResume() {
        super.onResume()
        resumeCount++
        rootLayout.setBackgroundColor(Color.WHITE)  // Reset bg color on resume
        logDisplayToast("onResume", resumeCount)
    }

    override fun onPause() {
        super.onPause()
        pauseCount++
        rootLayout.setBackgroundColor(pauseColors[pauseColorIndex])
        pauseColorIndex = (pauseColorIndex + 1) % pauseColors.size
        logDisplayToast("onPause", pauseCount)
    }

    override fun onStop() {
        super.onStop()
        stopCount++
        logDisplayToast("onStop", stopCount)
    }

    override fun onRestart() {
        super.onRestart()
        restartCount++
        logDisplayToast("onRestart", restartCount)
    }

    override fun onDestroy() {
        super.onDestroy()
        destroyCount++
        rootLayout.setBackgroundColor(destroyColors[destroyColorIndex])
        destroyColorIndex = (destroyColorIndex + 1) % destroyColors.size
        logDisplayToast("onDestroy", destroyCount)
    }

    override fun onSaveInstanceState(outState: Bundle) {
        super.onSaveInstanceState(outState)
        outState.putInt("createCount", createCount)
        outState.putInt("startCount", startCount)
        outState.putInt("resumeCount", resumeCount)
        outState.putInt("pauseCount", pauseCount)
        outState.putInt("stopCount", stopCount)
        outState.putInt("destroyCount", destroyCount)
        outState.putInt("restartCount", restartCount)
        outState.putInt("pauseColorIndex", pauseColorIndex)
        outState.putInt("destroyColorIndex", destroyColorIndex)
    }
}
