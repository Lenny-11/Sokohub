package com.example.shopapp

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class ProductDetailActivity : AppCompatActivity() {

    private lateinit var tvProductName: TextView
    private lateinit var tvProductPrice: TextView
    private lateinit var tvProductRating: TextView
    private lateinit var tvProductDescription: TextView
    private lateinit var btnAddToCart: Button
    private lateinit var btnBuyNow: Button
    private lateinit var tvBack: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_product_detail)

        tvProductName = findViewById(R.id.tvProductName)
        tvProductPrice = findViewById(R.id.tvProductPrice)
        tvProductRating = findViewById(R.id.tvProductRating)
        tvProductDescription = findViewById(R.id.tvProductDescription)
        btnAddToCart = findViewById(R.id.btnAddToCart)
        btnBuyNow = findViewById(R.id.btnBuyNow)
        tvBack = findViewById(R.id.tvBack)

        // Extract data from Intent
        val productId = intent.getIntExtra(EXTRA_PRODUCT_ID, -1)
        val productName = intent.getStringExtra(EXTRA_PRODUCT_NAME) ?: "Unknown Product"
        val productPrice = intent.getStringExtra(EXTRA_PRODUCT_PRICE) ?: "$0.00"
        val productRating = intent.getStringExtra(EXTRA_PRODUCT_RATING) ?: "⭐ N/A"

        tvProductName.text = productName
        tvProductPrice.text = productPrice
        tvProductRating.text = productRating
        tvProductDescription.text = "This is a high-quality $productName. " +
                "Perfect for everyday use with premium materials and modern design. " +
                "Loved by thousands of happy customers worldwide."

        btnAddToCart.setOnClickListener {
            Toast.makeText(this, "$productName added to cart!", Toast.LENGTH_SHORT).show()
        }

        btnBuyNow.setOnClickListener {
            val intent = Intent(this, CheckoutActivity::class.java).apply {
                putExtra(CheckoutActivity.EXTRA_PRODUCT_NAME, productName)
                putExtra(CheckoutActivity.EXTRA_PRODUCT_PRICE, productPrice)
            }
            startActivity(intent)
        }

        tvBack.setOnClickListener {
            finish()
        }
    }

    companion object {
        const val EXTRA_PRODUCT_ID = "extra_product_id"
        const val EXTRA_PRODUCT_NAME = "extra_product_name"
        const val EXTRA_PRODUCT_PRICE = "extra_product_price"
        const val EXTRA_PRODUCT_RATING = "extra_product_rating"
    }
}
