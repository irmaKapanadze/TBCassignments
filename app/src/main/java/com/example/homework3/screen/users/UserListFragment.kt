package com.example.homework3.screen.users

import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.homework3.common.BaseFragment
import com.example.homework3.databinding.FragmentUserListBinding

class UserListFragment : BaseFragment<FragmentUserListBinding>(FragmentUserListBinding::inflate),
    UsersAdapter.OnUserActionsListener {
    private lateinit var usersAdapter: UsersAdapter
    override fun onResume() {
        super.onResume()
        usersAdapter.updateData()
    }

    override fun listeners() {
        binding.backButton.setOnClickListener {
            findNavController().popBackStack()
        }
    }

    override fun clearInput() {
        TODO("Not yet implemented")
    }

    override fun bind() {
        setUpAdapter()
    }

    private fun setUpAdapter() = with(binding) {
        usersAdapter = UsersAdapter(this@UserListFragment)
        listRecycler.apply {
            layoutManager = LinearLayoutManager(context, LinearLayoutManager.VERTICAL, false)
            adapter = usersAdapter
        }
    }

    override fun onUserLongClick(user: Users) {
        val action = UserListFragmentDirections.actionUserListFragmentToAddUserFragment(
            isUpdateMode = true,
            userToUpdate = user
        )
        findNavController().navigate(action)
    }
}