package com.example.homework3.addresses

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.RecyclerView
import androidx.recyclerview.widget.ListAdapter
import com.example.homework3.addresses.add_user_fragment.GameItem
import com.example.homework3.databinding.GameItemBinding
import com.example.homework3.R
import com.example.homework3.addresses.add_user_fragment.ItemType
class GameAdapter(private val onItemClicked:(GameItem)->Unit) : ListAdapter<GameItem,GameAdapter.GameViewHolder>(diffUtil){
    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): GameViewHolder {
        val inflater= LayoutInflater.from(parent.context)
        val binding= GameItemBinding.inflate(inflater,parent,false)
        return GameViewHolder(binding)

    }

    override fun onBindViewHolder(holder: GameViewHolder, position: Int) {
        val item=getItem(position)
        holder.bind(item)
    }
    inner class GameViewHolder(private val binding: GameItemBinding) :
        RecyclerView.ViewHolder(binding.root) {
        fun bind(item:GameItem){
           if(item.type==ItemType.EMPTY){
               binding.icon.setImageDrawable(null)
           } else{
               val imageResource=when(item.type){
                   ItemType.X->R.drawable.baseline_close_24
                   ItemType.O->R.drawable.choose
                   else->0
               }
               binding.icon.setImageResource(imageResource)
           }
            itemView.setOnClickListener{
                if(item.type==ItemType.EMPTY) {
                    onItemClicked(item)
                }
            }
        }
    }

    companion object {
        private val diffUtil = object : DiffUtil.ItemCallback<GameItem>() {
            override fun areItemsTheSame(
                oldItem: GameItem,
                newItem: GameItem
            ): Boolean {
                return oldItem.id == newItem.id
            }

            override fun areContentsTheSame(
                oldItem: GameItem,
                newItem: GameItem
            ): Boolean {
                return oldItem == newItem
            }
        }
    }
}