package com.example.financeapp

import android.graphics.Color
import android.os.Bundle
import android.view.View
import android.widget.TextView
import androidx.fragment.app.Fragment

class ResultFragment : Fragment(R.layout.fragment_result) {
    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val tvResult = view.findViewById<TextView>(R.id.sk_tv_result)
        val tvIdentity = view.findViewById<TextView>(R.id.sk_tv_identity)

        tvIdentity.text = "ორუჯ ომაროვი"

        parentFragmentManager.setFragmentResultListener("financeData", this) { _, bundle ->
            val salary = bundle.getDouble("salary")
            val rent = bundle.getDouble("rent")
            val food = bundle.getDouble("food")

            val manager = FinanceManager()
            val (balance, savings) = manager.calculate(FinanceModel(salary, rent, food))

            tvResult.text = "ნაშთი: $balance\nრეკომენდებული დანაზოგი (8%): $savings"

            if (salary < (rent + food)) {
                tvResult.setTextColor(Color.RED)
            } else {
                tvResult.setTextColor(Color.GREEN)
            }
        }
    }
}