package com.example.homework3.addresses.add_user_fragment

import androidx.navigation.fragment.findNavController
import com.example.homework3.base.BaseClass
import com.example.homework3.databinding.FragmentAddUserBinding
import androidx.navigation.fragment.navArgs
import com.example.homework3.R
import com.example.homework3.addresses.Address
import com.example.homework3.addresses.AddressViewModel
import com.example.homework3.showSnackBar
import androidx.fragment.app.activityViewModels

class AddUserFragment : BaseClass<FragmentAddUserBinding>(FragmentAddUserBinding::inflate) {
    private val args: AddUserFragmentArgs by navArgs()
    private val sharedViewModel: AddressViewModel by activityViewModels()
    override fun listeners() {
        binding.addUserButton.setOnClickListener {
            if (args.mode == "EDIT") {
                editUser()
            } else {
                addUser()
            }
        }
    }

    override fun bind() {

        if (args.mode == "EDIT") {
            binding.generalAddressEditText.setText(args.generalAddress)
            binding.addUserButton.text = requireContext().getString(R.string.edit_address)
        } else {
            binding.addUserButton.text = requireContext().getString(R.string.add_address)
        }
    }

    private fun editUser() {
        with(binding) {
            val generalAddress = generalAddressEditText.text.toString()
            val address = addAddressEditText.text.toString()
            if (address.isBlank() || generalAddress.isBlank()) {
                showSnackBar(getString(R.string.invalid_error))
                return
            }
            val userToUpdate = sharedViewModel.addressList.find {
                it.generalAddress == generalAddress
            }
            if (userToUpdate == null) {
                showSnackBar(getString(R.string.edit_error))
                return
            } else {
                userToUpdate.address = address
            }
            findNavController().popBackStack()
        }
    }

    private fun addUser() {
        with(binding) {
            val generalAddress = generalAddressEditText.text.toString()
            val address = addAddressEditText.text.toString()
            if (generalAddress.isBlank() || address.isBlank()) {
                showSnackBar(getString(R.string.invalid_error))
                return
            }
            if (sharedViewModel.addressList.any { it -> it.generalAddress == generalAddress }) {
                showSnackBar(getString(R.string.add_error))
                return
            }
            sharedViewModel.addressList.add(0, Address(R.drawable.vector, generalAddress, address))
            showSnackBar(getString(R.string.add_successful))
            findNavController().popBackStack()
        }
    }

}

