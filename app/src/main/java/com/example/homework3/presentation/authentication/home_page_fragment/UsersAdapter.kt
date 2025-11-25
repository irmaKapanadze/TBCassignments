package com.example.homework3.presentation.authentication.home_page_fragment

import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.RecyclerView
import com.example.homework3.databinding.UserItemBinding
import android.view.LayoutInflater
import androidx.paging.PagingDataAdapter
import com.example.homework3.data.network.models.UserDto
import coil.load

class UsersAdapter : PagingDataAdapter<UserDto, UsersAdapter.UserViewHolder>(diffUtil) {
    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): UserViewHolder {
        val layoutInflater = LayoutInflater.from(parent.context)
        val binding = UserItemBinding.inflate(layoutInflater, parent, false)
        return UserViewHolder(binding)
    }

    override fun onBindViewHolder(holder: UsersAdapter.UserViewHolder, position: Int) {
        holder.bind()
    }

    inner class UserViewHolder(private val binding: UserItemBinding) :
        RecyclerView.ViewHolder(binding.root) {
        fun bind() {
            val user = getItem(adapterPosition)
            with(binding) {
                emailTextView.text = user?.email
                nameTextView.text = user?.firstName
                lnameTextView.text = user?.lastName
                avatar.load(user?.avatar)
            }
        }
    }

    companion object {
        private val diffUtil = object : DiffUtil.ItemCallback<UserDto>() {
            override fun areItemsTheSame(oldItem: UserDto, newItem: UserDto): Boolean {
                return oldItem.id == newItem.id
            }

            override fun areContentsTheSame(oldItem: UserDto, newItem: UserDto): Boolean {
                return oldItem == newItem
            }
        }
    }
}