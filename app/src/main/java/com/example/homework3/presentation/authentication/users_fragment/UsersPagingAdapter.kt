package com.example.homework3.presentation.authentication.users_fragment

import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.RecyclerView
import com.example.homework3.databinding.UserItemBinding
import android.view.LayoutInflater
import androidx.paging.PagingDataAdapter
import coil.load

class UsersPagingAdapter:
    PagingDataAdapter<UserModel.User, UsersPagingAdapter.UserViewHolder>(diffUtil) {
    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): UserViewHolder {
        val layoutInflater = LayoutInflater.from(parent.context)
        val binding = UserItemBinding.inflate(layoutInflater, parent, false)
        return UserViewHolder(binding)
    }

    override fun onBindViewHolder(holder: UsersPagingAdapter.UserViewHolder, position: Int) {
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
        private val diffUtil = object : DiffUtil.ItemCallback<UserModel.User>() {
            override fun areItemsTheSame(oldItem: UserModel.User, newItem: UserModel.User): Boolean {
                return oldItem.id == newItem.id
            }

            override fun areContentsTheSame(oldItem: UserModel.User, newItem: UserModel.User): Boolean {
                return oldItem == newItem
            }
        }
    }
}