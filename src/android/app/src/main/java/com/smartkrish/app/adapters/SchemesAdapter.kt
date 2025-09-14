package com.smartkrish.app.adapters

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.google.android.material.chip.Chip
import com.smartkrish.app.R
import com.smartkrish.app.models.Scheme

class SchemesAdapter(
    private val schemes: List<Scheme>,
    private val onItemClick: (Scheme) -> Unit
) : RecyclerView.Adapter<SchemesAdapter.SchemeViewHolder>() {

    class SchemeViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val title: TextView = itemView.findViewById(R.id.scheme_title)
        val description: TextView = itemView.findViewById(R.id.scheme_description)
        val benefit: TextView = itemView.findViewById(R.id.scheme_benefit)
        val eligibility: TextView = itemView.findViewById(R.id.scheme_eligibility)
        val statusChip: Chip = itemView.findViewById(R.id.scheme_status)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): SchemeViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_scheme, parent, false)
        return SchemeViewHolder(view)
    }

    override fun onBindViewHolder(holder: SchemeViewHolder, position: Int) {
        val scheme = schemes[position]
        
        holder.title.text = scheme.title
        holder.description.text = scheme.description
        holder.benefit.text = "Benefit: ${scheme.benefit}"
        holder.eligibility.text = "Eligibility: ${scheme.eligibility}"
        holder.statusChip.text = scheme.status
        
        // Set status chip color based on status
        when (scheme.status.lowercase()) {
            "active" -> {
                holder.statusChip.setChipBackgroundColorResource(R.color.success)
                holder.statusChip.setTextColor(holder.itemView.context.getColor(R.color.white))
            }
            "inactive" -> {
                holder.statusChip.setChipBackgroundColorResource(R.color.error)
                holder.statusChip.setTextColor(holder.itemView.context.getColor(R.color.white))
            }
            else -> {
                holder.statusChip.setChipBackgroundColorResource(R.color.warning)
                holder.statusChip.setTextColor(holder.itemView.context.getColor(R.color.black))
            }
        }
        
        holder.itemView.setOnClickListener {
            onItemClick(scheme)
        }
    }

    override fun getItemCount(): Int = schemes.size
}