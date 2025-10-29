package com.example.myapplication

import android.os.Bundle
import android.widget.ImageView
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.cardview.widget.CardView
import androidx.recyclerview.widget.RecyclerView

class AppointmentActivity : AppCompatActivity() {

    private lateinit var headerBackground: android.view.View
    private lateinit var ivBack: ImageView
    private lateinit var cardDoctorInfo: CardView
    private lateinit var ivDoctorSmall: ImageView
    private lateinit var tvDoctorNameSmall: TextView
    private lateinit var tvSpecializationSmall: TextView
    private lateinit var badgeAppointmentDate: CardView
    private lateinit var tvDateHeader: TextView
    private lateinit var tvMonth: TextView
    private lateinit var ivNextMonth: ImageView
    private lateinit var rvDates: RecyclerView
    private lateinit var tvTimeHeader: TextView
    private lateinit var btnDone: CardView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_appointment)

        initializeViews()
    }

    private fun initializeViews() {
        headerBackground = findViewById(R.id.header_background)
        ivBack = findViewById(R.id.iv_back)
        cardDoctorInfo = findViewById(R.id.card_doctor_info)
        ivDoctorSmall = findViewById(R.id.iv_doctor_small)
        tvDoctorNameSmall = findViewById(R.id.tv_doctor_name_small)
        tvSpecializationSmall = findViewById(R.id.tv_specialization_small)
        badgeAppointmentDate = findViewById(R.id.badge_appointment_date)
        tvDateHeader = findViewById(R.id.tv_date_header)
        tvMonth = findViewById(R.id.tv_month)
        ivNextMonth = findViewById(R.id.iv_next_month)
        rvDates = findViewById(R.id.rv_dates)
        tvTimeHeader = findViewById(R.id.tv_time_header)
        btnDone = findViewById(R.id.btn_done)
    }
}
