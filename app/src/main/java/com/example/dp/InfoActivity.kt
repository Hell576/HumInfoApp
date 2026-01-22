package com.example.dp

import android.annotation.SuppressLint
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.webkit.WebView

@SuppressLint("SetJavaScriptEnabled")
class InfoActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_info)

        val customs_site: WebView = findViewById(R.id.web_info)
        customs_site.loadUrl("https://customs.gov.ru/folder/524?ysclid=l1tiq0y8fj")

        customs_site.getSettings().setJavaScriptEnabled(true)

    }
}