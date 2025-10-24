package com.example.homework3.products

import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.example.homework3.databinding.CategoryItemBinding
import android.view.LayoutInflater
import android.view.View
import com.example.homework3.R

interface OnCategoryClickListener {
    fun onCategoryClick(category: Category)
}

class CategoriesAdapter(private val listener: OnCategoryClickListener) :
    ListAdapter<Category, CategoriesAdapter.CategoryViewHolder>(
        object : DiffUtil.ItemCallback<Category>() {
            override fun areItemsTheSame(
                oldItem: Category,
                newItem: Category
            ): Boolean {
                return oldItem.categoryName == newItem.categoryName
            }

            override fun areContentsTheSame(
                oldItem: Category,
                newItem: Category
            ): Boolean {
                return oldItem == newItem
            }

        }) {
    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): CategoryViewHolder {
        val binding = CategoryItemBinding.inflate(
            LayoutInflater.from(parent.context),
            parent, false
        )
        return CategoryViewHolder(binding)
    }

    override fun onBindViewHolder(
        holder: CategoryViewHolder,
        position: Int
    ) {
        holder.bind(getItem(position), position)
    }

    inner class CategoryViewHolder(private val binding: CategoryItemBinding) :
        RecyclerView.ViewHolder(binding.root) {
        fun bind(category: Category, position: Int) {
            with(binding) {
                textView.text = category.categoryName
                textViewSymbol.visibility = View.GONE
                root.setBackgroundResource(R.drawable.category_background)

                when (position) {
                    0 -> {
                        root.setBackgroundResource(R.drawable.all_category_background)
                    }

                    1 -> {
                        textViewSymbol.visibility = View.VISIBLE
                        textViewSymbol.setText(R.string.party_symbol)
                    }

                    2 -> {
                        textViewSymbol.visibility = View.VISIBLE
                        textViewSymbol.setText(R.string.camping_symbol)

                    }

                }
                root.setOnClickListener {
                    listener.onCategoryClick(category)
                }
            }
        }
    }
}

