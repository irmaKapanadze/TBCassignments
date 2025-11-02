package com.example.homework3.orders

import android.content.res.ColorStateList
import android.view.ViewGroup
import androidx.core.content.ContextCompat
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.RecyclerView
import com.example.homework3.databinding.OrderItemBinding
import com.example.homework3.orders.OrdersAdapter.OrdersViewHolder
import com.example.homework3.R
import android.view.View

interface OrderItemClickListener {
    fun onOrderItemClicked(order: Order)
}

class OrdersAdapter(private val listener: OrderItemClickListener) :
    ListAdapter<Order, OrdersViewHolder>(diffUtil) {
    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): OrdersViewHolder {
        val inflater = android.view.LayoutInflater.from(parent.context)
        val binding = OrderItemBinding.inflate(inflater, parent, false)
        return OrdersViewHolder(binding)
    }

    override fun onBindViewHolder(
        holder: OrdersViewHolder,
        position: Int
    ) {
        holder.bind()
    }

    inner class OrdersViewHolder(private val binding: OrderItemBinding) :
        RecyclerView.ViewHolder(binding.root) {
        fun bind() {
            val context = binding.root.context
            val item = getItem(position)
            with(binding) {
                orderItemPhoto.setImageResource(item.photo)
                name.setText(item.name)
                price.setText(context.getString(R.string.price, item.price))
                status.text = item.status.toString()
                val colorString = context.getString(item.color)
                details.setText(
                    context.getString(
                        R.string.color_quantity,
                        colorString,
                        item.quantity
                    )
                )
                when (item.color) {
                    R.string.pink -> colorPalette.backgroundTintList =
                        ColorStateList.valueOf(ContextCompat.getColor(context, R.color.pink))

                    R.string.brown -> colorPalette.backgroundTintList =
                        ColorStateList.valueOf(ContextCompat.getColor(context, R.color.brown))

                    R.string.white -> colorPalette.backgroundTintList =
                        ColorStateList.valueOf(ContextCompat.getColor(context, R.color.white))

                    R.string.gold -> colorPalette.backgroundTintList =
                        ColorStateList.valueOf(ContextCompat.getColor(context, R.color.gold))
                }
                when (item.status) {
                    Status.COMPLETED -> {
                        button.visibility = View.VISIBLE
                        if (item.isReviewed) {
                            button.setText(context.getString(R.string.buy_button))
                            button.isEnabled = false
                        } else {
                            button.setText(context.getString(R.string.button_text))
                            button.isEnabled = true
                        }
                    }

                    else -> {
                        button.visibility = View.GONE
                    }

                }
                button.setOnClickListener {
                    listener.onOrderItemClicked(item)
                }

            }
        }
    }

    companion object {
        val diffUtil = object : DiffUtil.ItemCallback<Order>() {
            override fun areItemsTheSame(oldItem: Order, newItem: Order): Boolean {
                return oldItem.id == newItem.id
            }

            override fun areContentsTheSame(oldItem: Order, newItem: Order): Boolean {
                return oldItem == newItem
            }
        }

    }
}