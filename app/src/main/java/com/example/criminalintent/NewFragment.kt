package com.example.criminalintent

import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.CheckBox
import android.widget.EditText
import androidx.fragment.app.Fragment
import java.text.SimpleDateFormat
import java.util.Date
import com.google.android.material.snackbar.Snackbar

class NewFragment(val text: String, val date: String): Fragment() {

    private lateinit var buttonBack: Button

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {

        return inflater.inflate(R.layout.fragment_new, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        view.findViewById<Button>(R.id.back).setOnClickListener {
            val crimeFragment = CrimeFragment()
            parentFragmentManager.beginTransaction()
                .replace(R.id.fragment_container, crimeFragment)
                .commit()
        }
        Snackbar.make(view, "Title: $text\nDate: $date", Snackbar.LENGTH_LONG).show()
    }

}