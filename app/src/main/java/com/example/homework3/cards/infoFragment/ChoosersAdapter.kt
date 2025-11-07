package com.example.homework3.cards.infoFragment

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.example.homework3.cards.infoFragment.ChoosersAdapter.VisaCardViewHolder
import com.example.homework3.databinding.ChooserItemBinding


class ChoosersAdapter : ListAdapter<Card, VisaCardViewHolder>(diffUtil) {
    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): VisaCardViewHolder {
        val binding = ChooserItemBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return VisaCardViewHolder(binding)
    }

    override fun onBindViewHolder(
        holder: VisaCardViewHolder,
        position: Int
    ) {
        holder.bind()
    }

    inner class VisaCardViewHolder(private val binding: ChooserItemBinding) :
        RecyclerView.ViewHolder(binding.root) {
        fun bind() {
            val item = currentList[adapterPosition]
            with(binding) {
                chooserEditText.hint = item.hint
                /*iconis load-is problemis mogvarebas ver vaswreb samwuxarod...dependencies wesit swori mqonda
                gamovasworeb chemtvis saxlshi
                icon.load(item.icon){
                    placeholder(R.drawable.ic_launcher_foreground)
                    error(R.drawable.ic_launcher_foreground)
                }*/
            }
        }
    }

    companion object {
        val diffUtil = object : DiffUtil.ItemCallback<Card>() {
            override fun areItemsTheSame(oldItem: Card, newItem: Card): Boolean {
                return oldItem.fieldType == newItem.fieldType
            }

            override fun areContentsTheSame(oldItem: Card, newItem: Card): Boolean {
                return oldItem == newItem
            }
        }
    }
}
