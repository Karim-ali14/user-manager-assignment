package com.karimali.usermanager.presentation.adapters

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.karimali.usermanager.R
import com.karimali.usermanager.databinding.ItemUserBinding
import com.karimali.usermanager.domain.entities.UserEntity

class UsersAdapter :
    ListAdapter<UserEntity, UsersAdapter.UserViewHolder>(UserDiffUtil) {

    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): UserViewHolder {
        val binding = ItemUserBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return UserViewHolder(binding)
    }

    override fun onBindViewHolder(holder: UserViewHolder, position: Int) {
        holder.bind(getItem(position))
    }

    class UserViewHolder(
        private val binding: ItemUserBinding
    ) : RecyclerView.ViewHolder(binding.root) {

        fun bind(user: UserEntity) = with(binding) {
            tvUserName.text = user.name
            tvUserJob.text = user.jobTitle
            tvUserAge.text = binding.root.context.getString(R.string.age_with_value, user.age)
            tvUserGender.text = binding.root.context.getString(R.string.gender_with_value, user.gender)
        }
    }
}
