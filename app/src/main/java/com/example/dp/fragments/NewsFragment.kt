package com.example.dp.fragments

import android.app.ProgressDialog
import android.content.Context
import android.net.ConnectivityManager
import android.net.NetworkInfo
import android.os.Bundle
import android.util.Log
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.fragment.app.FragmentManager
import androidx.fragment.app.commit
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.dp.ItemListClkLsnr
import com.example.dp.NewsAdapter
import com.example.dp.R
import com.example.dp.databinding.FragmentNewsBinding
import com.example.dp.models.newsAPI.Article
import com.example.dp.models.newsAPI.NewsApiResponse
import com.example.dp.network.OnFetchDataListener
import com.example.dp.network.RequestManager
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken
import io.paperdb.Paper
import java.net.InetAddress


//import okhttp3.*


/**
 * A simple [Fragment] subclass.
 * Use the [NewsFragment.newInstance] factory method to
 * create an instance of this fragment.
 */
class NewsFragment : Fragment(), ItemListClkLsnr {

    lateinit var binding: FragmentNewsBinding
    private lateinit var list: RecyclerView
    private lateinit var newsAdapter: NewsAdapter
    private lateinit var v: View
    private lateinit var loadShow: ProgressDialog
    lateinit var manager: RequestManager
    var isOnline: Boolean = false


    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        binding = FragmentNewsBinding.inflate(getLayoutInflater(), container, false)
        v = inflater.inflate(R.layout.fragment_news, container, false)

        list = v.findViewById(R.id.list_news)
        list.layoutManager = LinearLayoutManager(getActivity())
        //deprecated for mock-data, GetDataFromServer in loadData
        //val newsadapter = NewsAdapter(items, this)

        loadShow = ProgressDialog(requireContext())
        loadShow.setTitle("Загрузка последних новостей...")
        loadShow.show()

        if (isNetworkAvailable(requireContext())) { //not internet to check int use ping
            isOnline = true
        } else isOnline = false

        loadData(isOnline)

        return v
    }

//    fun isInternetAvailable(): Boolean {
//        return try {
//            val ipAddr: InetAddress = InetAddress.getByName("google.com")
//            //You can replace it with your name
//            !ipAddr.equals("")
//        } catch (e: Exception) {
//            false
//        }
//    }

    /**
     * If network connectivity is available, will return true
     *
     * @param context the current context
     * @return boolean true if a network connection is available
     */

    fun isNetworkAvailable(context: Context): Boolean {
        val connectivity = context
            .getSystemService(Context.CONNECTIVITY_SERVICE) as ConnectivityManager
        if (connectivity == null) {
            Log.d("NetworkCheck", "isNetworkAvailable: No")
            return false
        }

        // get network info for all of the data interfaces (e.g. WiFi, 3G, LTE, etc.)
        val info = connectivity.allNetworkInfo

        // make sure that there is at least one interface to test against
        if (info != null) {
            // iterate through the interfaces
            for (i in info.indices) {
                // check this interface for a connected state
                if (info[i].state == NetworkInfo.State.CONNECTED) {
                    Log.d("NetworkCheck", "isNetworkAvailable: Yes")
                    return true
                }
            }
        }
        return false
    }

    override fun onItemClkListener(currItem: Article) {
        val frag: Fragment = DetailNewsFrag()
        val bundle = Bundle()

        bundle.putSerializable("data", currItem)

        frag.arguments = bundle

        val fragmentManager: FragmentManager = parentFragmentManager
        fragmentManager.commit {
            replace(R.id.fragment_container, frag)
            setReorderingAllowed(true)
            addToBackStack(null)
        }
    }

    private val listener: OnFetchDataListener<NewsApiResponse> =
        object : OnFetchDataListener<NewsApiResponse> {
           // override var list: List<Article>? = null //for external references

            override fun onFetchData(list: List<Article>, reqManMessage: String) {
                Log.w("RM-MESSAGE: ", reqManMessage)

                showNews(list) //dont execute until loadFromDB or OnFetchData executes from thread
                Paper.book().write("cache", Gson().toJson(list))
                //this.list = list //also for external references
            }

            override fun onError(message: String) {
            }
        }

    private fun showNews(list: List<Article>) {
        newsAdapter = NewsAdapter(list, requireContext(), this@NewsFragment)
        newsAdapter.notifyDataSetChanged()
        this@NewsFragment.list.adapter = newsAdapter
        if (list.isEmpty()) {
            //show text "no news"
            val textNoNews = v.findViewById(R.id.no_news) as TextView
            textNoNews.visibility = View.VISIBLE
        }
        loadShow.dismiss()
    }

    fun loadFromDB() : List<Article> {

        val cache: String? = Paper.book().read<String>("cache")//<String>
        if (cache != null && cache.isNotBlank()) {
            //Read cache
            val listType = object : TypeToken<List<Article>?>() {}.type
            val articles: List<Article> = Gson().fromJson<List<Article>>(cache, listType)
//                      =  if (Gson().fromJson<List<Article>>(cache, listType) != null)
//                    Gson().fromJson(cache, listType) else listOf<Article>()
            return articles
        } else {
            Log.w("DB: ", "NO DATA")
            return listOf<Article>() //"NO DATA"
        }
    }

    fun loadData(isOnline: Boolean) {

//        if (reqManMessage == "online empty") {
//            Toast.makeText(
//                requireContext(),
//                "Новых данных нет, загружаем старое",
//                Toast.LENGTH_LONG
//            ).show()
//            loadFromDB()
//            showNews(this.list!!)
//        }

        if (!isOnline) {
            Toast.makeText(
                requireContext(),
                "ОФФЛАЙН",
                Toast.LENGTH_LONG
            ).show()
            showNews(loadFromDB()) //dont execute until loadFromDB or OnFetchData executes from thread
        } else {
            //load news
            manager = RequestManager(requireContext())
            manager.getNewsHeadlines(
                listener,
                "ru",
                "(\"гуманитарная\"OR\"гуманитарную\") AND \"помощь\"" +
                        "OR\"гуманитарной\" AND (\"помощью\"OR\"помощи\") " +
                        "OR \"беженец\" OR \"беженка\" OR \"беженцы\" \"беженцев\"" +
                        "OR \"беженцам\" OR \"беженцами\""
            )

            Toast.makeText(
                requireContext(),
                "ОНЛАЙН",
                Toast.LENGTH_LONG
            ).show()
            //show news will be executed in onFetchData
            //Write data to cache
            //not reliable - its reliable only in onFetchData
            //Paper.book().write("cache", Gson().toJson(listener.list))
        }

    }

}

