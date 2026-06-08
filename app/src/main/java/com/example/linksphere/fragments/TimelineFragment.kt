package com.example.linksphere.fragments

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.linksphere.R
import com.example.linksphere.adapters.PostAdapter
import com.example.linksphere.models.Post

class TimelineFragment : Fragment() {
    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View? {
        val view = inflater.inflate(R.layout.fragment_timeline, container, false)
        
        val recyclerView = view.findViewById<RecyclerView>(R.id.timeline_recycler_view)
        recyclerView.layoutManager = LinearLayoutManager(context)
        
        val dummyPosts = listOf(
            Post("1", "John Doe", "Hello LinkSphere! This is my first post.", "2 mins ago", 10, 2),
            Post("2", "Jane Smith", "Loving the new UI design!", "15 mins ago", 25, 5),
            Post("3", "Alex Johnson", "Android development is awesome.", "1 hour ago", 42, 12)
        )
        
        recyclerView.adapter = PostAdapter(dummyPosts)
        
        return view
    }
}