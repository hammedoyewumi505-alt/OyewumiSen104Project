package com.example.sen104calxpro.calculator

import androidx.compose.runtime.State
import androidx.compose.runtime.mutableStateOf
import java.text.DecimalFormat

/**
 * CalculatorEngine manages the calculator state and processes user inputs.
 */
class CalculatorEngine {
    private val evaluator = ExpressionEvaluator()
    private val decimalFormat = DecimalFormat("#.#######")

    private val _expression = mutableStateOf("")
    val expression: State<String> = _expression

    private val _result = mutableStateOf("")
    val result: State<String> = _result

    fun onButtonClick(label: String) {
        when (label) {
            "AC" -> clear()
            "⌫" -> backspace()
            "=" -> calculate()
            "±" -> toggleSign()
            "%" -> appendPostfix("%")
            "÷" -> appendOperator("÷")
            "×" -> appendOperator("×")
            "−" -> appendOperator("−")
            "+" -> appendOperator("+")
            "sin", "cos", "tan", "asin", "acos", "atan", "log", "ln", "abs" -> appendFunction(label)
            "√" -> appendFunction("√")
            "x²" -> appendPostfix("²")
            "x³" -> appendPostfix("³")
            "xʸ" -> appendOperator("^")
            "1/x" -> prependReciprocal()
            "π" -> appendValue("π")
            "e" -> appendValue("e")
            "!" -> appendPostfix("!")
            "(" -> appendValue("(")
            ")" -> appendValue(")")
            else -> appendValue(label)
        }
    }

    private fun clear() {
        _expression.value = ""
        _result.value = ""
    }

    private fun backspace() {
        if (_expression.value.isNotEmpty()) {
            _expression.value = _expression.value.dropLast(1)
        }
    }

    private fun calculate() {
        if (_expression.value.isEmpty()) return
        
        try {
            val fixedExpression = autoCloseParentheses(_expression.value)
            val evalResult = evaluator.evaluate(fixedExpression)
            
            _result.value = if (evalResult.isNaN() || evalResult.isInfinite()) {
                "Error"
            } else {
                decimalFormat.format(evalResult)
            }
        } catch (e: Exception) {
            _result.value = "Error"
        }
    }

    private fun appendValue(value: String) {
        _expression.value += value
    }

    private fun appendOperator(operator: String) {
        if (_expression.value.isNotEmpty()) {
            _expression.value += operator
        }
    }

    private fun appendFunction(func: String) {
        _expression.value += "$func("
    }

    private fun appendPostfix(postfix: String) {
        if (_expression.value.isNotEmpty()) {
            _expression.value += postfix
        }
    }

    private fun toggleSign() {
        if (_expression.value.isNotEmpty()) {
            if (_expression.value.startsWith("-(")) {
                _expression.value = _expression.value.removePrefix("-(").removeSuffix(")")
            } else {
                _expression.value = "-(${_expression.value})"
            }
        }
    }

    private fun prependReciprocal() {
        if (_expression.value.isNotEmpty()) {
            _expression.value = "1/(${_expression.value})"
        }
    }

    private fun autoCloseParentheses(expression: String): String {
        val open = expression.count { it == '(' }
        val close = expression.count { it == ')' }
        return if (open > close) {
            expression + ")".repeat(open - close)
        } else {
            expression
        }
    }
}
