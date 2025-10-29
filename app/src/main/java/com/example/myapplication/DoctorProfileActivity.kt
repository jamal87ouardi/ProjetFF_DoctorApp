package com.example.myapplication

import android.os.Bundle
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.cardview.widget.CardView

class DoctorProfileActivity : AppCompatActivity() {

    private lateinit var ivBack: ImageView
    private lateinit var tvTitle: TextView
    private lateinit var cardProfile: CardView
    private lateinit var tvName: TextView
    private lateinit var tvSpecialization: TextView
    private lateinit var layoutRating: LinearLayout
    private lateinit var divider1: android.view.View
    private lateinit var tvSecurityHeader: TextView
    private lateinit var layoutProfile: LinearLayout
    private lateinit var layoutHistory: LinearLayout
    private lateinit var divider2: android.view.View
    private lateinit var layoutChangePassword: LinearLayout
    private lateinit var layoutForgotPassword: LinearLayout
    private lateinit var divider3: android.view.View
    private lateinit var tvGeneralHeader: TextView
    private lateinit var layoutNotification: LinearLayout
    private lateinit var layoutLanguages: LinearLayout
    private lateinit var layoutHelp: LinearLayout

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_doctor_profile)

        initializeViews()
    }

    private fun initializeViews() {
        ivBack = findViewById(R.id.iv_back)
        tvTitle = findViewById(R.id.tv_title)
        cardProfile = findViewById(R.id.card_profile)
        tvName = findViewById(R.id.tv_name)
        tvSpecialization = findViewById(R.id.tv_specialization)
        layoutRating = findViewById(R.id.layout_rating)
        divider1 = findViewById(R.id.divider_1)
        tvSecurityHeader = findViewById(R.id.tv_security_header)
        layoutProfile = findViewById(R.id.layout_profile)
        layoutHistory = findViewById(R.id.layout_history)
        divider2 = findViewById(R.id.divider_2)
        layoutChangePassword = findViewById(R.id.layout_change_password)
        layoutForgotPassword = findViewById(R.id.layout_forgot_password)
        divider3 = findViewById(R.id.divider_3)
        tvGeneralHeader = findViewById(R.id.tv_general_header)
        layoutNotification = findViewById(R.id.layout_notification)
        layoutLanguages = findViewById(R.id.layout_languages)
        layoutHelp = findViewById(R.id.layout_help)
    }
}
