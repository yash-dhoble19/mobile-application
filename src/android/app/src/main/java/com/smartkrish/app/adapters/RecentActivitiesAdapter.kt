package com.smartkrish.app.adapters

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.smartkrish.app.R
import com.smartkrish.app.models.RecentActivity

class RecentActivitiesAdapter(
    private val recentActivities: List<RecentActivity>
) : RecyclerView.Adapter<RecentActivitiesAdapter.RecentActivityViewHolder>() {

    class RecentActivityViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val icon: ImageView = itemView.findViewById(R.id.activity_icon)
        val title: TextView = itemView.findViewById(R.id.activity_title)
        val timestamp: TextView = itemView.findViewById(R.id.activity_timestamp)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): RecentActivityViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_recent_activity, parent, false)
        return RecentActivityViewHolder(view)
    }

    override fun onBindViewHolder(holder: RecentActivityViewHolder, position: Int) {
        val activity = recentActivities[position]
        
        holder.icon.setImageResource(activity.iconResource)
        holder.title.text = activity.title
        holder.timestamp.text = activity.timestamp
    }

    override fun getItemCount(): Int = recentActivities.size
}