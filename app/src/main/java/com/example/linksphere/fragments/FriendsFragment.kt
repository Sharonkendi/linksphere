package com.example.linksphere.fragments

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.linksphere.R
import com.example.linksphere.adapters.FriendAdapter
import com.example.linksphere.models.Friend

class FriendsFragment : Fragment() {
    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View? {
        val view = inflater.inflate(R.layout.fragment_friends, container, false)
        
        val recyclerView = view.findViewById<RecyclerView>(R.id.friends_recycler_view)
        recyclerView.layoutManager = LinearLayoutManager(context)
        
        val dummyFriends = listOf(
            Friend("1", "Jane Smith", "@janesmith", android.R.drawable.ic_menu_gallery),
            Friend("2", "Alex Johnson", "@alexj", android.R.drawable.ic_menu_gallery),
            Friend("3", "Sarah Williams", "@sarahw", android.R.drawable.ic_menu_gallery)
        )
        
        recyclerView.adapter = FriendAdapter(dummyFriends)
        
        return view
    }
}