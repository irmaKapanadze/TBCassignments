package com.example.homework3.cards.infoFragment

import androidx.fragment.app.viewModels
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.homework3.base.BaseFragment
import com.example.homework3.databinding.FragmentCardsBinding
import kotlinx.coroutines.launch

class PersonalInfoFragment : BaseFragment<FragmentCardsBinding>(FragmentCardsBinding::inflate) {
    private val viewModel: CardsViewModel by viewModels()
    private lateinit var messagesAdapter: ChoosersAdapter
    private lateinit var inputsAdapter: InputsAdapter
    private lateinit var commonAdapter: CommonAdapter

    override fun bind() {
        inputsAdapter = InputsAdapter()
        messagesAdapter = ChoosersAdapter()
        commonAdapter = CommonAdapter(inputsAdapter, messagesAdapter)

        binding.commonRecycler.apply {
            adapter = commonAdapter
            layoutManager = LinearLayoutManager(requireContext())
        }
        commonAdapter.submitList(
            listOf(
                CommonItem.InputsSection,
                CommonItem.ChoosersSection
            )
        )
    }

    override fun listeners() {
        //...
    }

    override fun observes() {
        viewLifecycleOwner.lifecycleScope.launch {
            viewLifecycleOwner.repeatOnLifecycle(state = Lifecycle.State.STARTED) {

                launch {
                    viewModel.inputs.collect { inputList ->
                        inputsAdapter.submitList(inputList)
                    }
                }
                launch {
                    viewModel.choosers.collect { chooserList ->
                        messagesAdapter.submitList(chooserList)
                    }
                }
            }
        }
    }


}