package com.example.myapplication

import android.os.Bundle
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.cardview.widget.CardView

class DoctorDetailsActivity : AppCompatActivity() {

    private lateinit var headerBackground: android.view.View
    private lateinit var cardDoctorProfile: CardView
    private lateinit var ivDoctorPhoto: ImageView
    private lateinit var tvDoctorName: TextView
    private lateinit var tvSpecialization: TextView
    private lateinit var layoutRating: LinearLayout
    private lateinit var tvContactHeader: TextView
    private lateinit var ivPhone: ImageView
    private lateinit var tvPhone: TextView
    private lateinit var ivEmail: ImageView
    private lateinit var tvEmail: TextView
    private lateinit var ivLocation: ImageView
    private lateinit var tvAddress: TextView
    private lateinit var btnBookAppointment: CardView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_doctor_details)

        initializeViews()
    }

    private fun initializeViews() {
        headerBackground = findViewById(R.id.header_background)
        cardDoctorProfile = findViewById(R.id.card_doctor_profile)
        ivDoctorPhoto = findViewById(R.id.iv_doctor_photo)
        tvDoctorName = findViewById(R.id.tv_doctor_name)
        tvSpecialization = findViewById(R.id.tv_specialization)
        layoutRating = findViewById(R.id.layout_rating)
        tvContactHeader = findViewById(R.id.tv_contact_header)
        ivPhone = findViewById(R.id.iv_phone)
        tvPhone = findViewById(R.id.tv_phone)
        ivEmail = findViewById(R.id.iv_email)
        tvEmail = findViewById(R.id.tv_email)
        ivLocation = findViewById(R.id.iv_location)
        tvAddress = findViewById(R.id.tv_address)
        btnBookAppointment = findViewById(R.id.btn_book_appointment)
    }
}
