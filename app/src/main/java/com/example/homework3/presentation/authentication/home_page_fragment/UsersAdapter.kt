package com.example.homework3.presentation.authentication.home_page_fragment

import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import com.example.homework3.data.auth.models.User
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.example.homework3.databinding.UserItemBinding
import android.view.LayoutInflater

class UsersAdapter:ListAdapter<User,UsersAdapter.UserViewHolder>(diffUtil){
    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): UserViewHolder {
        val layoutInflater = LayoutInflater.from(parent.context)
        val binding = UserItemBinding.inflate(layoutInflater,parent,false)
        return UserViewHolder(binding)
    }
    override fun onBindViewHolder(holder: UsersAdapter.UserViewHolder, position: Int) {
        holder.bind()
    }
    inner class UserViewHolder(private val binding: UserItemBinding): RecyclerView.ViewHolder(binding.root){
        fun bind(){
            val user = getItem(adapterPosition)
            binding.emailTextView.text = user.email
        }
    }
    companion object{
     private val diffUtil = object : DiffUtil.ItemCallback<User>() {
         override fun areItemsTheSame(oldItem: User, newItem: User): Boolean {
             return oldItem.id == newItem.id
         }

         override fun areContentsTheSame(oldItem: User, newItem: User): Boolean {
           return oldItem == newItem
         }
     }
 }
}