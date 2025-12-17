package com.example.tbc_projects.presentation.screen.bottom_nav_fragments.clothes_fragment.adapters

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.example.tbc_projects.databinding.FilterItemBinding
import com.example.tbc_projects.presentation.screen.bottom_nav_fragments.clothes_fragment.models.CategoryUi

class CategoryAdapter(
    private val onClick: (CategoryUi) -> Unit,
) : ListAdapter<CategoryUi, CategoryAdapter.CategoryViewHolder>(DiffCallback) {

    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int,
    ): CategoryViewHolder {
        val binding = FilterItemBinding.inflate(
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
        private val binding: FilterItemBinding,
    ) : RecyclerView.ViewHolder(binding.root) {
        fun bind() = with(binding) {
            val item = getItem(adapterPosition)
            filterItemLayout.text = item.title
            root.setOnClickListener {
                onClick(item)
            }
        }
    }

    private object DiffCallback : DiffUtil.ItemCallback<CategoryUi>() {
        override fun areItemsTheSame(
            oldItem: CategoryUi,
            newItem: CategoryUi,
        ): Boolean =
            oldItem.category == newItem.category

        override fun areContentsTheSame(
            oldItem: CategoryUi,
            newItem: CategoryUi,
        ): Boolean =
            oldItem == newItem
    }
}