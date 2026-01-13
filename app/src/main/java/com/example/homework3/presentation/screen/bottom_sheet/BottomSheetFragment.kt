package com.example.homework3.presentation.screen.bottom_sheet

import com.example.homework3.databinding.BottomSheetLayoutBinding
import com.example.homework3.presentation.common.BaseBottomSheet

class BottomSheetFragment(
    private val onCameraClick: () -> Unit,
    private val onGalleryClick: () -> Unit,
    private val onUploadClick: () -> Unit,
) : BaseBottomSheet<BottomSheetLayoutBinding>(BottomSheetLayoutBinding::inflate) {
    override fun listeners() {
        with(binding) {
            takePictureButton.setOnClickListener {
                onCameraClick()
            }
            chooseFromGalleryButton.setOnClickListener {
                onGalleryClick()
            }
            uploadPicture.setOnClickListener {
                onUploadClick()
            }
        }
    }
}