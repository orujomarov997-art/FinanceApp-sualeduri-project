package com.example.financeapp

import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.EditText
import androidx.fragment.app.Fragment

class InputFragment : Fragment(R.layout.fragment_input) {
    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val btnCalculate = view.findViewById<Button>(R.id.sk_btn_calculate)

        btnCalculate.setOnClickListener {
            val salary = view.findViewById<EditText>(R.id.sk_edit_salary).text.toString().toDoubleOrNull() ?: 0.0
            val rent = view.findViewById<EditText>(R.id.sk_edit_rent).text.toString().toDoubleOrNull() ?: 0.0
            val food = view.findViewById<EditText>(R.id.sk_edit_food).text.toString().toDoubleOrNull() ?: 0.0

            val resultBundle = Bundle().apply {
                putDouble("salary", salary)
                putDouble("rent", rent)
                putDouble("food", food)
            }

            parentFragmentManager.setFragmentResult("financeData", resultBundle)

            parentFragmentManager.beginTransaction()
                .replace(R.id.sk_main_fragment_container, ResultFragment())
                .addToBackStack(null)
                .commit()
        }
    }
}