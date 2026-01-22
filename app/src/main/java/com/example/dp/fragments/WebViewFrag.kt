package com.example.dp.fragments

import android.annotation.SuppressLint
import android.annotation.TargetApi
import android.content.Intent
import android.net.Uri
import android.os.Build
import android.os.Bundle
import android.view.KeyEvent
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.webkit.WebChromeClient
import android.webkit.WebResourceRequest
import android.webkit.WebView
import android.webkit.WebViewClient
import android.widget.Button
import androidx.fragment.app.Fragment
import com.example.dp.R
import java.security.SecureRandom
import java.security.cert.X509Certificate
import javax.net.ssl.SSLContext
import javax.net.ssl.TrustManager
import javax.net.ssl.X509TrustManager


class WebViewFrag(private var url: String? = null
) : Fragment() {
    lateinit var wview : WebView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        if (url == null)//use bundle
            url = requireArguments().getString("URL")
    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        val v : View = inflater.inflate(R.layout.fragment_web_view, container, false)
        wview = v.findViewById(R.id.webview)

        val opnBrowserBtn : Button = v.findViewById(R.id.browser_open)
        opnBrowserBtn.setOnClickListener {
            val i: Intent = Intent(Intent.ACTION_VIEW, Uri.parse(url))
            startActivity(i)
        }

        val trustAllCerts: Array<TrustManager> = arrayOf<TrustManager>(object : X509TrustManager {

            override fun getAcceptedIssuers(): Array<X509Certificate?>? {
                return null
            }

            override fun checkClientTrusted(certs: Array<X509Certificate?>?, authType: String?) {}
            override fun checkServerTrusted(certs: Array<X509Certificate?>?, authType: String?) {}
        })


        val sc: SSLContext = SSLContext.getInstance("SSL")
        sc.init(null, trustAllCerts, SecureRandom())

        wview.loadUrl(url!!)

//        val webViewClient: WebViewClient = object : WebViewClient() {
//            override fun shouldOverrideUrlLoading(view: WebView, url: String): Boolean {
//                view.loadUrl(url)
//                return false
//            }
//
//            @TargetApi(Build.VERSION_CODES.N)
//            override fun shouldOverrideUrlLoading(
//                view: WebView,
//                request: WebResourceRequest
//            ): Boolean {
//                view.loadUrl(request.url.toString())
//                return false
//            }
//        }

        wview.webViewClient = WebViewClient()
        wview.webChromeClient = WebChromeClient()
        @SuppressLint("SetJavaScriptEnabled")
        wview.settings.javaScriptEnabled = true

        return v
    }

//    fun myOnKeyDown(key_code: Int): Boolean {
//        if (wview != null && key_code == KeyEvent.KEYCODE_BACK && wview.canGoBack()) {
//            wview.goBack()
//            return true
//        }
//        return false
//    }

}