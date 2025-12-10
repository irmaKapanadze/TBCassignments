package com.example.homework3.presentation.screen.home_fragment.adapters

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.RecyclerView
import coil.load
import com.example.homework3.R
import com.example.homework3.databinding.PostItemBinding
import com.example.homework3.presentation.extensions.setVisible
import com.example.homework3.presentation.extensions.toPostDateFormat
import com.example.homework3.presentation.screen.home_fragment.models.PostPresentation

class PostsAdapter : ListAdapter<PostPresentation, PostsAdapter.PostViewHolder>(diffUtil) {
    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int,
    ): PostViewHolder {
        val binding = PostItemBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return PostViewHolder(binding)
    }

    override fun onBindViewHolder(
        holder: PostViewHolder,
        position: Int,
    ) {
        holder.bind()
    }

    inner class PostViewHolder(private val binding: PostItemBinding) :
        RecyclerView.ViewHolder(binding.root) {
        fun bind() = with(binding) {
            val user = getItem(adapterPosition)
            avatar.shapeAppearanceModel = avatar.shapeAppearanceModel
                .toBuilder()
                .setAllCornerSizes(50f)
                .build()
            avatar.load(user.avatar) {
                placeholder(R.drawable.ic_launcher_background)
                error(R.drawable.ic_launcher_background)
            }
            val list = user.images
            fullName.text =
                root.context.getString(R.string.full_name, user.firstName, user.lastName)
            date.text = user.postDate.toPostDateFormat()
            postDescription.text = user.postDesc
            imagesContainer.setVisible(list.isNotEmpty())
            imagesLayout.img1.setVisible(false)
            imagesLayout.img2.setVisible(false)
            imagesLayout.img3.setVisible(false)
            imagesLayout.rightColumn.setVisible(false)

            when (list.size) {

                1 -> {
                    imagesLayout.img1.setVisible(true)
                    imagesLayout.img1.load(list[0])
                }

                2 -> {
                    imagesLayout.img1.setVisible(true)
                    imagesLayout.rightColumn.setVisible(true)

                    imagesLayout.img1.load(list[0])
                    imagesLayout.img2.setVisible(true)
                    imagesLayout.img2.load(list[1])
                }

                3 -> {
                    imagesLayout.img1.setVisible(true)
                    imagesLayout.rightColumn.setVisible(true)

                    imagesLayout.img1.load(list[0])
                    imagesLayout.img2.setVisible(true)
                    imagesLayout.img2.load(list[1])
                    imagesLayout.img3.setVisible(true)
                    imagesLayout.img3.load(list[2])
                }

                else -> {
                    if (list.isNotEmpty()) {
                        imagesLayout.rightColumn.setVisible(true)

                        imagesLayout.img1.setVisible(true)
                        imagesLayout.img1.load(list[0])

                        imagesLayout.img2.setVisible(true)
                        imagesLayout.img2.load(list[1])

                        imagesLayout.img3.setVisible(true)
                        imagesLayout.img3.load(list[2])
                    }
                }
            }
            commentsNum.text = root.context.getString(R.string.comments, user.commentsCount)
            likesNum.text = root.context.getString(R.string.likes, user.likesCount)
            if (user.canComment) {
                writeComment.isEnabled = false
            }
        }
    }

    companion object {
        private val diffUtil = object : DiffUtil.ItemCallback<PostPresentation>() {
            override fun areItemsTheSame(
                oldItem: PostPresentation,
                newItem: PostPresentation,
            ): Boolean {
                return oldItem.id == newItem.id
            }

            override fun areContentsTheSame(
                oldItem: PostPresentation,
                newItem: PostPresentation,
            ): Boolean {
                return oldItem == newItem
            }
        }
    }
}