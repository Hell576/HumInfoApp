package com.example.dp.fragments

import android.annotation.SuppressLint
import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.webkit.WebView
import android.webkit.WebViewClient
import com.example.dp.R

// TODO: Rename parameter arguments, choose names that match
// the fragment initialization parameters, e.g. ARG_ITEM_NUMBER
private const val ARG_PARAM1 = "param1"
private const val ARG_PARAM2 = "param2"

/**
 * A simple [Fragment] subclass.
 * Use the [CrossRulesFrag.newInstance] factory method to
 * create an instance of this fragment.
 */
class CrossRulesFrag : Fragment() {
    // TODO: Rename and change types of parameters
    private var param1: String? = null
    private var param2: String? = null




    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        // Inflate the layout for this fragment
        val v : View = inflater.inflate(R.layout.fragment_cross_rules, container, false)
        val crossInf : WebView = v.findViewById(R.id.cross_inf)
        crossInf.loadUrl("https://ctu.customs.gov.ru/rabota-punktov-propuska")

        @SuppressLint("SetJavaScriptEnabled")
        crossInf.settings.javaScriptEnabled = true
        crossInf.webViewClient = WebViewClient()
        return v
    }

}