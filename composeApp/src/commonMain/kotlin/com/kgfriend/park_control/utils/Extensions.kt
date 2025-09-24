package com.kgfriend.park_control.utils

/**
 * Format a Double to display as currency with 2 decimal places
 */
fun Double.formatCurrency(): String {
    val rounded = (this * 100).toLong() / 100.0
    val intPart = rounded.toLong()
    val fractionalPart = ((rounded - intPart) * 100).toLong()
    return "$intPart.${fractionalPart.toString().padStart(2, '0')}"
}
