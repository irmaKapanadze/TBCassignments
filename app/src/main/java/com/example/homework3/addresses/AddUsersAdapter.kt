package com.example.homework3.addresses

import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.example.homework3.databinding.AddressItemBinding
import android.view.LayoutInflater


class AddUsersAdapter(
    private val onChoiceClicked: (Address) -> Unit,
    private val onEditClicked: (Address) -> Unit,
    private val onLongClicked: (Address) -> Unit
) : ListAdapter<Address, AddUsersAdapter.AddUserViewHolder>(diffUtil) {
    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): AddUserViewHolder {
        val binding = AddressItemBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return AddUserViewHolder(binding)
    }

    override fun onBindViewHolder(
        holder: AddUserViewHolder,
        position: Int
    ) {
        val currentItem = getItem(position)
        if (currentItem != null) {
            holder.bind(currentItem)
        }
    }

    inner class AddUserViewHolder(private val binding: AddressItemBinding) :
        RecyclerView.ViewHolder(binding.root) {
        init {
            with(binding) {
                choiceButton.setOnClickListener {
                    val position = adapterPosition
                    if (position != RecyclerView.NO_POSITION) {
                        onChoiceClicked(getItem(position))
                    }
                }
                editButton.setOnClickListener {
                    val position = adapterPosition
                    if (position != RecyclerView.NO_POSITION) {
                        onEditClicked(getItem(position))
                    }
                }
            }
        }

        fun bind(addressItem: Address) =
            with(binding) {
                addressIcon.setImageResource(addressItem.icon)
                addressGeneral.text = addressItem.generalAddress
                address.text = addressItem.address
                choiceButton.isSelected = addressItem.isSelected
                editButton.isEnabled = addressItem.isSelected
                itemView.setOnLongClickListener {
                    onLongClicked(addressItem)
                    true
                }
            }
    }


    companion object {
        private val diffUtil = object : DiffUtil.ItemCallback<Address>() {
            override fun areItemsTheSame(
                oldItem: Address,
                newItem: Address
            ): Boolean {
                return oldItem.generalAddress == newItem.generalAddress
            }

            override fun areContentsTheSame(
                oldItem: Address,
                newItem: Address
            ): Boolean {
                return oldItem == newItem
            }
        }
    }
}