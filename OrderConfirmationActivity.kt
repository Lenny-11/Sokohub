package com.example.shopapp

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class OrderConfirmationActivity : AppCompatActivity() {

    private lateinit var tvConfirmationMessage: TextView
    private lateinit var tvOrderDetails: TextView
    private lateinit var btnContinueShopping: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_order_confirmation)

        tvConfirmationMessage = findViewById(R.id.tvConfirmationMessage)
        tvOrderDetails = findViewById(R.id.tvOrderDetails)
        btnContinueShopping = findViewById(R.id.btnContinueShopping)

        val orderName = intent.getStringExtra(EXTRA_ORDER_NAME) ?: "Your order"
        val orderPrice = intent.getStringExtra(EXTRA_ORDER_PRICE) ?: ""
        val orderAddress = intent.getStringExtra(EXTRA_ORDER_ADDRESS) ?: ""

        tvConfirmationMessage.text = "🎉 Order Placed Successfully!"
        tvOrderDetails.text = "Item: $orderName\nTotal: $orderPrice\nShipping to: $orderAddress\n\nEstimated delivery: 3–5 business days"

        btnContinueShopping.setOnClickListener {
            // Clear the back stack and return to Home
            val intent = Intent(this, HomeActivity::class.java).apply {
                flags = Intent.FLAG_ACTIVITY_CLEAR_TOP or Intent.FLAG_ACTIVITY_SINGLE_TOP
            }
            startActivity(intent)
        }
    }

    companion object {
        const val EXTRA_ORDER_NAME = "extra_order_name"
        const val EXTRA_ORDER_PRICE = "extra_order_price"
        const val EXTRA_ORDER_ADDRESS = "extra_order_address"
    }
}
