package com.high.list_one

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import com.high.list_one.databinding.ActivityCalculateBmiQuestionEightBinding
import com.high.list_one.question_eight.CalculateBmi
import java.util.Locale

class CalculateBmiQuestionEight : AppCompatActivity() {

    private lateinit var binding: ActivityCalculateBmiQuestionEightBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityCalculateBmiQuestionEightBinding.inflate(layoutInflater)
        setContentView(binding.root)
        binding.root.applySystemBarInsets()

        val weight: EditText = binding.weightText
        val height: EditText = binding.heightText

        val resultText: TextView = binding.resultText
        val calculateButton: Button = binding.calcButton

        val invalidText = "Informe o peso e a altura e tente novamente."
        val invalidWeight = "Informe um peso entre 1 e 500 kg e tente novamente."
        val invalidHeight = "Informe a altura em metros, entre 0.5 e 3, e tente novamente."

        calculateButton.setOnClickListener {

            val valueWeight = weight.text.toString().toDoubleOrNull()
            val valueHeight = height.text.toString().toDoubleOrNull()
            val calc = CalculateBmi()

            if (valueWeight == null || valueHeight == null) {
                Toast.makeText(this, invalidText, Toast.LENGTH_LONG).show()
            } else if (!calc.isValidWeight(valueWeight)) {
                Toast.makeText(this, invalidWeight, Toast.LENGTH_LONG).show()
            } else if (!calc.isValidHeight(valueHeight)) {
                Toast.makeText(this, invalidHeight, Toast.LENGTH_LONG).show()
            } else {
                val bmi = calc.calcBmi(valueWeight, valueHeight)
                val formattedBmi = String.format(Locale.forLanguageTag("pt-BR"), "%.2f", bmi)
                val result = "O IMC é $formattedBmi\n${calc.classify(bmi)}"

                resultText.text = result
            }
        }
    }
}
