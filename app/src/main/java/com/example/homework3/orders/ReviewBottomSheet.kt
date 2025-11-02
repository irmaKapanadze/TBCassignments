package com.example.homework3.orders

import com.google.android.material.bottomsheet.BottomSheetDialogFragment
import com.example.homework3.databinding.ReviewBottomSheetBinding
import android.view.LayoutInflater
import android.view.ViewGroup
import android.os.Bundle
import android.view.View
import com.example.homework3.R
import androidx.fragment.app.activityViewModels

class ReviewBottomSheet : BottomSheetDialogFragment() {
    private val viewModel: OrdersViewModel by activityViewModels()
    private var _binding: ReviewBottomSheetBinding? = null
    private val binding get() = _binding!!
    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = ReviewBottomSheetBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        viewModel.selectedOrderId.observe(viewLifecycleOwner) { orderId ->
            if (orderId != null) {
                val order = viewModel.getOrderById(orderId)
                order?.let {
                    with(binding.itemDesign) {
                        orderItemPhoto.setImageResource(it.photo)
                        name.text = getString(it.name)
                        price.text = getString(R.string.price, it.price)
                        status.text = it.status.toString()
                    }
                }
                setUpClickListeners(orderId)
            }
        }
    }

    private fun setUpClickListeners(orderId: Long) {
        with(binding) {
            submitButton.setOnClickListener {
                viewModel.markOrderAsReviewed(orderId)
                dismiss()
            }
            cancelButton.setOnClickListener {
                dismiss()
            }
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        viewModel.clearSelectedOrder()
        _binding = null
    }

}