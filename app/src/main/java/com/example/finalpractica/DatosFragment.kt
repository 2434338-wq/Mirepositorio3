package com.example.finalpractica

import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.EditText
import androidx.appcompat.app.AppCompatActivity
import androidx.fragment.app.Fragment

class DatosFragment : Fragment() {
    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View? {
        val view = inflater.inflate(R.layout.fragment_datos, container, false)

        val etNombre = view.findViewById<EditText>(R.id.etNombre)
        val btnRegresar = view.findViewById<Button>(R.id.btnRegresar)

        // Escuchar cuando escribes en el nombre
        etNombre.addTextChangedListener(object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {
                // Cambia el título de la Toolbar en tiempo real
                (activity as AppCompatActivity).supportActionBar?.title = "Hola, ${s.toString()}"
            }
            override fun afterTextChanged(s: Editable?) {}
        })

        btnRegresar.setOnClickListener {
            parentFragmentManager.popBackStack()
        }

        return view
    }
}