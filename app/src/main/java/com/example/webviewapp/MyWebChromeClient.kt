package com.example.webviewapp

import android.view.View
import android.webkit.WebChromeClient
import android.webkit.WebView
import android.widget.ProgressBar

class MyWebChromeClient(private val progressBar: ProgressBar) : WebChromeClient() {

    override fun onProgressChanged(view: WebView?, newProgress: Int) {
        super.onProgressChanged(view, newProgress)
        progressBar.progress = newProgress
        if (newProgress == 100) {
            progressBar.visibility = View.GONE
        } else {
            progressBar.visibility = View.VISIBLE
        }
    }

    override fun onReceivedTitle(view: WebView?, title: String?) {
        super.onReceivedTitle(view, title)
        // Update activity title if needed
        // (view?.context as? AppCompatActivity)?.supportActionBar?.title = title
    }

    // Handle JavaScript alerts, confirms, and prompts here
    // override fun onJsAlert(view: WebView?, url: String?, message: String?, result: JsResult?): Boolean { ... }
}