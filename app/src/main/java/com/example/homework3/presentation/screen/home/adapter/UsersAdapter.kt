package com.example.homework3.presentation.screen.home.adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.example.homework3.databinding.UserItemBinding
import com.example.homework3.presentation.screen.home.model.UserUi

class UsersAdapter : ListAdapter<UserUi, UsersAdapter.UserViewHolder>(diffUtil) {

    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int,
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
            with(binding) {
                val user = getItem(adapterPosition)
                emailTextView.text = user.email
                f.text = user.firstName
                binding.lastNameTextView.text = user.lastName
            }
        }
    }

    companion object {
        private val diffUtil = object : DiffUtil.ItemCallback<UserUi>() {
            override fun areItemsTheSame(oldItem: UserUi, newItem: UserUi): Boolean {
                return oldItem.id == newItem.id
            }

            override fun areContentsTheSame(oldItem: UserUi, newItem: UserUi): Boolean {
                return oldItem == newItem
            }
        }
    }
}