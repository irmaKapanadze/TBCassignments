package com.example.homework3.orders.details_fragment

import androidx.core.content.ContextCompat
import androidx.fragment.app.activityViewModels
import com.example.homework3.base.BaseClass
import com.example.homework3.databinding.FragmentDetailsBinding
import androidx.navigation.fragment.navArgs
import kotlin.getValue
import com.example.homework3.OrdersViewModel
import androidx.fragment.app.viewModels
import com.example.homework3.Order
import com.example.homework3.Status
import com.example.homework3.extensions.showSnackBar
import androidx.navigation.fragment.findNavController
import com.example.homework3.R
import kotlin.getValue

class DetailsFragment : BaseClass<FragmentDetailsBinding>(FragmentDetailsBinding::inflate){
    private val args: DetailsFragmentArgs by navArgs()
    private val viewModel:OrdersViewModel by activityViewModels()
    private lateinit var user:Order
    override fun listeners() {
        with(binding) {
            deliveredChange.setOnClickListener {
            if(user.status==Status.PENDING) {
                viewModel.updateUser(user.trackingNum.toString(),Status.DELIVERED)
                showSnackBar(getString(R.string.change_success))
                findNavController().previousBackStackEntry?.savedStateHandle?.set("success",true)
                findNavController().popBackStack()

            } else{
                showSnackBar(getString(R.string.change_error))
                findNavController().previousBackStackEntry?.savedStateHandle?.set("success",false)
                findNavController().popBackStack()
            }
            }
            canceledChange.setOnClickListener {
                if(user.status==Status.PENDING) {
                    viewModel.updateUser(user.trackingNum.toString(),Status.CANCELED)
                    showSnackBar(getString(R.string.change_success))
                    findNavController().previousBackStackEntry?.savedStateHandle?.set("success",true)
                    findNavController().popBackStack()

                } else{
                    showSnackBar(getString(R.string.change_error))
                    findNavController().previousBackStackEntry?.savedStateHandle?.set("success",false)
                    findNavController().popBackStack()
                }
            }
        }
    }

    override fun bind() {
        val orderToDisplay=viewModel.orders.find{
            it.trackingNum.toString()==args.objectToUpdate
        }
        user=orderToDisplay!!
        with(binding){
            title.text= getString(R.string.order_specific,user.number)
            trackingNumValue.text=getString(R.string.tracking_num_val,user.trackingNum)
            dateValue.text=user.getFormattedData()
            quantityVal.text=user.quantity.toString()
            subtotalValue.text=getString(R.string.subtotal_val,user.subtotal)
        }
    }

    override fun observeResult() {
        ///...
    }


}