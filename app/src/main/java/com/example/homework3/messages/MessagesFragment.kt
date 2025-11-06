package com.example.homework3.messages

import androidx.recyclerview.widget.LinearLayoutManager
import com.example.homework3.base.BaseFragment
import com.example.homework3.databinding.FragmentMessagesBinding
import androidx.fragment.app.viewModels
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import com.google.android.material.snackbar.Snackbar
import kotlinx.coroutines.launch
import androidx.lifecycle.Lifecycle

class MessagesFragment : BaseFragment<FragmentMessagesBinding>(FragmentMessagesBinding::inflate) {
    private val viewModel: MessagesViewModel by viewModels()
    private lateinit var messagesAdapter: MessagesAdapter
    override fun bind() {
        messagesAdapter = MessagesAdapter()
        binding.messagesArea.adapter = messagesAdapter
        binding.messagesArea.layoutManager = LinearLayoutManager(requireContext()).apply {
            //ase gavakete,radgan motxovna iyo rom yoveli axali mesiji siis tavshi damateboda
            reverseLayout = true
            stackFromEnd = true
        }
    }

    override fun listeners() {
        binding.sendButton.setOnClickListener {
            val inputText = binding.inputArea.text.toString()
            if (inputText.isNotBlank()) {
                viewModel.addMessage(inputText)
                binding.inputArea.text!!.clear()
            } else {
                Snackbar.make(binding.root, "Please enter a message", Snackbar.LENGTH_SHORT).show()
            }
        }
    }

    override fun observes() {
        viewLifecycleOwner.lifecycleScope.launch {
            viewLifecycleOwner.repeatOnLifecycle((Lifecycle.State.STARTED)) {
                viewModel.messages.collect { messagesList ->
                    messagesAdapter.submitList(messagesList)
                }
            }
        }
    }

}