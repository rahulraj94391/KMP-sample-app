package com.example.myawesomeapp.ui

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.example.myawesomeapp.R

class CatFactsAdapter : ListAdapter<String, CatFactsAdapter.CatFactViewHolder>(CatFactDiffCallback()) {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): CatFactViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_cat_fact, parent, false)
        return CatFactViewHolder(view)
    }

    override fun onBindViewHolder(holder: CatFactViewHolder, position: Int) {
        holder.bind(getItem(position), position + 1)
    }

    class CatFactViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        private val indexTextView: TextView = itemView.findViewById(R.id.tvIndex)
        private val factTextView: TextView = itemView.findViewById(R.id.tvFact)

        fun bind(fact: String, index: Int) {
            indexTextView.text = "$index."
            factTextView.text = fact
        }
    }

    class CatFactDiffCallback : DiffUtil.ItemCallback<String>() {
        override fun areItemsTheSame(oldItem: String, newItem: String): Boolean {
            return oldItem == newItem
        }

        override fun areContentsTheSame(oldItem: String, newItem: String): Boolean {
            return oldItem == newItem
        }
    }
}

