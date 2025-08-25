package pe.edu.upeu.syspook.utils

import javafx.scene.control.TextField
import javafx.scene.control.TextFormatter
import java.util.function.UnaryOperator

fun TextField.makeNumeric() {
    val formatter = TextFormatter<String> { change ->
        val newText = change.controlNewText
        if (newText.matches("\\d*".toRegex())) {
            change
        } else {
            null
        }
    }
    this.textFormatter = formatter
}