package com.example.homework3.messages

import android.view.ViewGroup
import androidx.recyclerview.widget.ListAdapter
import android.view.LayoutInflater
import androidx.recyclerview.widget.DiffUtil
import com.example.homework3.databinding.MessageItemLeftBinding
import androidx.recyclerview.widget.RecyclerView
import com.example.homework3.databinding.MessageItemRightBinding


class MessagesAdapter : ListAdapter<Message, RecyclerView.ViewHolder>(diffUtil) {
    override fun getItemViewType(position: Int): Int {
        return if (position % 2 == 0) {
            RIGHT_VIEW_TYPE
        } else {
            LEFT_VIEW_TYPE
        }
    }

    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): RecyclerView.ViewHolder {
        return if (viewType == LEFT_VIEW_TYPE) {
            MessageLeftViewHolder(
                MessageItemLeftBinding.inflate(
                    LayoutInflater.from(parent.context),
                    parent,
                    false
                )
            )
        } else {
            MessageRightViewHolder(
                MessageItemRightBinding.inflate(
                    LayoutInflater.from(parent.context),
                    parent,
                    false
                )
            )
        }
    }

    override fun onBindViewHolder(
        holder: RecyclerView.ViewHolder,
        position: Int
    ) {
        when (holder) {
            is MessageLeftViewHolder -> holder.bind()
            is MessageRightViewHolder -> holder.bind()
        }
    }

    inner class MessageRightViewHolder(private val binding: MessageItemRightBinding) :
        RecyclerView.ViewHolder(binding.root) {
        fun bind() {
            val item = currentList[adapterPosition]
            with(binding) {
                messageTextArea.text = item.text
                date.text = item.getDate()
            }
        }
    }

    inner class MessageLeftViewHolder(private val binding: MessageItemLeftBinding) :
        RecyclerView.ViewHolder(binding.root) {
        fun bind() {
            val item = currentList[adapterPosition]
            with(binding) {
                messageText.text = item.text
                date.text = item.getDate()
            }
        }
    }

    companion object {
        private const val LEFT_VIEW_TYPE = 0
        private const val RIGHT_VIEW_TYPE = 1
        val diffUtil = object : DiffUtil.ItemCallback<Message>() {
            override fun areItemsTheSame(oldItem: Message, newItem: Message): Boolean {
                return oldItem.date == newItem.date
            }

            override fun areContentsTheSame(oldItem: Message, newItem: Message): Boolean {
                return oldItem.text == newItem.text
            }
        }
    }
}