package com.veltix.praktikum5

import android.os.Bundle
import android.util.Log
import androidx.appcompat.app.AppCompatActivity

open class LoggedActivity : AppCompatActivity() {

    private val name = javaClass.simpleName

    private fun log(message: String) {
        Log.d(TAG, "$name.$message")
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val state = if (savedInstanceState == null) "baru" else "dipulihkan"
        log("onCreate (state=$state)")
    }

    override fun onStart() {
        super.onStart()
        log("onStart")
    }

    override fun onRestoreInstanceState(savedInstanceState: Bundle) {
        super.onRestoreInstanceState(savedInstanceState)
        log("onRestoreInstanceState")
    }

    override fun onResume() {
        super.onResume()
        log("onResume")
    }

    override fun onPause() {
        super.onPause()
        log("onPause")
    }

    override fun onSaveInstanceState(outState: Bundle) {
        super.onSaveInstanceState(outState)
        log("onSaveInstanceState")
    }

    override fun onStop() {
        super.onStop()
        log("onStop")
    }

    override fun onRestart() {
        super.onRestart()
        log("onRestart")
    }

    override fun onDestroy() {
        super.onDestroy()
        log("onDestroy (rotasi=$isChangingConfigurations, selesai=$isFinishing)")
    }

    companion object {
        const val TAG = "Lifecycle"
    }
}