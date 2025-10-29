package com.example.myapplication

import android.os.Bundle
import android.view.View
import android.widget.ImageView
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.cardview.widget.CardView

class AppointmentTimeActivity : AppCompatActivity() {

    private lateinit var ivBack: ImageView
    private lateinit var tvTitle: TextView
    private lateinit var ivDoctorImage: ImageView
    private lateinit var tvDoctorName: TextView
    private lateinit var tvSpecialization: TextView
    private lateinit var tvDateLabel: TextView
    private lateinit var tvMonth: TextView
    private lateinit var ivArrow: ImageView
    private lateinit var tvTimeLabel: TextView
    private lateinit var btnDone: CardView
    private lateinit var successDialog: View

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_appointment_time)

        initializeViews()
        setupClickListeners()
    }

    private fun initializeViews() {
        ivBack = findViewById(R.id.iv_back)
        tvTitle = findViewById(R.id.tv_title)
        ivDoctorImage = findViewById(R.id.iv_doctor_image)
        tvDoctorName = findViewById(R.id.tv_doctor_name)
        tvSpecialization = findViewById(R.id.tv_specialization)
        tvDateLabel = findViewById(R.id.tv_date_label)
        tvMonth = findViewById(R.id.tv_month)
        ivArrow = findViewById(R.id.iv_arrow)
        tvTimeLabel = findViewById(R.id.tv_time_label)
        btnDone = findViewById(R.id.btn_done)
        successDialog = findViewById(R.id.success_dialog)
    }

    private fun setupClickListeners() {
        ivBack.setOnClickListener {
            finish()
        }

        btnDone.setOnClickListener {
            showSuccessDialog()
        }

        successDialog.setOnClickListener {
            hideSuccessDialog()
            finish()
        }
    }

    private fun showSuccessDialog() {
        successDialog.visibility = View.VISIBLE
    }

    private fun hideSuccessDialog() {
        successDialog.visibility = View.GONE
    }
}
