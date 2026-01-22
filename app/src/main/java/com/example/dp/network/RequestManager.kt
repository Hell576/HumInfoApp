package com.example.dp.network
import android.content.Context
import android.net.ConnectivityManager
import android.net.NetworkInfo
import android.util.Log
import android.widget.Toast
import androidx.core.content.ContentProviderCompat.requireContext
import com.example.dp.models.newsAPI.Article
import com.example.dp.models.newsAPI.NewsApiResponse
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import retrofit2.http.GET
import retrofit2.http.Query

public class RequestManager(val context : Context) {

    val API_KEY = "bc37ca3dc20f47449d8bad3dc181bf6d"
    //context.getString(R.string.api_key
    val retrofit : Retrofit = Retrofit.Builder()
                    .baseUrl("https://newsapi.org/v2/")
                    .addConverterFactory(GsonConverterFactory.create())
                    .build()
    var response: Response<NewsApiResponse>? = null

     fun getNewsHeadlines(listener: OnFetchDataListener<NewsApiResponse>, language: String, query: String) {
         val callNewsApi: CallNewsApi = retrofit.create(CallNewsApi::class.java)
         val call: Call<NewsApiResponse> = callNewsApi.callHeadlines(
             API_KEY, language, query)

         try {
             call.enqueue(object : Callback<NewsApiResponse> {

                 override fun onResponse(
                     call: Call<NewsApiResponse>,
                     response: Response<NewsApiResponse>
                 ) {
                     if (!response.isSuccessful())
                         Toast.makeText(
                             context, "Error? response is not successful",
                             Toast.LENGTH_LONG
                         ).show()
                     this@RequestManager.response = response
                     listener.onFetchData(response.body()!!.articles, response.message())
                 }

                 override fun onFailure(call: Call<NewsApiResponse>, t: Throwable) {
                     listener.onError("Request failed!!")
                 }
             })
         } catch (e: Exception) {
             e.printStackTrace()
         }
     }
//            if (response == null) { //no internet - call.enqueue ignores
//                listener.onFetchData(listOf<Article>(), "offline")
//            } else if (response!!.body()!!.articles.isEmpty()) {
//                listener.onFetchData(listOf<Article>(), "online empty")
//            }

    public interface CallNewsApi {
        @GET("everything")
        fun callHeadlines(
        @Query("apiKey") apiKey : String,
        @Query("language") language : String,
        //@Query("category") category : String,
        @Query("q") query : String,

        ) : Call<NewsApiResponse>
    }
}
