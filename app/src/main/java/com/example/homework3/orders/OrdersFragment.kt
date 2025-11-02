package com.example.homework3.orders

import androidx.recyclerview.widget.LinearLayoutManager
import com.example.homework3.base.BaseFragment
import com.example.homework3.databinding.FragmentOrdersBinding
import androidx.fragment.app.activityViewModels

class OrdersFragment : BaseFragment<FragmentOrdersBinding>(FragmentOrdersBinding::inflate),
    OrderItemClickListener {
    private val viewModel: OrdersViewModel by activityViewModels()
    private lateinit var ordersAdapter: OrdersAdapter
    override fun listeners() {
        with(binding) {
            activeButton.setOnClickListener {
                viewModel.filterByStatus(Status.ACTIVE)
            }
            completedButton.setOnClickListener {
                viewModel.filterByStatus(Status.COMPLETED)
            }
        }
    }

    override fun observe() {
        viewModel.filteredOrders.observe(viewLifecycleOwner) { orders ->
            ordersAdapter.submitList(orders)
        }
    }

    override fun bind() {
        ordersAdapter = OrdersAdapter(this)
        binding.ordersList.adapter = ordersAdapter
        binding.ordersList.layoutManager = LinearLayoutManager(requireContext())

    }

    override fun onOrderItemClicked(order: Order) {
        if (order.status == Status.COMPLETED && !order.isReviewed) {
            viewModel.selectOrderForReview(order.id)
            val reviewSheet = ReviewBottomSheet()
            reviewSheet.show(parentFragmentManager, "ReviewBottomSheetFragment")
        }
    }

}