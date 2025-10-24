package com.example.homework3.products.start_fragment

import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.homework3.databinding.FragmentStartBinding
import com.example.homework3.base.BaseClass
import com.example.homework3.R
import com.example.homework3.products.CategoriesAdapter
import com.example.homework3.products.Product
import com.example.homework3.products.Category
import com.example.homework3.products.ProductsAdapter
import com.example.homework3.products.OnCategoryClickListener

class StartFragment : BaseClass<FragmentStartBinding>(FragmentStartBinding::inflate),
    OnCategoryClickListener {
    private lateinit var listOfProducts: List<Product>
    private lateinit var listOfCategories: List<Category>
    private lateinit var categoriesAdapter: CategoriesAdapter
    private lateinit var productsAdapter: ProductsAdapter
    override fun listeners() {
    }

    override fun bind() {
        listOfProducts = listOf(
            Product(
                id = System.currentTimeMillis(),
                modelPhoto = R.drawable.bitmap,
                category = getString(R.string.party_category),
                name = getString(R.string.suit),
                price = getString(R.string.price)
            ),
            Product(
                id = System.currentTimeMillis() + 1,
                modelPhoto = R.drawable.bitmap3,
                category = getString(R.string.category1),
                name = getString(R.string.suit),
                price = getString(R.string.price)
            ),
            Product(
                id = System.currentTimeMillis() + 2,
                modelPhoto = R.drawable.bitmap4,
                category = getString(R.string.category2),
                name = getString(R.string.suit),
                price = getString(R.string.price)
            ),
            Product(
                id = System.currentTimeMillis() + 3,
                modelPhoto = R.drawable.bitmap2,
                category = getString(R.string.camping_category),
                name = getString(R.string.suit),
                price = getString(R.string.price)
            )
        )
        listOfCategories = listOf(
            Category(
                shape = R.drawable.all_category_background,
                categoryName = getString(R.string.all_category)
            ),
            Category(
                shape = R.drawable.category_background,
                categoryName = getString(R.string.party_category)
            ),
            Category(
                shape = R.drawable.category_background,
                categoryName = getString(R.string.camping_category)
            ),
            Category(
                shape = R.drawable.category_background,
                categoryName = getString(R.string.category1)
            ),
            Category(
                shape = R.drawable.category_background,
                categoryName = getString(R.string.category2)
            ),
            Category(
                shape = R.drawable.category_background,
                categoryName = getString(R.string.category3)
            )
        )
        setUpRecyclers()
        categoriesAdapter.submitList(listOfCategories)
        productsAdapter.submitList(listOfProducts)
    }

    private fun setUpRecyclers() {
        categoriesAdapter = CategoriesAdapter(this)
        productsAdapter = ProductsAdapter()
        binding.recyclerView1.apply {
            layoutManager =
                LinearLayoutManager(requireContext(), LinearLayoutManager.HORIZONTAL, false)
            adapter = categoriesAdapter
        }
        binding.recyclerView2.apply {
            layoutManager =
                GridLayoutManager(requireContext(), 2)
            adapter = productsAdapter
        }
    }

    override fun onCategoryClick(category: Category) {
        val filteredList = if (category.categoryName == getString(R.string.all_category)) {
            listOfProducts
        } else {
            listOfProducts.filter { product ->
                product.category == category.categoryName
            }
        }
        productsAdapter.submitList(filteredList)
    }
}