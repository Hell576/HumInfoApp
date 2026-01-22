package com.example.dp.models.newsAPI

import java.io.Serializable

data class NewsApiResponse(var status: String,
                      var totalResults: Int,
                      var articles : List<Article>) : Serializable
