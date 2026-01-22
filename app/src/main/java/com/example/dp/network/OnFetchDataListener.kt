package com.example.dp.network

import com.example.dp.models.newsAPI.Article

interface OnFetchDataListener<NewsApiResponse> {
   // var list : List<Article>?
    fun onFetchData(list: List<Article>, message: String)

    fun onError(message: String) {}
}