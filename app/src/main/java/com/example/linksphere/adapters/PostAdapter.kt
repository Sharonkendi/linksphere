package com.example.linksphere.adapters

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.linksphere.R
import com.example.linksphere.models.Post

class PostAdapter(private val posts: List<Post>) : RecyclerView.Adapter<PostAdapter.PostViewHolder>() {

    class PostViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val authorName: TextView = view.findViewById(R.id.author_name)
        val timestamp: TextView = view.findViewById(R.id.post_timestamp)
        val content: TextView = view.findViewById(R.id.post_content)
        val likes: TextView = view.findViewById(R.id.like_count)
        val comments: TextView = view.findViewById(R.id.comment_count)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): PostViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.item_post, parent, false)
        return PostViewHolder(view)
    }

    override fun onBindViewHolder(holder: PostViewHolder, position: Int) {
        val post = posts[position]
        holder.authorName.text = post.authorName
        holder.timestamp.text = post.timestamp
        holder.content.text = post.content
        holder.likes.text = post.likes.toString()
        holder.comments.text = post.comments.toString()
    }

    override fun getItemCount() = posts.size
}