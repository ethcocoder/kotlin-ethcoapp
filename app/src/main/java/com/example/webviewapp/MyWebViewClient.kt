package com.example.webviewapp

import android.graphics.Bitmap
import android.view.View
import android.webkit.WebView
import android.webkit.WebViewClient
import android.widget.ProgressBar

class MyWebViewClient(private val progressBar: ProgressBar, private val networkMonitor: NetworkMonitor) : WebViewClient() {

    override fun onPageStarted(view: WebView?, url: String?, favicon: Bitmap?) {
        super.onPageStarted(view, url, favicon)
        progressBar.visibility = View.VISIBLE
    }

    override fun onPageFinished(view: WebView?, url: String?) {
        super.onPageFinished(view, url)
        progressBar.visibility = View.GONE
    }

    override fun onReceivedError(view: WebView?, errorCode: Int, description: String?, failingUrl: String?) {
        if (!networkMonitor.isOnline()) {
            view?.loadUrl("file:///android_asset/error.html") // Load local error page if offline
        } else {
            // Handle other types of errors, e.g., show a toast or a generic error page
            super.onReceivedError(view, errorCode, description, failingUrl)
        }
    }

    // You can also override shouldOverrideUrlLoading to control URL loading behavior
    // For example, to open certain links in an external browser
    /*
    override fun shouldOverrideUrlLoading(view: WebView?, url: String?): Boolean {
        if (url != null && url.startsWith("http")) {
            // Load in WebView
            return false
        } else {
            // Handle other schemes (e.g., tel:, mailto:) or open in external browser
            val intent = Intent(Intent.ACTION_VIEW, Uri.parse(url))
            view?.context?.startActivity(intent)
            return true
        }
    }
    */
}