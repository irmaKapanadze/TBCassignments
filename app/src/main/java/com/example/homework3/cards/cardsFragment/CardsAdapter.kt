package com.example.homework3.cards.cardsFragment

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.example.homework3.databinding.MastercardItemBinding
import com.example.homework3.databinding.VisaCardItemBinding

interface SetOnCardListener {
    fun onCardLongClick(card: Card)
}

class CardsAdapter(private val listener: SetOnCardListener) :
    ListAdapter<Card, RecyclerView.ViewHolder>(diffUtil) {
    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): RecyclerView.ViewHolder {
        return if (viewType == 1) {
            VisaCardViewHolder(
                VisaCardItemBinding.inflate(
                    LayoutInflater.from(parent.context),
                    parent,
                    false
                )
            )
        } else {
            MastercardViewHolder(
                MastercardItemBinding.inflate(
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
            is VisaCardViewHolder -> holder.bind()
            is MastercardViewHolder -> holder.bind()
        }

    }

    override fun getItemViewType(position: Int): Int {
        return if (getItem(position).type == CardType.VISA) {
            1
        } else {
            2
        }
    }

    inner class VisaCardViewHolder(private val binding: VisaCardItemBinding) :
        RecyclerView.ViewHolder(binding.root) {
        fun bind() {
            val item = currentList[adapterPosition]
            with(binding) {
                cardNumber.text = item.formattedCardNumber
                cardHolderNameValue.text = item.cardHolderName
                expiration.text = item.date
            }
            binding.root.setOnLongClickListener {
                listener.onCardLongClick(item)
                true
            }
        }
    }

    inner class MastercardViewHolder(private val binding: MastercardItemBinding) :
        RecyclerView.ViewHolder(binding.root) {

        fun bind() {
            val item = currentList[adapterPosition]
            with(binding) {
                cardNumber.text = item.formattedCardNumber
                cardHolderNameValue.text = item.cardHolderName
                expiration.text = item.date
            }
            binding.root.setOnLongClickListener {
                listener.onCardLongClick(item)
                true
            }
        }
    }

    companion object {
        val diffUtil = object : DiffUtil.ItemCallback<Card>() {
            override fun areItemsTheSame(oldItem: Card, newItem: Card): Boolean {
                return oldItem.cardNumber == newItem.cardNumber
            }

            override fun areContentsTheSame(oldItem: Card, newItem: Card): Boolean {
                return oldItem == newItem
            }
        }
    }
}
