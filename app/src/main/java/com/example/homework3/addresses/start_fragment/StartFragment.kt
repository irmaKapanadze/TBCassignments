package com.example.homework3.addresses.start_fragment

import androidx.fragment.app.activityViewModels
import com.example.homework3.addresses.Address
import com.example.homework3.base.BaseClass
import com.example.homework3.databinding.FragmentStartBinding
import com.example.homework3.R
import com.example.homework3.addresses.AddUsersAdapter
import androidx.navigation.fragment.findNavController
import com.example.homework3.addresses.AddressViewModel

class StartFragment : BaseClass<FragmentStartBinding>(FragmentStartBinding::inflate) {
    private val sharedViewModel: AddressViewModel by activityViewModels()
    private lateinit var addressAdapter: AddUsersAdapter
    override fun listeners() {
        binding.addUserButton.setOnClickListener {
            findNavController().navigate(R.id.action_startFragment_to_addUserFragment)
        }
    }

    private fun handleChoiceClick(clickedAddress: Address) {
        val currentList = sharedViewModel.addressList
        val newList = currentList.map { addressInList ->
            val shouldBeSelected = addressInList.generalAddress == clickedAddress.generalAddress
            addressInList.copy(isSelected = shouldBeSelected)
        }
        sharedViewModel.updateAddressList(newList)
        addressAdapter.submitList(newList)
    }

    private fun handleEditClick(addressToEdit: Address) {
        val action = StartFragmentDirections.actionStartFragmentToAddUserFragment(
            mode = "EDIT",
            generalAddress = addressToEdit.generalAddress,
        )
        findNavController().navigate(action)
    }

    private fun handleDeleteClick(addressToDelete: Address) {
        val currentList = sharedViewModel.addressList
        val newList = currentList.filter {
            it.generalAddress != addressToDelete.generalAddress
        }
        sharedViewModel.updateAddressList(newList)
        addressAdapter.submitList(newList)
    }

    override fun bind() {
        setUpRecyclerView()
    }

    private fun setUpRecyclerView() {
        addressAdapter = AddUsersAdapter(
            { clickedAddress -> handleChoiceClick(clickedAddress) },
            { addressToEdit -> handleEditClick(addressToEdit) },
            { addressToDelete -> handleDeleteClick(addressToDelete) })
        binding.list.apply {
            adapter = addressAdapter
            layoutManager = androidx.recyclerview.widget.LinearLayoutManager(requireContext())
        }
        addressAdapter.submitList(sharedViewModel.addressList.toList())
    }

}