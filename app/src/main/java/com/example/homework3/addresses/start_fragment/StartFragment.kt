package com.example.homework3.addresses.start_fragment


import com.example.homework3.base.BaseClass
import com.example.homework3.databinding.FragmentStartBinding
import com.example.homework3.R
import androidx.navigation.fragment.findNavController
import com.example.homework3.showSnackBar


class StartFragment : BaseClass<FragmentStartBinding>(FragmentStartBinding::inflate) {

    override fun listeners() {
        binding.addUserButton.setOnClickListener {
            findNavController().navigate(R.id.action_startFragment_to_gameFragment)
        }
    }

    override fun bind() {
    }
    private fun handleStartGameClick() {
        val boardSizeInput = binding.boardsizeInput.toString()

        if (boardSizeInput.isEmpty()) {
            showSnackBar("Empty input")
            return
        }
        val boardSize = boardSizeInput.toIntOrNull()

        if (boardSize == null || boardSize !in 9 until 26) {
           showSnackBar("invalid board size")
            return
        }
        val action =
            StartFragmentDirections.actionStartFragmentToGameFragment(boardSize = boardSize)
        findNavController().navigate(action)
    }

}