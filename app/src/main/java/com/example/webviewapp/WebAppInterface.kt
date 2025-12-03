package com.example.webviewapp

import android.content.Context
import android.webkit.JavascriptInterface
import android.widget.Toast

class WebAppInterface(private val mContext: Context) {

    /** Show a toast message from the web page */
    @JavascriptInterface
    fun showToast(toast: String) {
        Toast.makeText(mContext, toast, Toast.LENGTH_SHORT).show()
    }

    /**
     * Show a longer toast message from the web page.
     * This is an example of a method that could take more complex arguments.
     */
    @JavascriptInterface
    fun showLongToast(message: String) {
        Toast.makeText(mContext, message, Toast.LENGTH_LONG).show()
    }

    /**
     * Get the Android version.
     * This is an example of a method that returns a value to the web page.
     */
    @JavascriptInterface
    fun getAndroidVersion(): Int {
        return android.os.Build.VERSION.SDK_INT
    }
}