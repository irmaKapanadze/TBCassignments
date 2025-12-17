package com.example.tbc_projects.presentation.screen.bottom_nav_fragments.clothes_fragment.adapters

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.example.tbc_projects.databinding.FilterItemBinding
import com.example.tbc_projects.presentation.screen.bottom_nav_fragments.clothes_fragment.models.StyleUi

class StyleAdapter(
    private val onClick: (StyleUi) -> Unit
) : ListAdapter<StyleUi, StyleAdapter.StyleViewHolder>(DiffCallback) {

    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): StyleViewHolder {
        val binding = FilterItemBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return StyleViewHolder(binding)
    }

    override fun onBindViewHolder(
        holder: StyleViewHolder,
        position: Int
    ) {
        holder.bind()
    }

    inner class StyleViewHolder(
        private val binding: FilterItemBinding
    ) : RecyclerView.ViewHolder(binding.root) {
        fun bind()=with(binding){
            val item = getItem(adapterPosition)
            filterItemLayout.text = item.title
            root.isSelected = item.isSelected
            root.setOnClickListener {
                onClick(item)
            }
        }
    }

    private object DiffCallback : DiffUtil.ItemCallback<StyleUi>() {
        override fun areItemsTheSame(
            oldItem: StyleUi,
            newItem: StyleUi
        ): Boolean =
            oldItem.style == newItem.style

        override fun areContentsTheSame(
            oldItem: StyleUi,
            newItem: StyleUi
        ): Boolean =
            oldItem == newItem
    }
}
