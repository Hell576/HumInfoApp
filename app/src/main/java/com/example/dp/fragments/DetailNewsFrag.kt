package com.example.dp.fragments

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.ImageView
import android.widget.TextView
import com.example.dp.R
import com.example.dp.models.newsAPI.Article
import com.squareup.picasso.Picasso


class DetailNewsFrag : Fragment() {
    // TODO: Rename and change types of parameters
    lateinit var newsDatum : Article
    lateinit var txt_title : TextView
    lateinit var txt_author : TextView
    lateinit var txt_time : TextView
    lateinit var txt_detail : TextView
    lateinit var txt_content : TextView
    lateinit var image : ImageView
    lateinit var btn_open_source : Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
//           newsDatum = requireArguments().getSerializable("data") as NewsHeadlines
//           Log.w("TEST", newsDatum.title)
    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        // Inflate the layout for this fragment
        val v : View = inflater.inflate(R.layout.fragment_detail_news, container, false)
        txt_title = v.findViewById(R.id.detail_title)
        txt_author = v.findViewById(R.id.detail_author)
        txt_time = v.findViewById(R.id.detail_time)
        txt_detail = v.findViewById(R.id.detail_detail)
        txt_content = v.findViewById(R.id.detail_content)
        image = v.findViewById(R.id.detail_image)
        btn_open_source = v.findViewById(R.id.open_source_btn)

        newsDatum = requireArguments().getSerializable("data") as Article

        txt_title.text = newsDatum.title
        txt_author.text = newsDatum.author
        txt_time.text = newsDatum.publishedAt
        txt_detail.text = newsDatum.description
        txt_content.text = newsDatum.content

        Picasso.get().load(newsDatum.urlToImage).into(image)
        btn_open_source.setOnClickListener {
            val i: Intent = Intent(Intent.ACTION_VIEW, Uri.parse(newsDatum.url))
            startActivity(i)
        }
        return v
    }

}