package com.example.dp

import com.example.dp.models.Contacts
import com.example.dp.models.newsAPI.Article

interface ItemListClkLsnr {

    fun onItemClkListener(headlineItem: Article) {

    }

    fun onItemClkListener(contactItem: Contacts) {

    }
}