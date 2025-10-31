package com.example.homework3.orders

import android.view.LayoutInflater
import android.view.ViewGroup
import com.example.homework3.Order
import androidx.recyclerview.widget.ListAdapter
import com.example.homework3.databinding.OrderItemBinding
import androidx.recyclerview.widget.RecyclerView
import androidx.recyclerview.widget.DiffUtil
import com.example.homework3.R


class OrdersAdapter(private val onItemClicked:(Order)->Unit) : ListAdapter<Order, OrdersAdapter.OrdersViewHolder>(diffUtil) {
    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): OrdersViewHolder {
        val binding=OrderItemBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
       return OrdersViewHolder(binding)
    }

    override fun onBindViewHolder(
        holder: OrdersViewHolder,
        position: Int
    ) {
        val currentObject=getItem(position)
        holder.bind(currentObject,onItemClicked)
    }


    inner class OrdersViewHolder(private val binding:OrderItemBinding):
        RecyclerView.ViewHolder(binding.root){
        fun bind(order:Order,onItemClicked:(Order)->Unit){
            val context=binding.root.context
             with(binding){
            orderSpecific.text=context.getString(R.string.order_specific,order.number)
            trackingNumValue.text=context.getString(R.string.tracking_num_val,order.trackingNum)
            date.text=order.getFormattedData()
            quantityValue.text=order.quantity.toString()
            status.text=order.status.statusValue
            subtotalValue.text=context.getString(R.string.subtotal_val,order.subtotal)
            binding.detailsButton.setOnClickListener {
                onItemClicked(order)
            }
        }
        }
        }

    companion object{
        val diffUtil=object:DiffUtil.ItemCallback<Order>(){
            override fun areItemsTheSame(
                oldItem: Order,
                newItem: Order): Boolean {
               return oldItem.trackingNum==newItem.trackingNum
            }

            override fun areContentsTheSame(
                oldItem: Order,
                newItem: Order): Boolean {
                return oldItem==newItem
            }
        }
    }
}
