package com.karimali.usermanager.presentation.ui.display

import android.os.Bundle
import android.util.Log
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.core.view.isVisible
import androidx.fragment.app.viewModels
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import com.karimali.usermanager.R
import com.karimali.usermanager.core.models.ResultState
import com.karimali.usermanager.core.utils.gone
import com.karimali.usermanager.core.utils.visible
import com.karimali.usermanager.databinding.FragmentDisplayBinding
import com.karimali.usermanager.databinding.FragmentInputBinding
import com.karimali.usermanager.databinding.FragmentInputBinding.bind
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

    private val viewModel: DisplayViewModel by viewModels()
    private lateinit var usersAdapter: UsersAdapter

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        fetchUsers()
        setupRecycler()
        observeUsers()
    }

    private fun fetchUsers() {
        viewModel.fetchAllUsers()
    }

    private fun setupRecycler() {
        usersAdapter = UsersAdapter()
        binding.rvUsers.adapter = usersAdapter
    }

    private fun observeUsers() {
        viewLifecycleOwner.lifecycleScope.launch {
            viewLifecycleOwner.repeatOnLifecycle(Lifecycle.State.STARTED) {
                viewModel.userState.collect { state ->
                    Log.i("users state : ","$state")
                    when (state) {
                        is ResultState.Loading -> showLoading()
                        is ResultState.Success -> showUsers(state.data ?: arrayListOf())
                        is ResultState.EmptyData -> showEmpty()
                        is ResultState.Error -> showError(state.error)
                        else -> Unit
                    }
                }
            }
        }
    }

    private fun showLoading() {
        binding.pbLoading.visible()
        binding.rvUsers.gone()
        binding.tvEmpty.gone()
    }

    private fun showUsers(users: List<UserEntity>) {
        binding.pbLoading.gone()
        binding.tvEmpty.gone()
        binding.rvUsers.visible()
        usersAdapter.submitList(users)
    }

    private fun showEmpty() {
        binding.pbLoading.gone()
        binding.rvUsers.gone()
        binding.tvEmpty.visible()
    }

    private fun showError(message: String) {
        binding.pbLoading.gone()
        Toast.makeText(requireContext(), message, Toast.LENGTH_SHORT).show()
    }
}