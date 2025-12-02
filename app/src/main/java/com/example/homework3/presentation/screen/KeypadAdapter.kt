package com.example.homework3.presentation.screen

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.example.homework3.databinding.KeypadItemBinding
import com.example.homework3.presentation.screen.models.KeypadItem
import com.example.homework3.presentation.screen.models.KeypadTypes

class KeypadAdapter(
    private val onClick: (KeypadItem) -> Unit,
) : ListAdapter<KeypadItem, KeypadAdapter.ItemViewHolder>(diffUtil) {
    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int,
    ): ItemViewHolder {
        val binding = KeypadItemBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return ItemViewHolder(binding)
    }

    override fun onBindViewHolder(
        holder: ItemViewHolder,
        position: Int,
    ) {
        holder.bind()
    }

    inner class ItemViewHolder(
        private val binding: KeypadItemBinding,
    ) : RecyclerView.ViewHolder(binding.root) {
        fun bind() {
            val item = getItem(adapterPosition)
            with(binding) {
                if (item.type != KeypadTypes.DIGIT) {
                    symbol.visibility = View.VISIBLE
                    symbol.setImageResource(item.symbol!!)
                } else {
                    content.visibility = View.VISIBLE
                    content.text = item.digit.toString()
                }
                root.setOnClickListener {
                    onClick(item)
                }
            }
        }
    }

    companion object {
        private val diffUtil = object : DiffUtil.ItemCallback<KeypadItem>() {
            override fun areItemsTheSame(
                oldItem: KeypadItem,
                newItem: KeypadItem,
            ): Boolean = oldItem.id == newItem.id

            override fun areContentsTheSame(
                oldItem: KeypadItem,
                newItem: KeypadItem,
            ): Boolean = oldItem == newItem
        }
    }
}
