package com.example.homework3.presentation.chats

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import coil.load
import com.example.homework3.R
import com.example.homework3.data.network.models.ChatDto
import com.example.homework3.databinding.UserItemBinding

class ChatsAdapter : ListAdapter<ChatDto, ChatsAdapter.UserViewHolder>(diffUtil) {
    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): UserViewHolder {
        val layoutInflater = LayoutInflater.from(parent.context)
        val binding = UserItemBinding.inflate(layoutInflater, parent, false)
        return UserViewHolder(binding)
    }

    override fun onBindViewHolder(holder: UserViewHolder, position: Int) {
        holder.bind()
    }

    inner class UserViewHolder(private val binding: UserItemBinding) :
        RecyclerView.ViewHolder(binding.root) {
        fun bind() {
            val user = getItem(adapterPosition)
            with(binding) {
                userItemPhoto.load(user.image){
                    placeholder(R.drawable.ic_launcher_background)
                    error(R.drawable.ic_launcher_background)
                }
                userTextview.text = user.owner
                message.text = user.lastMessage
                time.text = user.lastActive
            }
        }
    }

    companion object {
        private val diffUtil = object : DiffUtil.ItemCallback<ChatDto>() {
            override fun areItemsTheSame(oldItem: ChatDto, newItem: ChatDto): Boolean {
                return oldItem.id == newItem.id
            }

            override fun areContentsTheSame(oldItem: ChatDto, newItem: ChatDto): Boolean {
                return oldItem == newItem
            }
        }
    }
}