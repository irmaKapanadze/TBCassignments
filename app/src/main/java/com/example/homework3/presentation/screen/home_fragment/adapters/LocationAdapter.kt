package com.example.homework3.presentation.screen.home_fragment.adapters

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import coil.load
import androidx.recyclerview.widget.DiffUtil
import com.example.homework3.R
import com.example.homework3.databinding.LocationItemBinding
import com.example.homework3.domain.models.Location

class LocationsListAdapter :
    ListAdapter<Location, LocationsListAdapter.LocationViewHolder>(DIFF_CALLBACK) {

    inner class LocationViewHolder(private val binding: LocationItemBinding) :
        RecyclerView.ViewHolder(binding.root) {

        fun bind() {
            val loc = getItem(adapterPosition)
            with(binding) {
                number.text = loc.altitude.toString()
                locationConcrete.text = loc.title
                location.text = loc.location
                image.load(loc.image) {
                    placeholder(R.mipmap.unknown_4)
                    error(R.mipmap.unknown_4)
                    fallback(R.mipmap.unknown_4)
                }
                val stars = listOf(
                    star1,
                    star2,
                    star3,
                    star4,
                    star5
                )
                stars.forEachIndexed { index, star ->
                    star.isSelected = index < loc.stars
                }
            }
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): LocationViewHolder {
        val binding =
            LocationItemBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return LocationViewHolder(binding)
    }

    override fun onBindViewHolder(holder: LocationViewHolder, position: Int) {
        holder.bind()
    }

    companion object {
        private val DIFF_CALLBACK = object : DiffUtil.ItemCallback<Location>() {
            override fun areItemsTheSame(oldItem: Location, newItem: Location): Boolean {
                return oldItem.title == newItem.title && oldItem.location == newItem.location
            }

            override fun areContentsTheSame(oldItem: Location, newItem: Location): Boolean {
                return oldItem == newItem
            }
        }
    }
}