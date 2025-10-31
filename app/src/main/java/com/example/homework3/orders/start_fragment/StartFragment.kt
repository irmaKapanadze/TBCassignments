package com.example.homework3.orders.start_fragment

import androidx.recyclerview.widget.LinearLayoutManager
import com.example.homework3.OrdersViewModel
import com.example.homework3.base.BaseClass
import com.example.homework3.databinding.FragmentStartBinding
import com.example.homework3.orders.OrdersAdapter
import com.example.homework3.orders.FilterClickListener
import com.example.homework3.orders.FiltersAdapter
import com.example.homework3.Status
import androidx.navigation.fragment.navArgs
import androidx.navigation.fragment.findNavController
import androidx.fragment.app.activityViewModels

class StartFragment : BaseClass<FragmentStartBinding>(FragmentStartBinding::inflate),FilterClickListener {
private val args: StartFragmentArgs by navArgs()
private val viewModel:OrdersViewModel by activityViewModels()
private val ordersAdapter=OrdersAdapter { order ->
    val action =
        StartFragmentDirections.actionStartFragmentToDetailsFragment(order.trackingNum.toString())
    findNavController().navigate(action)
}
    override fun listeners() {
   //............
    }
    override fun bind() {
        val filtersAdapter = FiltersAdapter(this)
        (binding.filterList).apply{
            adapter = filtersAdapter
            layoutManager = LinearLayoutManager(requireContext(), LinearLayoutManager.HORIZONTAL, false)
        }
        filtersAdapter.submitList(viewModel.filters)
        binding.orderList.apply {
            adapter = ordersAdapter
            layoutManager = LinearLayoutManager(requireContext())
        }
        ordersAdapter.submitList(viewModel.orders)

    }

     override fun observeResult() {
        val savedStateHandle = findNavController().currentBackStackEntry?.savedStateHandle
        if (savedStateHandle?.contains("success") == true) {
            val success = savedStateHandle.get<Boolean>("success")
            if (success == true) {
                ordersAdapter.submitList(viewModel.orders.toList())
                savedStateHandle.remove<Boolean>("success")
            }
        }
    }

    override fun clickItem(filter: Status){
        val filteredOrders=viewModel.orders.filter{
            it.status==filter
        }
        ordersAdapter.submitList(filteredOrders)
    }
}