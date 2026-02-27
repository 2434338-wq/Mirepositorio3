package com.example.finalpractica

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import androidx.fragment.app.Fragment

class PreciosFragment : Fragment() {
    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View? {
        val view = inflater.inflate(R.layout.fragment_precios, container, false)

        view.findViewById<Button>(R.id.btnRegresarPrecios).setOnClickListener {
            parentFragmentManager.popBackStack()
        }
        return view
    }
}