package com.example.proyectofinalapp.adapter

import android.content.Intent
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.proyectofinalapp.databinding.ItemUserBinding
import com.example.proyectofinalapp.model.UserEntity
import com.example.proyectofinalapp.ui.DetailActivity

class UserAdapter(private val users: List<UserEntity>) : RecyclerView.Adapter<UserAdapter.UserViewHolder>() {

    class UserViewHolder(val binding: ItemUserBinding) : RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): UserViewHolder {
        val binding = ItemUserBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return UserViewHolder(binding)
    }

    override fun onBindViewHolder(holder: UserViewHolder, position: Int) {
        val user = users[position]
        holder.binding.tvName.text = user.name
        holder.binding.tvEmail.text = user.email


        holder.binding.root.setOnClickListener {
            val intent = Intent(holder.itemView.context, DetailActivity::class.java)

            intent.putExtra("EXTRA_NAME", user.name)
            intent.putExtra("EXTRA_EMAIL", user.email)
            intent.putExtra("EXTRA_PHONE", user.phone)

            holder.itemView.context.startActivity(intent)
        }
    }

    override fun getItemCount(): Int = users.size
}