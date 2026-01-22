package com.example.dp.fragments

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import com.example.dp.R
import com.github.barteksc.pdfviewer.PDFView
import com.github.barteksc.pdfviewer.link.DefaultLinkHandler


class PDF_Fragment(val pdfPath : String) : Fragment() {

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        // Inflate the layout for this fragment
        val v : View = inflater.inflate(R.layout.fragment_p_d_f_, container, false)
        val pdf : PDFView = v.findViewById(R.id.pdfView)
        pdf.fromAsset(pdfPath).linkHandler(DefaultLinkHandler(pdf)).load()
        return v
    }
}