package com.example.homework3.cards.cardsFragment

import androidx.fragment.app.viewModels
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.homework3.R
import com.example.homework3.base.BaseFragment
import com.example.homework3.cards.bottomSheet.BottomSheet
import com.example.homework3.databinding.FragmentCardsBinding
import kotlinx.coroutines.launch

class CardsFragment : BaseFragment<FragmentCardsBinding>(FragmentCardsBinding::inflate),
    SetOnCardListener {
    private val viewModel: CardsViewModel by viewModels()
    private lateinit var messagesAdapter: CardsAdapter
    override fun bind() {
        messagesAdapter = CardsAdapter(this)
        binding.cardList.apply {
            adapter = messagesAdapter
            layoutManager =
                LinearLayoutManager(requireContext(), LinearLayoutManager.HORIZONTAL, false)
        }
        messagesAdapter.submitList(viewModel.cards.value)
    }

    override fun listeners() {
        binding.addPlusButton.setOnClickListener {
            findNavController().navigate(R.id.action_messagesFragment_to_addNewCardFragment)
        }
    }

    override fun observes() {
        viewLifecycleOwner.lifecycleScope.launch {
            viewLifecycleOwner.repeatOnLifecycle(state = Lifecycle.State.STARTED) {
                viewModel.cards.collect { cardsList ->
                    messagesAdapter.submitList(cardsList)
                }
            }
        }
    }

    override fun onCardLongClick(card: Card) {
        val bottomSheet = BottomSheet()
        bottomSheet.show(childFragmentManager, "BottomSheetDialog")
    }
}