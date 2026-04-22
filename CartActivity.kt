package com.example.shopapp

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class CartActivity : AppCompatActivity() {

    private lateinit var tvCartTitle: TextView
    private lateinit var tvCartSummary: TextView
    private lateinit var tvTotal: TextView
    private lateinit var btnCheckout: Button
    private lateinit var tvBack: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_cart)

        tvCartTitle = findViewById(R.id.tvCartTitle)
        tvCartSummary = findViewById(R.id.tvCartSummary)
        tvTotal = findViewById(R.id.tvTotal)
        btnCheckout = findViewById(R.id.btnCheckout)
        tvBack = findViewById(R.id.tvBack)

        // TODO: Load real cart items from a ViewModel / DB
        tvCartTitle.text = "Your Cart (3 items)"
        tvCartSummary.text = "Running Shoes x1\nWireless Headphones x1\nLeather Wallet x1"
        tvTotal.text = "Total: $259.97"

        btnCheckout.setOnClickListener {
            val intent = Intent(this, CheckoutActivity::class.java).apply {
                putExtra(CheckoutActivity.EXTRA_PRODUCT_NAME, "Cart Items")
                putExtra(CheckoutActivity.EXTRA_PRODUCT_PRICE, "$259.97")
            }
            startActivity(intent)
        }

        tvBack.setOnClickListener {
            finish()
        }
    }
}
