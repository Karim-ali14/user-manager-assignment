package com.karimali.usermanager.presentation.ui.input

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ArrayAdapter
import android.widget.Toast
import androidx.core.view.isVisible
import androidx.fragment.app.viewModels
import androidx.lifecycle.lifecycleScope
import com.karimali.usermanager.R
import com.karimali.usermanager.core.models.ResultState
import com.karimali.usermanager.databinding.FragmentInputBinding
import com.karimali.usermanager.presentation.ui.base.BaseFragment
import com.karimali.usermanager.presentation.ui.base.BindingStrategy
import com.karimali.usermanager.presentation.viewmodels.InputViewModel
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.launch

@AndroidEntryPoint
class InputFragment : BaseFragment<FragmentInputBinding>(
    strategy = BindingStrategy.Bind(
        FragmentInputBinding::bind,
        R.layout.fragment_input
    )
) {

    private val viewModel: InputViewModel by viewModels()

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        setupGenderDropdown()
        setupListeners()
        observeState()
    }

    private fun setupGenderDropdown() {
        val genders = listOf("Male", "Female")

        val adapter = ArrayAdapter(
            requireContext(),
            android.R.layout.simple_list_item_1,
            genders
        )

        binding.actvGender.setAdapter(adapter)
    }


    private fun setupListeners() {
        binding.btnSaveUser.setOnClickListener {
            val name = binding.etName.text.toString()
            val ageText = binding.etAge.text.toString()
            val job = binding.etJobTitle.text.toString()
            val gender = binding.actvGender.text.toString()

            if (validateInputs(name, ageText, job)) {
                viewModel.addUser(
                    name = name.trim(),
                    age = ageText.toInt(),
                    jobTitle = job.trim(),
                    gender = gender
                )
            }
        }

        binding.btnShowUser.setOnClickListener {
            navController.navigate(R.id.action_inputFragment_to_displayFragment)
        }
    }

    private fun observeState() {
        viewLifecycleOwner.lifecycleScope.launch {
            viewModel.insertState.collect { state ->
                when (state) {
                    is ResultState.Loading -> binding.pbLoading.isVisible = true
                    is ResultState.Success -> {
                        binding.pbLoading.isVisible = false
                        Toast.makeText(requireContext(), "User saved", Toast.LENGTH_SHORT).show()
                        clearFields()
                    }
                    is ResultState.Error -> {
                        binding.pbLoading.isVisible = false
                        Toast.makeText(requireContext(), state.error, Toast.LENGTH_SHORT).show()
                    }
                    else -> Unit
                }
            }
        }
    }

    private fun validateInputs(
        name: String,
        age: String,
        job: String
    ): Boolean {

        clearErrors()
        var isValid = true

        if (name.isBlank()) {
            binding.tilName.error = "Name is required"
            isValid = false
        }

        if (age.isBlank()) {
            binding.tilAge.error = "Age is required"
            isValid = false
        } else if (age.toIntOrNull() == null) {
            binding.etAge.error = "Invalid age"
            isValid = false
        }

        if (job.isBlank()) {
            binding.tilJobTitle.error = "Job title is required"
            isValid = false
        }

        if (binding.actvGender.text.isNullOrBlank()) {
            binding.tilGender.error = "Gender is required"
            isValid = false
        } else {
            binding.tilGender.error = null
        }

        return isValid
    }

    private fun clearErrors() = with(binding) {
        etName.error = null
        etAge.error = null
        etJobTitle.error = null
    }

    private fun clearFields() = with(binding) {
        etName.text = null
        etAge.text = null
        etJobTitle.text = null
        actvGender.text = null
    }
}