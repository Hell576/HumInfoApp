package com.example.dp.fragments

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.fragment.app.FragmentManager
import androidx.fragment.app.commit
import androidx.fragment.app.replace
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.dp.*
import com.example.dp.models.Contacts


class ContactsFrag : Fragment(), ItemListClkLsnr {


    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        // Inflate the layout for this fragment
        val v: View = inflater.inflate(R.layout.fragment_contacts, container, false)

        //https://redcross.nko31.ru/contacts/
        //https://ctu.customs.gov.ru/Kontakty
//        val doc: Document = Jsoup.connect("http://example.com/").get()
//        val title: String = doc.title()
//
        val contacts: List<Contacts> = listOf(
            Contacts(
                "Федеральная таможенная служба",
                "https://ctu.customs.gov.ru/about/struktura/struktura",
                "Белгородская таможня: +74722306389, +74722306391 (круглосуточно)",
                "Остальную информацию можно уточнить по нажатию кнопки"
            ),
            Contacts(
                "Белгородское региональное отделение общероссийской общественной организации\"Российский Красный Крест\"",
                "https://redcross.nko31.ru/contacts/",
                "+7(4722) 357-697", "brorkk@mail.ru",
                "Россия, Белгород,пр-т Богдана Хмельницкого, 181",
                "Время работы:\n" +
                        "Понедельник - пятница с 8.30 до 17.00, перерыв с 12.30 до 13.00"

            ),
            Contacts(
                "УМВД России по Белгородской области управление по вопросам миграции.",
                "https://31.xn--b1aew.xn--p1ai/news/item/29119918"
            ),
            Contacts(
                "Добромаркет «Черешня» (помощь с одеждой)",
                "https://zhiznplus.ru/events/detail/rasskazali-o-rabote-dobromarketa/"
            ),
            Contacts(
                "Областное казенное учреждение «БЕЛГОРОДСКИЙ ЦЕНТР ЗАНЯТОСТИ НАСЕЛЕНИЯ» (трудоустройство)",
                "https://belgczan.ru/org?ysclid=l35ido7cq7"
            ),
            Contacts(
                "Российский Союз Сельской Молодёжи (трудоустройство)",
                "https://rssm.su/news/glavnye-novosti/zemlya-dobra-selskaya-molodyezh-pomogaet-bezhentsam-iz-dnr-i-lnr/"
            ),
            Contacts(
                "Марфо-Мариинский женский монастырь\n" +
                        "(и ещё несколько монастырей на одной улице)",
                "http://bel1-mon-1.cerkov.ru/",
                "+7 (4722) 324598, 353620",
                "",
                "Россия, Белгородская область, г. Белгород, ул. Пушкина, 19",
                "Расписание богослужений (общее кратко):\n" +
                        "Ежедневно вечернее богослужение в 17.00. Литургия в 7.30. В воскресные и праздничные дни Литургия в 7.00 и 9.00"
            ),
            Contacts(
                "Центр гуманитарной помощи(необязательно только для женщин, уточняйте)",
                "https://mamaoskol.nko31.ru/deyatelnost/492/centr-gumanitarnoy-pomoshchi/",
                "+7 (4725) 47-17-13, +7 (4725) 44-10-20",
                "",
                "Белгородская область, Старый Оскол, Юго-Западный район, Рудничный микрорайон, 13, 1 этаж",
                "Режим работы: вт,чт,сб 10:00–17:00"
            ),
            Contacts(
                "Старооскольская местная общественная организация\n" +
                        "Кризисный центр для женщин, попавших в трудную жизненную ситуацию",
                "https://mamaoskol.nko31.ru/contacts/",
                "+7(4725) 44-10-20",
                "mamaoskol2012@yandex.ru",
                "Россия, Белгородская область, Старый Оскол, микрорайон Лебединец, 27А",
                "Время работы:\n" +
                        "пн. - пт. с 09-00 до 18-00"
            )
            //Contacts("&&&&&&&&", "")
        )

        val contList: RecyclerView = v.findViewById(R.id.list_contacts)
        contList.layoutManager = LinearLayoutManager(activity)
        contList.adapter = ContactsAdapter(contacts, requireContext(), this)


        return v
    }

    override fun onItemClkListener(contactItem: Contacts) {
        if (contactItem.url != "") {
            val bundle = Bundle()
            val frag = WebViewFrag()

            bundle.putString("URL", contactItem.url)
            frag.arguments = bundle

            val fragmentManager: FragmentManager = parentFragmentManager
            fragmentManager.commit {
                replace(R.id.fragment_container, frag)
                setReorderingAllowed(true)
                addToBackStack(null)
            }
        }

    }

}