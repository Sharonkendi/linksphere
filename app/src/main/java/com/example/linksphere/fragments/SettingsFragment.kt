package com.example.linksphere.fragments

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.Toast
import androidx.fragment.app.Fragment
import com.example.linksphere.R

class SettingsFragment : Fragment() {
    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View? {
        val view = inflater.inflate(R.layout.fragment_settings, container, false)
        
        // Find the logout button. In the layout I didn't give it an ID, let's fix that too.
        // For now, I'll assume I'll add the ID 'btn_logout'.
        view.findViewById<Button>(R.id.btn_logout)?.setOnClickListener {
            Toast.makeText(context, "Logged out", Toast.LENGTH_SHORT).show()
            activity?.finish()
        }
        
        return view
    }
}