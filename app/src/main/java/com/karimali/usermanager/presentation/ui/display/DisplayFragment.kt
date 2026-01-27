package com.karimali.usermanager.presentation.ui.display

import android.os.Bundle
import android.util.Log
import android.view.View
import android.widget.Toast
import androidx.fragment.app.viewModels
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import com.karimali.usermanager.R
import com.karimali.usermanager.core.models.ResultState
import com.karimali.usermanager.databinding.FragmentDisplayBinding
import com.karimali.usermanager.domain.entities.UserEntity
import com.karimali.usermanager.presentation.adapters.UsersAdapter
import com.karimali.usermanager.presentation.ui.base.BaseFragment
import com.karimali.usermanager.presentation.ui.base.BindingStrategy
import com.karimali.usermanager.presentation.viewmodels.DisplayViewModel
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.launch

@AndroidEntryPoint
class DisplayFragment : BaseFragment<FragmentDisplayBinding>(
    strategy = BindingStrategy.Bind(
        FragmentDisplayBinding::bind,
        R.layout.fragment_display
    )
) {

    private val displayViewModel: DisplayViewModel by viewModels()
    private lateinit var usersAdapter: UsersAdapter

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        bindingData()
        fetchUsers()
        setupRecycler()
        observeUsers()
    }

    private fun bindingData() {
        binding.apply {
            lifecycleOwner = viewLifecycleOwner
            viewmodel = displayViewModel
        }
    }

    private fun fetchUsers() {
        displayViewModel.fetchAllUsers()
    }

    private fun setupRecycler() {
        usersAdapter = UsersAdapter()
        binding.rvUsers.adapter = usersAdapter
    }

    private fun observeUsers() {
        viewLifecycleOwner.lifecycleScope.launch {
            viewLifecycleOwner.repeatOnLifecycle(Lifecycle.State.STARTED) {
                displayViewModel.userState.collect { state ->
                    Log.i("users state : ","$state")
                    when (state) {
                        is ResultState.Success -> showUsers(state.data ?: arrayListOf())
                        is ResultState.Error -> showError(state.error)
                        else -> Unit
                    }
                }
            }
        }
    }


    private fun showUsers(users: List<UserEntity>) {
        usersAdapter.submitList(users)
    }


    private fun showError(message: String) {
        Toast.makeText(requireContext(), message, Toast.LENGTH_SHORT).show()
    }
}