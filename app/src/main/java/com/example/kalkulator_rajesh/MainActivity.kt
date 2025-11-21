package com.example.kalkulator_rajesh

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.Button
import android.widget.TextView

class MainActivity : AppCompatActivity() {

    private lateinit var tvDisplay: TextView
    private lateinit var tvHistory: TextView

    private var currentInput = ""
    private var firstValue = 0.0
    private var operator = ""

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        tvDisplay = findViewById(R.id.tvDisplay)
        tvHistory = findViewById(R.id.tvHistory)

        // Daftar tombol angka
        val numbers = intArrayOf(
            R.id.btn0, R.id.btn1, R.id.btn2, R.id.btn3, R.id.btn4,
            R.id.btn5, R.id.btn6, R.id.btn7, R.id.btn8, R.id.btn9
        )

        for (id in numbers) {
            findViewById<Button>(id).setOnClickListener {
                currentInput += (it as Button).text
                tvDisplay.text = currentInput
            }
        }

        // Tombol titik
        findViewById<Button>(R.id.btnDot).setOnClickListener {
            if (!currentInput.contains(".")) {
                currentInput += "."
                tvDisplay.text = currentInput
            }
        }

        // Operator
        setOperator(R.id.btnPlus, "+")
        setOperator(R.id.btnMinus, "-")
        setOperator(R.id.btnMultiply, "×")
        setOperator(R.id.btnDivide, "÷")

        // Tombol persen
        findViewById<Button>(R.id.btnPercent).setOnClickListener {
            if (currentInput.isNotEmpty()) {
                val value = currentInput.toDouble()

                if (operator.isEmpty()) {
                    // Kasus: 50 % → 0.5
                    currentInput = (value / 100).toString()
                    tvDisplay.text = currentInput
                } else {
                    // Kasus: 200 + 10% → 10% dari 200 = 20
                    val percentValue = (firstValue * value) / 100
                    currentInput = percentValue.toString()
                    tvDisplay.text = currentInput
                }
            }
        }

        // Tombol clear
        findViewById<Button>(R.id.btnClear).setOnClickListener {
            currentInput = ""
            firstValue = 0.0
            operator = ""
            tvHistory.text = ""
            tvDisplay.text = "0"
        }

        // Tombol sama dengan
        findViewById<Button>(R.id.btnEquals).setOnClickListener {
            calculate()
        }
    }

    private fun setOperator(id: Int, op: String) {
        findViewById<Button>(id).setOnClickListener {
            if (currentInput.isNotEmpty()) {
                firstValue = currentInput.toDouble()
                operator = op
                tvHistory.text = "$firstValue $operator"
                currentInput = ""
            }
        }
    }

    private fun calculate() {
        if (currentInput.isEmpty() || operator.isEmpty()) return

        val secondValue = currentInput.toDouble()
        var result = 0.0

        when (operator) {
            "+" -> result = firstValue + secondValue
            "-" -> result = firstValue - secondValue
            "×" -> result = firstValue * secondValue
            "÷" -> result = if (secondValue != 0.0) firstValue / secondValue else Double.NaN
        }

        tvHistory.text = "$firstValue $operator $secondValue"
        currentInput = result.toString()
        tvDisplay.text = currentInput

        operator = ""
    }
}
