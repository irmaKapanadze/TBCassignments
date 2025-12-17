package com.example.tbc_projects.presentation.screen.bottom_nav_fragments.clothes_fragment.adapters

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import coil.load
import com.example.tbc_projects.databinding.GarmentItemBinding
import com.example.tbc_projects.presentation.screen.bottom_nav_fragments.clothes_fragment.models.GarmentUi

class GarmentAdapter :
    ListAdapter<GarmentUi, GarmentAdapter.GarmentViewHolder>(DiffCallback) {

    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int,
    ): GarmentViewHolder {
        val binding = GarmentItemBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return GarmentViewHolder(binding)
    }

    override fun onBindViewHolder(
        holder: GarmentViewHolder,
        position: Int,
    ) {
        holder.bind()
    }

    inner class GarmentViewHolder(
        private val binding: GarmentItemBinding,
    ) : RecyclerView.ViewHolder(binding.root) {

        fun bind() = with(binding) {
            val item = getItem(adapterPosition)
            title.text = item.title
            description.text = item.description
            garmentPhoto.load(item.imageUrl) {
                placeholder(android.R.drawable.ic_menu_gallery)
                error(android.R.drawable.ic_menu_gallery)
            }

        }
    }

    private object DiffCallback : DiffUtil.ItemCallback<GarmentUi>() {
        override fun areItemsTheSame(
            oldItem: GarmentUi,
            newItem: GarmentUi,
        ): Boolean =
            oldItem.id == newItem.id

        override fun areContentsTheSame(
            oldItem: GarmentUi,
            newItem: GarmentUi,
        ): Boolean =
            oldItem == newItem
    }
}
