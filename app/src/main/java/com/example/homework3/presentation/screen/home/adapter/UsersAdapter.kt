package com.example.homework3.presentation.screen.home.adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.paging.PagingDataAdapter
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.RecyclerView
import coil.load
import com.example.homework3.R
import com.example.homework3.databinding.UserItemBinding
import com.example.homework3.presentation.screen.home.model.UserUi

class UsersAdapter :
    PagingDataAdapter<UserUi, UsersAdapter.UserViewHolder>(diffUtil) {
    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int,
    ): UserViewHolder {
        val layoutInflater = LayoutInflater.from(parent.context)
        val binding = UserItemBinding.inflate(layoutInflater, parent, false)
        return UserViewHolder(binding)
    }

    override fun onBindViewHolder(holder: UserViewHolder, position: Int) {
        holder.bind()
    }

    inner class UserViewHolder(
        private val binding: UserItemBinding,
    ) : RecyclerView.ViewHolder(binding.root) {

        fun bind() {
            val user = getItem(adapterPosition) ?: return

            with(binding) {
                emailTextView.text = user.email
                nameTextView.text = user.firstName
                lnameTextView.text = user.lastName

                avatar.load(user.avatar) {
                    placeholder(R.drawable.ic_launcher_background)
                    error(R.drawable.ic_launcher_background)
                }
            }
        }
    }

    companion object {
        private val diffUtil = object : DiffUtil.ItemCallback<UserUi>() {
            override fun areItemsTheSame(
                oldItem: UserUi,
                newItem: UserUi,
            ): Boolean {
                return oldItem.id == newItem.id
            }

            override fun areContentsTheSame(
                oldItem: UserUi,
                newItem: UserUi,
            ): Boolean {
                return oldItem == newItem
            }
        }
    }
}