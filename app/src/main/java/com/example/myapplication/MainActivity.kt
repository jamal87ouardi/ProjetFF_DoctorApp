package com.example.myapplication

import android.os.Bundle
import android.widget.EditText
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.cardview.widget.CardView

class MainActivity : AppCompatActivity() {

    private lateinit var headerBackground: android.view.View
    private lateinit var searchContainer: CardView
    private lateinit var tvSearchTitle: TextView
    private lateinit var etSearch: EditText
    private lateinit var tvTopDoctor: TextView
    private lateinit var tvSeeAll: TextView
    private lateinit var bottomNavigation: LinearLayout

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        initializeViews()
    }

    private fun initializeViews() {
        headerBackground = findViewById(R.id.header_background)
        searchContainer = findViewById(R.id.search_container)
        tvSearchTitle = findViewById(R.id.tv_search_title)
        etSearch = findViewById(R.id.et_search)
        tvTopDoctor = findViewById(R.id.tv_top_doctor)
        tvSeeAll = findViewById(R.id.tv_see_all)
        bottomNavigation = findViewById(R.id.bottom_navigation)
    }
}
