package com.example.tbc_projects.presentation.screen.category.adapter

import android.util.Log
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.example.tbc_projects.databinding.CategoryItemBinding
import com.example.tbc_projects.presentation.screen.category.model.CategoryUi
import com.example.tbc_projects.R
import com.example.tbc_projects.presentation.extension.setVisible

class CategoryAdapter :
    ListAdapter<CategoryUi, CategoryAdapter.CategoryViewHolder>(DiffCallback) {

    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int,
    ): CategoryViewHolder {
        val binding = CategoryItemBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return CategoryViewHolder(binding)
    }

    override fun onBindViewHolder(
        holder: CategoryViewHolder,
        position: Int,
    ) {
        holder.bind()
    }

    inner class CategoryViewHolder(
        private val binding: CategoryItemBinding,
    ) : RecyclerView.ViewHolder(binding.root) {
        fun bind() = with(binding) {
            val item = getItem(adapterPosition)
            Log.d("DOT_TEST", "name=${item.name}, depth=${item.depth}")
            title.text = item.name
            if (item.depth == 0) {
                dotContainer.setVisible(false)
            } else {
                renderDots(item.depth)
            }
        }

        private fun renderDots(depth: Int) {
            binding.dotContainer.removeAllViews()
            val dotsCount = minOf(depth, 4)
            repeat(dotsCount) {
                val dot = LayoutInflater.from(binding.dotContainer.context)
                    .inflate(R.layout.item_dot, binding.dotContainer, false)
                binding.dotContainer.addView(dot)
            }
        }
    }

    private object DiffCallback : DiffUtil.ItemCallback<CategoryUi>() {
        override fun areItemsTheSame(
            oldItem: CategoryUi,
            newItem: CategoryUi,
        ): Boolean =
            oldItem.id == newItem.id

        override fun areContentsTheSame(
            oldItem: CategoryUi,
            newItem: CategoryUi,
        ): Boolean =
            oldItem == newItem
    }
}
