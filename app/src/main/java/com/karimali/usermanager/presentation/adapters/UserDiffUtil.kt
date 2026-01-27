package com.karimali.usermanager.presentation.adapters

import androidx.recyclerview.widget.DiffUtil
import com.karimali.usermanager.domain.entities.UserEntity

object UserDiffUtil : DiffUtil.ItemCallback<UserEntity>() {
    override fun areItemsTheSame(
        oldItem: UserEntity,
        newItem: UserEntity
    ): Boolean {
        return oldItem.id == newItem.id
    }

    override fun areContentsTheSame(
        oldItem: UserEntity,
        newItem: UserEntity
    ): Boolean {
        return oldItem == newItem
    }

}