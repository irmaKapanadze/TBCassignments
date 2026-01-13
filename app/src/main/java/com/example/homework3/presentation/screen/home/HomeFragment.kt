package com.example.homework3.presentation.screen.home

import android.net.Uri
import androidx.activity.result.contract.ActivityResultContracts
import androidx.core.content.FileProvider
import androidx.fragment.app.viewModels
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import coil.load
import com.example.homework3.BuildConfig
import com.example.homework3.databinding.FragmentHomePageBinding
import com.example.homework3.presentation.common.BaseFragment
import com.example.homework3.presentation.extensions.setVisible
import com.example.homework3.presentation.extensions.showSnackBar
import com.example.homework3.presentation.screen.bottom_sheet.BottomSheetFragment
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.launch
import java.io.File
import com.example.homework3.R

@AndroidEntryPoint
class HomeFragment : BaseFragment<FragmentHomePageBinding>(FragmentHomePageBinding::inflate) {

    private val viewModel: HomeViewModel by viewModels()
    private var cameraTempUri: Uri? = null

    override fun listeners() {
        binding.button.setOnClickListener {
            viewModel.onEvent(HomeEvent.OnAddPictureClick)
        }
    }

    override fun observes() {
        observeState()
        observeSideEffects()
    }

    private fun observeState() {
        viewLifecycleOwner.lifecycleScope.launch {
            with(binding) {
                viewLifecycleOwner.repeatOnLifecycle(Lifecycle.State.STARTED) {
                    viewModel.state.collect { state ->
                        progressBar.setVisible(state.isLoading)
                        imageView.load(state.selectedImageUri) {
                            placeholder(R.drawable.ic_launcher_background)
                            error(R.drawable.ic_launcher_background)
                            crossfade(true)
                        }
                        state.uploadedUrl?.let {
                            binding.root.showSnackBar(
                                getString(R.string.upload_success)
                            )
                        }
                    }
                }
            }
        }
    }

    private fun observeSideEffects() {
        viewLifecycleOwner.lifecycleScope.launch {
            viewLifecycleOwner.repeatOnLifecycle(Lifecycle.State.STARTED) {
                viewModel.sideEffect.collect { effect ->
                    when (effect) {
                        HomeSideEffect.OpenPickImageBottomSheet -> openBottomSheet()
                        HomeSideEffect.LaunchCamera -> openCamera()
                        HomeSideEffect.LaunchGallery ->
                            pickFromGallery.launch(getString(R.string.mime_type_image))

                        is HomeSideEffect.ShowError ->
                            binding.root.showSnackBar(effect.error)
                    }
                }
            }
        }
    }

    private fun openBottomSheet() {
        BottomSheetFragment(
            onCameraClick = { viewModel.onEvent(HomeEvent.OnPickFromCamera) },
            onGalleryClick = { viewModel.onEvent(HomeEvent.OnPickFromGallery) },
            onUploadClick = { viewModel.onEvent(HomeEvent.OnUploadClick) }
        ).show(childFragmentManager, getString(R.string.bottom_sheet_tag))
    }

    private fun openCamera() {
        val tempFile = File(
            requireContext().cacheDir,
            getString(R.string.camera_file_name, System.currentTimeMillis())
        )
        cameraTempUri = FileProvider.getUriForFile(
            requireContext(),
            getString(
                R.string.fileprovider_format,
                BuildConfig.APPLICATION_ID
            ),
            tempFile
        )
        takePicture.launch(cameraTempUri)
    }

    private val takePicture =
        registerForActivityResult(ActivityResultContracts.TakePicture()) { success ->
            val uri = cameraTempUri
            if (success && uri != null) {
                viewModel.onEvent(HomeEvent.OnImagePicked(uri))
            }
        }
    private val pickFromGallery =
        registerForActivityResult(ActivityResultContracts.GetContent()) { uri ->
            if (uri != null) {
                viewModel.onEvent(HomeEvent.OnImagePicked(uri))
            }
        }
}

