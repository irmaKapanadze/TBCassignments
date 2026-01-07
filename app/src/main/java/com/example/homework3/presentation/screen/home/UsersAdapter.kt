package com.example.homework3.presentation.screen.home

/*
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
}*/