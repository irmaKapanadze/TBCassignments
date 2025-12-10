package com.example.homework3.presentation.screen.home_fragment.adapters

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import coil.load
import com.example.homework3.R
import com.example.homework3.databinding.StoryItemBinding
import com.example.homework3.presentation.screen.home_fragment.models.StoryPresentation

class StoriesAdapter : ListAdapter<StoryPresentation, StoriesAdapter.StoryViewHolder>(diffUtil) {
    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int,
    ): StoryViewHolder {
        val binding =
            StoryItemBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return StoryViewHolder(binding)
    }

    override fun onBindViewHolder(
        holder: StoryViewHolder,
        position: Int,
    ) {
        holder.bind()
    }

    inner class StoryViewHolder(private val binding: StoryItemBinding) :
        RecyclerView.ViewHolder(binding.root) {
        fun bind() = with(binding) {
            val user = getItem(adapterPosition)
            image.load(user.cover) {
                placeholder(R.drawable.ic_launcher_background)
                error(R.drawable.ic_launcher_background)
            }
            title.text = user.title
        }
    }

    companion object {
        private val diffUtil = object : DiffUtil.ItemCallback<StoryPresentation>() {
            override fun areItemsTheSame(
                oldItem: StoryPresentation,
                newItem: StoryPresentation,
            ): Boolean {
                return oldItem.id == newItem.id
            }

            override fun areContentsTheSame(
                oldItem: StoryPresentation,
                newItem: StoryPresentation,
            ): Boolean {
                return oldItem == newItem
            }
        }
    }
}