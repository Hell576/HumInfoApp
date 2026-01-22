package com.example.dp.fragments

import android.annotation.SuppressLint
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.webkit.WebSettings
import android.webkit.WebView
import android.webkit.WebViewClient
import androidx.fragment.app.Fragment
import com.example.dp.R
import com.example.dp.databinding.FragMedHelpBinding



class MedHelpFrag : Fragment() {

    lateinit var binding: FragMedHelpBinding

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        // Inflate the layout for this fragment
        binding = FragMedHelpBinding.inflate(layoutInflater, container, false)
        val v : View = inflater.inflate(R.layout.frag_med_help, container, false)

        val mchsSite : WebView = v.findViewById(R.id.web_medhelp) as WebView

        mchsSite.loadUrl("https://www.mchs.gov.ru/deyatelnost/" +
                "bezopasnost-grazhdan/universalnyy-algoritm-okazaniya-pervoy-pomoshchi_5")

       // mchsSite.getSettings().setJavaScriptEnabled(true)

        // Enable Javascript
        val webSettings: WebSettings = mchsSite.getSettings()
        @SuppressLint("SetJavaScriptEnabled")
        webSettings.javaScriptEnabled = true

        // Force links and redirects to open in the WebView instead of in a browser
        mchsSite.setWebViewClient(WebViewClient())

        return v  //binding.root
    }

}