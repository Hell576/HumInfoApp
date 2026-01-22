package com.example.dp

import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.dp.models.Contacts

class ContactsAdapter(private val contacts : List<Contacts>,
                      private val context : Context,
                      private val clkLsnr: ItemListClkLsnr
                      ) : RecyclerView.Adapter<ContactsAdapter.ItemViewHolder>() {

    class ItemViewHolder(view : View) : RecyclerView.ViewHolder(view) {
        val nameTxt : TextView = view.findViewById(R.id.name)
        val telTxt : TextView = view.findViewById(R.id.telef)
        val mailTxt : TextView = view.findViewById(R.id.mail)
        val addrTxt : TextView = view.findViewById(R.id.addr)
        val scheduleTxt : TextView = view.findViewById(R.id.sched)
        val urlBtn : Button = view.findViewById(R.id.open_site)

        init {
            urlBtn.setText(R.string.open)
        }
        //private lateinit var buttonClickListener:
        //private lateinit var itemClickListener: AdapterView.OnItemClickListener

    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ContactsAdapter.ItemViewHolder {
        val layInflater = LayoutInflater.from(parent.context)
            .inflate(R.layout.contacts_item, parent, false)
        return ItemViewHolder(layInflater)
    }

    override fun onBindViewHolder(holder: ContactsAdapter.ItemViewHolder, position: Int) {
        val contact = contacts[position]

        holder.nameTxt.text = contact.name
        holder.telTxt.text = contact.telephone
        holder.addrTxt.text = contact.address
        holder.mailTxt.text = contact.mail
        holder.scheduleTxt.text = contact.schedule

        if (contact.url != "") {
            holder.urlBtn.setOnClickListener {
                clkLsnr.onItemClkListener(contact)
            }
        } else {
            holder.urlBtn.text = "Нет сайта"
        }




        //if you want to set item without url not clickable its better do on Fragment.
        //although it can be done there, it once button will be clickable and transitional
    }

    override fun getItemCount(): Int {
        return contacts.size
    }
}