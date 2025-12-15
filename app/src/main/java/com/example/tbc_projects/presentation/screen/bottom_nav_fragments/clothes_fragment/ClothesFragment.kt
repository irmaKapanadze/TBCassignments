package com.example.tbc_projects.presentation.screen.bottom_nav_fragments.clothes_fragment

import com.example.tbc_projects.presentation.screen.bottom_nav_fragments.clothes_fragment.adapters.ClothesAdapter
import com.example.tbc_projects.presentation.screen.bottom_nav_fragments.clothes_fragment.models.ClothesModel
import com.example.tbc_projects.databinding.FragmentClothesBinding
import com.example.tbc_projects.presentation.common.BaseFragment
import com.google.firebase.firestore.FirebaseFirestore

class ClothesFragment : BaseFragment<FragmentClothesBinding>(FragmentClothesBinding::inflate) {
    private val firestore = FirebaseFirestore.getInstance()
    private val clothesList = mutableListOf<ClothesModel>()
    private lateinit var adapter: ClothesAdapter
    /*override fun bind() {
        adapter = ClothesAdapter()
        binding.recyclerView.adapter = adapter
        binding.recyclerView.layoutManager = LinearLayoutManager(requireContext())

    }*/

    override fun observes() {
        //...
    }

    override fun bind() {
        //...
    }

    /*override fun listeners() {
        binding.walkActivity.setOnClickListener { loadFilteredClothes() }
        binding.commuteActivity.setOnClickListener { loadFilteredClothes() }
        binding.work.setOnClickListener { loadFilteredClothes() }
        binding.formal.setOnClickListener { loadFilteredClothes() }
        binding.casual.setOnClickListener { loadFilteredClothes() }
    }
    private fun loadFilteredClothes() {

        val selectedActivity = when {
            binding.walkActivity.isChecked -> "walking"
            binding.commuteActivity.isChecked -> "commute"
            binding.work.isChecked -> "working"
            else -> ""
        }

        val selectedFormality = when {
            binding.formal.isChecked -> "formal"
            binding.casual.isChecked -> "casual"
            else -> ""
        }

        if (selectedActivity.isEmpty() || selectedFormality.isEmpty()) {
            Toast.makeText(requireContext(), "Pick activity & formality", Toast.LENGTH_SHORT).show()
            return
        }

        firestore.collection("clothes")
            .whereEqualTo("activity", selectedActivity)
            .whereEqualTo("formality", selectedFormality)
            .get()
            .addOnSuccessListener { result ->

                val list = result.documents.map { doc ->
                    doc.toObject(ClothesModel::class.java)!!.copy(id = doc.id)
                }

                adapter.submitList(list)

                Toast.makeText(requireContext(), "Loaded ${list.size} items", Toast.LENGTH_SHORT).show()
            }
            .addOnFailureListener {
                Toast.makeText(requireContext(), "Error: ${it.message}", Toast.LENGTH_SHORT).show()
            }
    }*/
}