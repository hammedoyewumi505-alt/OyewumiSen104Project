package com.example.sen104calxpro.calculator

import kotlin.math.*

/**
 * ExpressionEvaluator is responsible for parsing and evaluating
 * mathematical expressions provided as strings using a recursive descent parser.
 */
class ExpressionEvaluator {

    fun evaluate(expression: String): Double {
        return object : Any() {
            var pos = -1
            var ch = 0

            fun nextChar() {
                ch = if (++pos < expression.length) expression[pos].code else -1
            }

            fun eat(charToEat: Int): Boolean {
                while (ch == ' '.code) nextChar()
                if (ch == charToEat) {
                    nextChar()
                    return true
                }
                return false
            }

            fun parse(): Double {
                nextChar()
                val x = parseExpression()
                if (pos < expression.length) throw RuntimeException("Unexpected: " + ch.toChar())
                return x
            }

            fun parseExpression(): Double {
                var x = parseTerm()
                while (true) {
                    if (eat('+'.code)) x += parseTerm()
                    else if (eat('-'.code) || eat('−'.code)) x -= parseTerm()
                    else return x
                }
            }

            fun parseTerm(): Double {
                var x = parseFactor()
                while (true) {
                    if (eat('*'.code) || eat('×'.code)) x *= parseFactor()
                    else if (eat('/'.code) || eat('÷'.code)) {
                        val divisor = parseFactor()
                        if (divisor == 0.0) return Double.POSITIVE_INFINITY
                        x /= divisor
                    } else return x
                }
            }

            fun parseFactor(): Double {
                if (eat('+'.code)) return parseFactor()
                if (eat('-'.code) || eat('−'.code)) return -parseFactor()

                var x: Double
                val startPos = pos
                if (eat('('.code)) {
                    x = parseExpression()
                    eat(')'.code) // Auto-closing handled by engine, but consume if present
                } else if ((ch >= '0'.code && ch <= '9'.code) || ch == '.'.code) {
                    while ((ch >= '0'.code && ch <= '9'.code) || ch == '.'.code) nextChar()
                    x = expression.substring(startPos, pos).toDouble()
                } else if (ch >= 'a'.code && ch <= 'z'.code || ch == '√'.code.toInt() || ch == 'π'.code.toInt()) {
                    if (ch == '√'.code.toInt()) {
                        nextChar()
                        x = sqrt(parseFactor())
                    } else if (ch == 'π'.code.toInt()) {
                        nextChar()
                        x = PI
                    } else {
                        while (ch >= 'a'.code && ch <= 'z'.code) nextChar()
                        val func = expression.substring(startPos, pos)
                        if (func == "e") {
                            x = E
                        } else {
                            // Recursively parse factor for function argument
                            x = parseFactor()
                            x = when (func) {
                                "sin" -> sin(Math.toRadians(x))
                                "cos" -> cos(Math.toRadians(x))
                                "tan" -> tan(Math.toRadians(x))
                                "asin" -> Math.toDegrees(asin(x))
                                "acos" -> Math.toDegrees(acos(x))
                                "atan" -> Math.toDegrees(atan(x))
                                "log" -> log10(x)
                                "ln" -> ln(x)
                                "abs" -> abs(x)
                                else -> throw RuntimeException("Unknown function: $func")
                            }
                        }
                    }
                } else {
                    throw RuntimeException("Unexpected: " + ch.toChar())
                }

                // Postfix operators
                while (true) {
                    if (eat('^'.code)) x = x.pow(parseFactor())
                    else if (eat('²'.code)) x = x.pow(2.0)
                    else if (eat('³'.code)) x = x.pow(3.0)
                    else if (eat('!'.code)) x = ScientificCalculator.factorial(x)
                    else if (eat('%'.code)) x /= 100.0
                    else break
                }

                return x
            }
        }.parse()
    }
}
