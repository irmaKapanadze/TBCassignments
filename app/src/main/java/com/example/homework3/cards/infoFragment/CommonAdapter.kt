package com.example.homework3.cards.infoFragment

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.DiffUtil
import com.example.homework3.databinding.ItemsInputsSectionBinding
import com.example.homework3.databinding.ItemChoosersSectionBinding


sealed class CommonItem {
    object InputsSection : CommonItem()
    object ChoosersSection : CommonItem()
}

class CommonAdapter(
    private val inputsAdapter: InputsAdapter,
    private val choosersAdapter: ChoosersAdapter
) : ListAdapter<CommonItem, RecyclerView.ViewHolder>(DiffCallback()) {

    companion object {
        private const val TYPE_INPUTS = 0
        private const val TYPE_CHOOSERS = 1
    }

    override fun getItemViewType(position: Int): Int = when (getItem(position)) {
        is CommonItem.InputsSection -> TYPE_INPUTS
        is CommonItem.ChoosersSection -> TYPE_CHOOSERS
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): RecyclerView.ViewHolder {
        return when (viewType) {
            TYPE_INPUTS -> {
                val binding = ItemsInputsSectionBinding.inflate(
                    LayoutInflater.from(parent.context),
                    parent,
                    false
                )
                InputsViewHolder(binding)
            }

            else -> {
                val binding = ItemChoosersSectionBinding.inflate(
                    LayoutInflater.from(parent.context),
                    parent,
                    false
                )
                ChoosersViewHolder(binding)
            }
        }
    }

    override fun onBindViewHolder(holder: RecyclerView.ViewHolder, position: Int) {
        when (holder) {
            is InputsViewHolder -> holder.bind(inputsAdapter)
            is ChoosersViewHolder -> holder.bind(choosersAdapter)
        }
    }

    class InputsViewHolder(private val binding: ItemsInputsSectionBinding) :
        RecyclerView.ViewHolder(binding.root) {
        fun bind(adapter: InputsAdapter) {
            binding.innerInputsRecycler.apply {
                layoutManager = LinearLayoutManager(context)
                this.adapter = adapter
                isNestedScrollingEnabled = false
            }
        }
    }

    class ChoosersViewHolder(private val binding: ItemChoosersSectionBinding) :
        RecyclerView.ViewHolder(binding.root) {
        fun bind(adapter: ChoosersAdapter) {
            binding.innerChoosersRecycler.apply {
                layoutManager = LinearLayoutManager(context)
                this.adapter = adapter
                isNestedScrollingEnabled = false
            }
        }
    }

    class DiffCallback : DiffUtil.ItemCallback<CommonItem>() {
        override fun areItemsTheSame(oldItem: CommonItem, newItem: CommonItem) =
            oldItem::class == newItem::class

        override fun areContentsTheSame(oldItem: CommonItem, newItem: CommonItem) = true
    }
}