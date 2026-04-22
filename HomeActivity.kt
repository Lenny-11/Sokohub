package com.example.shopapp

import android.content.Intent
import android.os.Bundle
import android.widget.ImageView
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.RecyclerView

class HomeActivity : AppCompatActivity() {

    private lateinit var tvWelcome: TextView
    private lateinit var rvProducts: RecyclerView
    private lateinit var ivCart: ImageView
    private lateinit var ivProfile: ImageView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_home)

        tvWelcome = findViewById(R.id.tvWelcome)
        rvProducts = findViewById(R.id.rvProducts)
        ivCart = findViewById(R.id.ivCart)
        ivProfile = findViewById(R.id.ivProfile)

        // Retrieve data passed via Intent
        val userEmail = intent.getStringExtra(LoginActivity.EXTRA_USER_EMAIL) ?: "Guest"
        tvWelcome.text = "Hello, ${userEmail.substringBefore("@")} 👋"

        setupProductGrid()

        ivCart.setOnClickListener {
            startActivity(Intent(this, CartActivity::class.java))
        }

        ivProfile.setOnClickListener {
            val intent = Intent(this, ProfileActivity::class.java).apply {
                putExtra(ProfileActivity.EXTRA_EMAIL, userEmail)
            }
            startActivity(intent)
        }
    }

    private fun setupProductGrid() {
        val products = listOf(
            Product(1, "Running Shoes", "$89.99", "⭐ 4.5"),
            Product(2, "Wireless Headphones", "$129.99", "⭐ 4.8"),
            Product(3, "Leather Wallet", "$39.99", "⭐ 4.2"),
            Product(4, "Smartwatch", "$199.99", "⭐ 4.7"),
            Product(5, "Sunglasses", "$59.99", "⭐ 4.3"),
            Product(6, "Backpack", "$74.99", "⭐ 4.6")
        )

        rvProducts.layoutManager = GridLayoutManager(this, 2)
        rvProducts.adapter = ProductAdapter(products) { product ->
            navigateToProductDetail(product)
        }
    }

    private fun navigateToProductDetail(product: Product) {
        val intent = Intent(this, ProductDetailActivity::class.java).apply {
            putExtra(ProductDetailActivity.EXTRA_PRODUCT_ID, product.id)
            putExtra(ProductDetailActivity.EXTRA_PRODUCT_NAME, product.name)
            putExtra(ProductDetailActivity.EXTRA_PRODUCT_PRICE, product.price)
            putExtra(ProductDetailActivity.EXTRA_PRODUCT_RATING, product.rating)
        }
        startActivity(intent)
    }
}

// Simple data class for a Product
data class Product(
    val id: Int,
    val name: String,
    val price: String,
    val rating: String
)
