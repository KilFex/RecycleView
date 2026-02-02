package com.elmodevs.recyclerviewexample

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.elmodevs.recyclerviewexample.databinding.NameItemBinding

class NameAdapter(val data: List<NameDataItem>): RecyclerView.Adapter<NameItenViewHolder>() {



    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): NameItenViewHolder {
        val binding = NameItemBinding.inflate(LayoutInflater.from(parent.context), parent,false)
        return NameItenViewHolder(binding)
    }

    override fun getItemCount(): Int {
        return data.count()
    }

    override fun onBindViewHolder(holder: NameItenViewHolder, position: Int) {
        holder.binding.tvName.text= data[position].name
        holder.binding.switch1.isChecked= data[position].iSon
    }
}