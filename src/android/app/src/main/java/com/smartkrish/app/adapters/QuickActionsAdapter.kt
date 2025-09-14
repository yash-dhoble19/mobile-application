package com.smartkrish.app.adapters

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.smartkrish.app.R
import com.smartkrish.app.models.QuickAction

class QuickActionsAdapter(
    private val quickActions: List<QuickAction>,
    private val onItemClick: (QuickAction) -> Unit
) : RecyclerView.Adapter<QuickActionsAdapter.QuickActionViewHolder>() {

    class QuickActionViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val icon: ImageView = itemView.findViewById(R.id.quick_action_icon)
        val title: TextView = itemView.findViewById(R.id.quick_action_title)
        val description: TextView = itemView.findViewById(R.id.quick_action_description)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): QuickActionViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_quick_action, parent, false)
        return QuickActionViewHolder(view)
    }

    override fun onBindViewHolder(holder: QuickActionViewHolder, position: Int) {
        val quickAction = quickActions[position]
        
        holder.icon.setImageResource(quickAction.iconResource)
        holder.title.text = quickAction.title
        holder.description.text = quickAction.description
        
        holder.itemView.setOnClickListener {
            onItemClick(quickAction)
        }
    }

    override fun getItemCount(): Int = quickActions.size
}