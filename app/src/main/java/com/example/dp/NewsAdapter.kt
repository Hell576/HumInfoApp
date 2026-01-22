package com.example.dp

import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.dp.models.newsAPI.Article
import com.squareup.picasso.Picasso

class NewsAdapter(
    private val headlines: List<Article>,
    private val context: Context,
    private val clkLsnr: ItemListClkLsnr
) :
    RecyclerView.Adapter<NewsAdapter.ItemViewHolder>() {


     class ItemViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val title: TextView
        val imageView: ImageView = view.findViewById(R.id.img)
        val submitDate: TextView = view.findViewById(R.id.datel)
       // val information: TextView = view.findViewById(R.id.info_text)

        init {
            this.title = view.findViewById(R.id.title)
        }

      //  private lateinit var itemClickListener: AdapterView.OnItemClickListener
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ItemViewHolder {
        val layInflater = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_info, parent, false)

        return ItemViewHolder(layInflater)
    }

    override fun onBindViewHolder(holder: ItemViewHolder, position: Int) {
        val currItem = headlines.get(position)//[position]

        holder.title.text = currItem.title
        holder.submitDate.text = currItem.publishedAt
       // holder.information.text = currItem.description

        Picasso.get().load(currItem.urlToImage)
            .error(R.drawable.cancel_schedule_send_24)
            .into(holder.imageView)

        val id = holder.adapterPosition
        holder.itemView.setOnClickListener {
            clkLsnr.onItemClkListener(currItem)
        }
    }

    override fun getItemCount() = headlines.size
}