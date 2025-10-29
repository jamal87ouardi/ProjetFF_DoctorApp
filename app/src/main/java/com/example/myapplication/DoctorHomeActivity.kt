package com.example.myapplication

import android.os.Bundle
import android.widget.EditText
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.cardview.widget.CardView
import androidx.recyclerview.widget.RecyclerView

class DoctorHomeActivity : AppCompatActivity() {

    private lateinit var headerBackground: android.view.View
    private lateinit var searchContainer: CardView
    private lateinit var tvSearchTitle: TextView
    private lateinit var etSearch: EditText
    private lateinit var tvTopDoctor: TextView
    private lateinit var tvSeeAll: TextView
    private lateinit var cardFeaturedDoctor: CardView
    private lateinit var ivDoctorImage: ImageView
    private lateinit var tvSpecialization: TextView
    private lateinit var tvDoctorName: TextView
    private lateinit var ivHeart: ImageView
    private lateinit var rvDoctors: RecyclerView
    private lateinit var bottomNavigation: LinearLayout

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_doctor_home)

        initializeViews()
    }

    private fun initializeViews() {
        headerBackground = findViewById(R.id.header_background)
        searchContainer = findViewById(R.id.search_container)
        tvSearchTitle = findViewById(R.id.tv_search_title)
        etSearch = findViewById(R.id.et_search)
        tvTopDoctor = findViewById(R.id.tv_top_doctor)
        tvSeeAll = findViewById(R.id.tv_see_all)
        cardFeaturedDoctor = findViewById(R.id.card_featured_doctor)
        ivDoctorImage = findViewById(R.id.iv_doctor_image)
        tvSpecialization = findViewById(R.id.tv_specialization)
        tvDoctorName = findViewById(R.id.tv_doctor_name)
        ivHeart = findViewById(R.id.iv_heart)
        rvDoctors = findViewById(R.id.rv_doctors)
        bottomNavigation = findViewById(R.id.bottom_navigation)
    }
}
