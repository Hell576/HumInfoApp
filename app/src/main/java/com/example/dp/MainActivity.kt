package com.example.dp

import android.app.Activity
import android.content.Context
import android.os.Bundle
import android.view.KeyEvent
import android.view.MenuItem
import androidx.appcompat.app.ActionBarDrawerToggle
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.Toolbar
import androidx.drawerlayout.widget.DrawerLayout
import androidx.fragment.app.Fragment
import androidx.fragment.app.add
import androidx.fragment.app.commit
import com.example.dp.databinding.ActivityMainBinding
import com.example.dp.fragments.*
import com.google.android.material.navigation.NavigationView
import io.paperdb.Paper


class MainActivity : AppCompatActivity() {

    //val  naviDrawer = BaseNavigDrawerAct()
    private lateinit var toggle: ActionBarDrawerToggle
    lateinit var drawerLayout: DrawerLayout
    lateinit var toolbar : Toolbar


    lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        Paper.init(this)
        //val items = generateList(20)

        if (savedInstanceState == null) {
            supportFragmentManager.commit {
                setReorderingAllowed(true)
                add<NewsFragment>(R.id.fragment_container)
            }
        }
        handleNavigationDrawer()
    }

    fun setFragment(fragment: Fragment, bundle: Bundle? = null)
    {
        //Toast.makeText(context, "Clicked smth", Toast.LENGTH_SHORT).show()

//        val fragmentManager =  supportFragmentManager
//        val fragmentTransaction = fragmentManager.beginTransaction()
//        fragmentTransaction.replace(R.id.fragment_container, fragment)
//        fragmentTransaction.addToBackStack(null)
//        fragmentTransaction.commit()

        fragment.arguments = bundle
        supportFragmentManager.beginTransaction().apply {
            replace(R.id.fragment_container, fragment)
            addToBackStack(null)
            commit()
        }
        drawerLayout.closeDrawers() /////////////
    }
////////////////////////////////////////////////////////////////////

    fun handleNavigationDrawer() {
        drawerLayout = findViewById(R.id.draw_lay)
        val navView: NavigationView = findViewById(R.id.nav_view_main)
        val context: Context = this

        toggle = ActionBarDrawerToggle(
            context as Activity?, drawerLayout, /////////////////////
            R.string.navigation_drawer_open,
            R.string.navigation_drawer_close
        )

        toolbar = findViewById(R.id.toolbar)
        setSupportActionBar(toolbar)


        supportActionBar?.setDisplayHomeAsUpEnabled(true)
        toggle.syncState()
        drawerLayout.addDrawerListener(toggle)

        navView.setNavigationItemSelectedListener {

            it.
            when (it.itemId) {
//                R.id.nav_cross_rules -> setFragment(CrossRulesFrag())
//                R.id.nav_medhelp -> setFragment(MedHelpFrag())
//                R.id.nav_news -> setFragment(NewsFragment())
//                R.id.nav_contacts -> setFragment(ContactsFrag())//(RusCustomsFrag())

                R.id.nav_news -> setFragment(NewsFragment())
                R.id.nav_contacts -> setFragment(ContactsFrag())//(RusCustomsFrag())

                R.id.nav_cross_rules -> setFragment(WebViewFrag("https://ctu.customs.gov.ru/rabota-punktov-propuska"))
                R.id.nav_medhelp -> setFragment(WebViewFrag("https://www.mchs.gov.ru/deyatelnost/" +
                        "bezopasnost-grazhdan/universalnyy-algoritm-okazaniya-pervoy-pomoshchi_5"))//(MedHelpFrag())
                R.id.nav_memory -> setFragment(PDF_Fragment("Pamyatka.pdf"))
              //dont work R.id.nav_memory -> setFragment(WebViewFrag("https://yasnoeutro.ru/wp-content/uploads/Pamyatka.pdf?ysclid=l33l9t2dhx"))
            }
            true

        }
    }

    override fun onOptionsItemSelected(item: MenuItem): Boolean {
        if (toggle.onOptionsItemSelected(item)) {
            return true
        }
        return false
    }

////////////////////////////////////////////////////////////////////

//    private fun generateList(size: Int) : List<NewsItem> {
//        val list = ArrayList<NewsItem>()
//        val info : String = "Lorem ipsum dolor sit amet, consectetuer adipiscing elit. Aenean commodo ligula eget dolor. Aenean massa. Cum sociis natoque penatibus et magnis dis parturient montes, nascetur ridiculus mus. Donec quam felis, ultricies nec, pellentesque eu, pretium quis, sem. Nulla consequat massa quis enim. Donec pede justo, fringilla vel, aliquet nec, vulputate eget, arcu. In enim justo, rhoncus ut, imperdiet"
//
//        for (i in 0 until size) {
//            val item = NewsItem("title $i",
//                                 R.drawable.ic_launcher_foreground,
//                                 info,
//                                "11.04.2020 13:15")
//            list += item
//        }
//        return list
//    }
}