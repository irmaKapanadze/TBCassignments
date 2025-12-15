package com.example.tbc_projects.presentation.screen.bottom_nav_fragments.clothes_fragment.adapters

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.example.tbc_projects.databinding.ClothesItemBinding
import com.example.tbc_projects.presentation.screen.bottom_nav_fragments.clothes_fragment.models.ClothesModel

class ClothesAdapter: ListAdapter<ClothesModel, ClothesAdapter.ClothesViewHolder>(diffUtil){
    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int,
    ): ClothesViewHolder {
        val binding = ClothesItemBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )

        return ClothesViewHolder(binding)
    }

    override fun onBindViewHolder(
        holder: ClothesViewHolder,
        position: Int,
    ) {
        holder.bind()
    }

    inner class ClothesViewHolder(private val binding: ClothesItemBinding): RecyclerView.ViewHolder(binding.root){
        fun bind(){
            val item = getItem(adapterPosition)
            binding.name.text=item.name
            binding.category.text=item.category
            binding.description.text=item.description
        }
    }
    companion object{
        val diffUtil=object: DiffUtil.ItemCallback<ClothesModel>(){
            override fun areItemsTheSame(
                oldItem: ClothesModel,
                newItem: ClothesModel,
            ): Boolean {
                return oldItem.id==newItem.id
            }

            override fun areContentsTheSame(
                oldItem: ClothesModel,
                newItem: ClothesModel,
            ): Boolean {
                return oldItem==newItem
            }

        }
    }
}