package com.example.bmicalculator

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel

class BmiViewModel : ViewModel() {
    var heightInput by mutableStateOf("")
        private set

    var weightInput by mutableStateOf("")
        private set

    fun updateHeight(input: String) {
        heightInput = input.replace(',', '.')
    }

    fun updateWeight(input: String) {
        weightInput = input.replace(',', '.')
    }

    val bmi: Float
        get(){
            val height = heightInput.toFloatOrNull() ?: 0.0f
            val weight = weightInput.toFloatOrNull() ?: 0.0f

            return if (height > 0 && weight > 0) {
                weight / (height * height)
            } else {
                0.0f
            }
        }
}