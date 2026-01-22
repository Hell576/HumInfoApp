package com.example.dp.fragments

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.webkit.WebSettings
import android.webkit.WebView
import android.webkit.WebViewClient
import com.example.dp.R


class RusCustomsFrag : Fragment() {


    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        // Inflate the layout for this fragment
        val v : View = inflater.inflate(R.layout.frag_rus_customs, container, false)

        val ftsSite : WebView = v.findViewById(R.id.rcustoms_view) as WebView

        ftsSite.loadUrl("https://customs.gov.ru/press/federal/document/336184")

        //ftsSite.getSettings().setJavaScriptEnabled(true)

        // Enable Javascript
        val webSettings: WebSettings = ftsSite.getSettings()
        webSettings.javaScriptEnabled = true

        // Force links and redirects to open in the WebView instead of in a browser
        ftsSite.setWebViewClient(WebViewClient())

        return v
    }


}