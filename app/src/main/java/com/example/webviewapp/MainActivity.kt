package com.example.webviewapp

import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import android.content.IntentFilter
import android.net.ConnectivityManager
import android.widget.Toast
import androidx.appcompat.app.AlertDialog
import android.os.Bundle
import android.view.View
import android.webkit.WebSettings
import android.webkit.WebView
import android.webkit.WebViewClient
import android.widget.ProgressBar
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    private lateinit var webView: WebView
    private lateinit var progressBar: ProgressBar
    private lateinit var networkMonitor: NetworkMonitor
    private val networkChangeReceiver = object : BroadcastReceiver() {
        override fun onReceive(context: Context?, intent: Intent?) {
            if (!networkMonitor.isOnline()) {
                showNetworkErrorDialog()
            } else {
                // Optionally reload the page or dismiss error if needed
            }
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        networkMonitor = NetworkMonitor(this)

        // Register network change receiver
        val intentFilter = IntentFilter(ConnectivityManager.CONNECTIVITY_ACTION)
        registerReceiver(networkChangeReceiver, intentFilter)

        webView = findViewById(R.id.webView)
        progressBar = findViewById(R.id.progressBar)

        // Configure WebView settings
        val webSettings: WebSettings = webView.settings
        webSettings.setSupportZoom(true)

        // Security Best Practices:
        // Restrict file access if not needed to prevent WebView from accessing local files.
        webSettings.allowFileAccess = false
        // Be cautious with JavaScriptEnabled, especially for untrusted content, due to XSS risks.
        webSettings.javaScriptEnabled = true // Enable JavaScript

        // Add the JavaScript interface
        webView.addJavascriptInterface(WebAppInterface(this), "Android")

        // Set a custom WebViewClient
        webView.webViewClient = MyWebViewClient(progressBar, networkMonitor)

        // Set a custom WebChromeClient
        webView.webChromeClient = MyWebChromeClient(progressBar)

        // Load the URL, check network first
        if (networkMonitor.isOnline()) {
            webView.loadUrl("https://ethcocoders.gt.tc") // Replace with your desired URL
        } else {
            showNetworkErrorDialog()
        }
    }

    override fun onDestroy() {
        super.onDestroy()
        unregisterReceiver(networkChangeReceiver)
    }

    override fun onBackPressed() {
        if (webView.canGoBack()) {
            webView.goBack()
        } else {
            super.onBackPressed()
        }
    }

    private fun showNetworkErrorDialog() {
        AlertDialog.Builder(this)
            .setTitle("No Internet Connection")
            .setMessage("Please check your internet connection and try again.")
            .setPositiveButton("OK") { dialog, _ ->
                dialog.dismiss()
                // Optionally close the app or try to reload
            }
            .setCancelable(false)
            .show()
    }