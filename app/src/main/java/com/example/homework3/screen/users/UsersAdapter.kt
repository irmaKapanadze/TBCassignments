package com.example.homework3.screen.users

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.homework3.databinding.UserItemLayoutBinding
import com.example.homework3.manager.DataManager

class UsersAdapter(private val listener: OnUserActionsListener) :
    RecyclerView.Adapter<UsersAdapter.UserViewHolder>() {
    private val users = DataManager.userList

    interface OnUserActionsListener {
        fun onUserLongClick(user: Users)
    }

    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): UserViewHolder {
        return UserViewHolder(
            UserItemLayoutBinding.inflate(
                LayoutInflater.from(parent.context),
                parent,
                false
            )
        )
    }

    override fun onBindViewHolder(
        holder: UserViewHolder,
        position: Int
    ) {
        val user = users[position]
        holder.apply {
            bind(user)
            itemView.setOnLongClickListener {
                listener.onUserLongClick(user)
                true
            }
        }
    }

    fun updateData() {
        notifyDataSetChanged()
    }

    override fun getItemCount(): Int = users.size
    inner class UserViewHolder(private val binding: UserItemLayoutBinding) :
        RecyclerView.ViewHolder(binding.root) {
        fun bind(userItem: Users) = with(binding) {
            name.text = userItem.name
            lname.text = userItem.lastName
            age.text = userItem.age.toString()
            email.text = userItem.email

        }
    }
}