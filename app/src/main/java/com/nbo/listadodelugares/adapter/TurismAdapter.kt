package com.nbo.listadodelugares.adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import androidx.recyclerview.widget.RecyclerView.ViewHolder
import com.bumptech.glide.Glide
import com.nbo.listadodelugares.R
import com.nbo.listadodelugares.databinding.ItemTurismBinding
import com.nbo.listadodelugares.model.Turism

class TurismAdapter(
    private val turismList: List<Turism>) : RecyclerView.Adapter<TurismAdapter.TurismViewHolder>() {

    private lateinit var binding: ItemTurismBinding
    var onClick: ((Int) -> Unit)? = null

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): TurismViewHolder {
        binding = ItemTurismBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return TurismViewHolder(binding)
    }

    override fun getItemCount(): Int = turismList.size

    override fun onBindViewHolder(holder: TurismViewHolder, position: Int) {
        holder.onBind(turismList[position])
    }

    inner class TurismViewHolder(private val binding: ItemTurismBinding) : ViewHolder(binding.root){
        fun onBind(turism: Turism){
            with(binding) {
                turism.run {
                    textViewTurismName.text = turism.name
                    textViewTurismAttention.text= turism.coord
                    Glide.with(imageViewTurism.context)
                        .load(turism.photo) 
                        .centerCrop()
                        .error(R.drawable.baseline_error_outline_24)
                        .into(binding.imageViewTurism)
                }

            }

            binding.clTurism.setOnClickListener {
                onClick?.invoke(turism.id)
            }
        }
    }
}
