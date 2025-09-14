package com.smartkrish.app.adapters

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.smartkrish.app.R
import com.smartkrish.app.models.NewsItem

class NewsAdapter(
    private val newsItems: List<NewsItem>,
    private val onItemClick: (NewsItem) -> Unit
) : RecyclerView.Adapter<NewsAdapter.NewsViewHolder>() {

    class NewsViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val title: TextView = itemView.findViewById(R.id.news_title)
        val description: TextView = itemView.findViewById(R.id.news_description)
        val timestamp: TextView = itemView.findViewById(R.id.news_timestamp)
        val source: TextView = itemView.findViewById(R.id.news_source)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): NewsViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_news, parent, false)
        return NewsViewHolder(view)
    }

    override fun onBindViewHolder(holder: NewsViewHolder, position: Int) {
        val newsItem = newsItems[position]
        
        holder.title.text = newsItem.title
        holder.description.text = newsItem.description
        holder.timestamp.text = newsItem.timestamp
        holder.source.text = newsItem.source
        
        holder.itemView.setOnClickListener {
            onItemClick(newsItem)
        }
    }

    override fun getItemCount(): Int = newsItems.size
}