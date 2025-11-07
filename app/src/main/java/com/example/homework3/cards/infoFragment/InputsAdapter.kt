package com.example.homework3.cards.infoFragment

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.example.homework3.databinding.InputItemBinding
class InputsAdapter : ListAdapter<Card, InputsAdapter.ChoosersViewHolder>(diffUtil) {
    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): ChoosersViewHolder {
        val binding = InputItemBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return ChoosersViewHolder(binding)
    }

    override fun onBindViewHolder(
        holder: ChoosersViewHolder,
        position: Int
    ) {
        holder.bind()
    }

    inner class ChoosersViewHolder(private val binding: InputItemBinding) :
        RecyclerView.ViewHolder(binding.root) {
        fun bind() {
            val item = currentList[adapterPosition]
            with(binding) {
                inputEditText.hint = item.hint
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
                return oldItem == newItem
            }

            override fun areContentsTheSame(oldItem: Card, newItem: Card): Boolean {
                return oldItem == newItem
            }
        }
    }
}