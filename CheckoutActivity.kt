package com.example.shopapp

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class CheckoutActivity : AppCompatActivity() {

    private lateinit var tvOrderSummary: TextView
    private lateinit var etAddress: EditText
    private lateinit var etCardNumber: EditText
    private lateinit var btnPlaceOrder: Button
    private lateinit var tvBack: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_checkout)

        tvOrderSummary = findViewById(R.id.tvOrderSummary)
        etAddress = findViewById(R.id.etAddress)
        etCardNumber = findViewById(R.id.etCardNumber)
        btnPlaceOrder = findViewById(R.id.btnPlaceOrder)
        tvBack = findViewById(R.id.tvBack)

        val productName = intent.getStringExtra(EXTRA_PRODUCT_NAME) ?: "Order"
        val productPrice = intent.getStringExtra(EXTRA_PRODUCT_PRICE) ?: "$0.00"

        tvOrderSummary.text = "Order: $productName\nAmount: $productPrice"

        btnPlaceOrder.setOnClickListener {
            val address = etAddress.text.toString().trim()
            val card = etCardNumber.text.toString().trim()

            if (address.isEmpty() || card.isEmpty()) {
                Toast.makeText(this, "Please complete all fields", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            // Navigate to Order Confirmation
            val intent = Intent(this, OrderConfirmationActivity::class.java).apply {
                putExtra(OrderConfirmationActivity.EXTRA_ORDER_NAME, productName)
                putExtra(OrderConfirmationActivity.EXTRA_ORDER_PRICE, productPrice)
                putExtra(OrderConfirmationActivity.EXTRA_ORDER_ADDRESS, address)
            }
            startActivity(intent)
            finish()
        }

        tvBack.setOnClickListener { finish() }
    }

    companion object {
        const val EXTRA_PRODUCT_NAME = "extra_checkout_product_name"
        const val EXTRA_PRODUCT_PRICE = "extra_checkout_product_price"
    }
}
