package com.example.myapplication

import android.os.Bundle
import android.widget.ImageView
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.cardview.widget.CardView

class BookingSuccessActivity : AppCompatActivity() {

    private lateinit var headerBackground: android.view.View
    private lateinit var ivBack: ImageView
    private lateinit var cardSuccess: CardView
    private lateinit var cardSuccessIcon: CardView
    private lateinit var tvSuccessTitle: TextView
    private lateinit var tvExerciseHeader: TextView
    private lateinit var overlay: android.view.View

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_booking_success)

        initializeViews()
    }

    private fun initializeViews() {
        headerBackground = findViewById(R.id.header_background)
        ivBack = findViewById(R.id.iv_back)
        cardSuccess = findViewById(R.id.card_success)
        cardSuccessIcon = findViewById(R.id.card_success_icon)
        tvSuccessTitle = findViewById(R.id.tv_success_title)
        tvExerciseHeader = findViewById(R.id.tv_exercise_header)
        overlay = findViewById(R.id.overlay)
    }
}
