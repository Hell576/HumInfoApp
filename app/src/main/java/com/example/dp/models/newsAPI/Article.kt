package com.example.dp.models.newsAPI

import com.example.dp.models.newsAPI.Source
import java.io.Serializable

data class Article(var source: Source,
                   var author : String,
                   var title : String,
                   var description : String,
                   var url : String,
                   var urlToImage : String,
                   var publishedAt : String,
                   var content : String) : Serializable

