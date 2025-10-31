package com.example.homework3.orders

import android.view.ViewGroup
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.RecyclerView
import com.example.homework3.Status
import com.example.homework3.databinding.FilterItemBinding
import android.view.LayoutInflater
import androidx.core.content.ContextCompat
import com.example.homework3.R

interface FilterClickListener{
    fun clickItem(filter:Status)
}
class FiltersAdapter(private val listener:FilterClickListener):ListAdapter<Status,FiltersAdapter.FiltersViewHolder>(diffUtil) {
    private var selectedPosition=RecyclerView.NO_POSITION
    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): FiltersViewHolder {
        val binding=FilterItemBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return FiltersViewHolder(binding)
    }

    override fun onBindViewHolder(
        holder: FiltersViewHolder,
        position: Int
    ) {
        val currentObject=getItem(position)
        holder.bind(currentObject,position)
    }

    inner class FiltersViewHolder(private val binding: FilterItemBinding)
        : RecyclerView.ViewHolder(binding.root){

         fun bind (filter:Status,position:Int){
         with(binding){
             filterText.text=filter.statusValue
             if(position==selectedPosition){
                 filterItem.setCardBackgroundColor(ContextCompat.getColor(root.context,R.color.filter_item_color))
                 filterText.setTextColor(ContextCompat.getColor(root.context,R.color.white))
             } else{
                 filterItem.setCardBackgroundColor(ContextCompat.getColor(root.context,R.color.white))
                 filterText.setTextColor(ContextCompat.getColor(root.context,R.color.black))
             }
             root.setOnClickListener{
                 listener.clickItem(filter)
                 if(selectedPosition!= RecyclerView.NO_POSITION){
                     notifyItemChanged(selectedPosition)
                 }
                 selectedPosition=adapterPosition
                 notifyItemChanged(selectedPosition)
             }
         }
        }
    }
    companion object{
        val diffUtil=object: DiffUtil.ItemCallback<Status>(){
            override fun areItemsTheSame(
                oldItem: Status,
                newItem: Status
            ): Boolean{
                return oldItem==newItem
            }

            override fun areContentsTheSame(
                oldItem: Status,
                newItem: Status
            ): Boolean {
                return oldItem==newItem
            }
        }
    }
}