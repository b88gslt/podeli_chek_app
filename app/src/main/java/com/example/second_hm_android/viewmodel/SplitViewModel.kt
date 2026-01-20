package com.example.second_hm_android.viewmodel

import androidx.lifecycle.ViewModel
import com.example.second_hm_android.data.Calculation
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import java.util.UUID

data class InputState(
    val total: String = "",
    val people: String = "",
    val tipPercent: String = "15"
)

class SplitViewModel : ViewModel() {
    
    private val _inputState = MutableStateFlow(InputState())
    val inputState: StateFlow<InputState> = _inputState.asStateFlow()
    
    private val _calculations = MutableStateFlow<Map<String, Calculation>>(emptyMap())
    val calculations: StateFlow<Map<String, Calculation>> = _calculations.asStateFlow()
    
    fun updateTotal(value: String) {
        _inputState.value = _inputState.value.copy(total = value)
    }
    
    fun updatePeople(value: String) {
        _inputState.value = _inputState.value.copy(people = value)
    }
    
    fun updateTipPercent(value: String) {
        _inputState.value = _inputState.value.copy(tipPercent = value)
    }
    
    fun isInputValid(): Boolean {
        val state = _inputState.value
        val total = state.total.toDoubleOrNull()
        val people = state.people.toIntOrNull()
        val tip = state.tipPercent.toDoubleOrNull()
        
        return total != null && total > 0 &&
               people != null && people > 0 &&
               tip != null && tip >= 0
    }
    
    fun calculate(): String {
        val state = _inputState.value
        val total = state.total.toDoubleOrNull() ?: return ""
        val people = state.people.toIntOrNull() ?: return ""
        val tipPercent = state.tipPercent.toDoubleOrNull() ?: 0.0
        
        val tipAmount = total * (tipPercent / 100)
        val totalWithTip = total + tipAmount
        val perPerson = totalWithTip / people
        
        val calcId = UUID.randomUUID().toString()
        val calculation = Calculation(
            id = calcId,
            total = total,
            tipPercent = tipPercent,
            people = people,
            tipAmount = tipAmount,
            totalWithTip = totalWithTip,
            perPerson = perPerson
        )
        
        _calculations.value = _calculations.value + (calcId to calculation)
        return calcId
    }
    
    fun getCalculation(calcId: String): Calculation? {
        return _calculations.value[calcId]
    }
    
    fun resetInput() {
        _inputState.value = InputState()
    }
}
