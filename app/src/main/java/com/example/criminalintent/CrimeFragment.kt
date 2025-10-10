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

class CrimeFragment: Fragment() {

    private lateinit var crime: Crime
    private lateinit var titleField: EditText
    private lateinit var dateButton: Button
    private lateinit var solvedCheckBox: CheckBox

    override fun onCreate(savedInstanceState: Bundle?){
        super.onCreate(savedInstanceState)
        crime = Crime(
            title = "",
            date = Date(),
            isSolved = false
        )
    }

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        val view = inflater.inflate(R.layout.fragment_crime, container, false)
        titleField = view.findViewById(R.id.crime_title) as EditText
        dateButton = view.findViewById(R.id.crime_date) as Button
        solvedCheckBox = view.findViewById(R.id.crime_solved) as CheckBox
        solvedCheckBox.isEnabled = false

        dateButton.apply {
            text = SimpleDateFormat("dd/MM/yyyy").format(crime.date)
            isEnabled = false
        }

        return view
    }

    override fun onStart() {
        super.onStart()

        setupTitleFieldListener()
        setupCheckBoxListener()
        setupDateButtonListener()
        updateUIState()
    }

    private fun setupTitleFieldListener() {
        titleField.addTextChangedListener(object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) { }

            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {
                crime.title = s.toString()
                updateUIState()
            }

            override fun afterTextChanged(s: Editable?) { }
        })
    }

    private fun setupCheckBoxListener() {
        solvedCheckBox.setOnCheckedChangeListener { _, _ ->
            updateUIState()
        }
    }

    private fun setupDateButtonListener() {
        dateButton.setOnClickListener {
            val newFragment = NewFragment(titleField.text.toString(), dateButton.text.toString())

            parentFragmentManager.beginTransaction()
                .replace(R.id.fragment_container, newFragment)
                .commit()
        }
    }

    private fun updateUIState() {
        val hasText = titleField.text?.toString()?.trim()?.isNotEmpty() ?: false
        solvedCheckBox.isEnabled = hasText
        if (!hasText) {
            solvedCheckBox.isChecked = false
        }
        dateButton.isEnabled = hasText && solvedCheckBox.isChecked
    }

}