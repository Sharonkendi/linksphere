package com.example.linksphere.fragments

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import androidx.fragment.app.Fragment
import com.example.linksphere.MainActivity
import com.example.linksphere.R

class HomeFragment : Fragment() {
    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View? {
        val view = inflater.inflate(R.layout.fragment_home, container, false)
        setupButtons(view)
        return view
    }

    private fun setupButtons(view: View) {
        val mainActivity = activity as? MainActivity
        
        view.findViewById<Button>(R.id.btn_create_post)?.setOnClickListener {
            mainActivity?.loadFragment(CreatePostFragment())
        }
        view.findViewById<Button>(R.id.btn_find_friends)?.setOnClickListener {
            mainActivity?.loadFragment(SearchFragment())
        }
        view.findViewById<Button>(R.id.btn_view_history)?.setOnClickListener {
            mainActivity?.loadFragment(HistoryFragment())
        }
        view.findViewById<Button>(R.id.btn_settings)?.setOnClickListener {
            mainActivity?.loadFragment(SettingsFragment())
        }
    }
}