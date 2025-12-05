package com.example.homework3.presentation.screen.adapters

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import coil.load
import com.example.homework3.R
import com.example.homework3.databinding.UserItemBinding
import com.example.homework3.presentation.screen.models.UserPresentation
import androidx.recyclerview.widget.DiffUtil
import com.example.homework3.presentation.screen.mapper.getDisplayLastActive

class UsersAdapter :
    ListAdapter<UserPresentation, UsersAdapter.UserViewHolder>(DiffCallback) {

    inner class UserViewHolder(private val binding: UserItemBinding) :
        RecyclerView.ViewHolder(binding.root) {
        fun bind() {
            val user=getItem(adapterPosition)
            with(binding) {
            actualId.text=user.id.toString()
            userFullName.text = user.fullName
            actualEmail.text = user.email
            userActivityStatus.text = user.lastActiveDescription
            lastActiveAt.text = user.getDisplayLastActive()

            binding.userPhoto.load(user.profileImageUrl) {
                placeholder(R.drawable.ic_launcher_background)
                error(R.drawable.ic_launcher_background)
                fallback(R.drawable.alert_error_svgrepo_com)
            }
        }
    }
}
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): UserViewHolder {
        val binding =
            UserItemBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return UserViewHolder(binding)
    }

    override fun onBindViewHolder(holder: UserViewHolder, position: Int) {
        holder.bind()
    }
    companion object DiffCallback : DiffUtil.ItemCallback<UserPresentation>() {
        override fun areItemsTheSame(
            oldItem: UserPresentation,
            newItem: UserPresentation
        ): Boolean = oldItem.id == newItem.id

        override fun areContentsTheSame(
            oldItem: UserPresentation,
            newItem: UserPresentation
        ): Boolean = oldItem == newItem
    }
}