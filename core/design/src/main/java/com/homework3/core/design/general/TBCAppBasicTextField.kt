package com.homework3.core.design.general

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import com.homework3.core.design.local_theme.LocalColors
import com.homework3.core.design.local_theme.LocalTypography

@Composable
fun TBCAppBasicTextField(
    value: String,
    hint: String,
    onValueChange: (String) -> Unit,
    modifier: Modifier = Modifier,
    singleLine: Boolean = true,
    trailingContent: (@Composable () -> Unit)? = null,
    readOnly: Boolean = false,
    keyboardType: KeyboardTypeUi = KeyboardTypeUi.TEXT,
) {
    val colors = LocalColors.current
    val fonts = LocalTypography.current

    BasicTextField(
        value = value,
        onValueChange = onValueChange,
        singleLine = singleLine,
        textStyle = fonts.bodyMedium.copy(color = colors.onBackground),
        modifier = modifier
            .fillMaxWidth()
            .height(32.dp),
        readOnly = readOnly,
        keyboardOptions = KeyboardOptions(
            keyboardType = keyboardType.toComposeKeyboardType()
        ),
        decorationBox = { innerTextField ->
            Row(verticalAlignment = Alignment.CenterVertically) {
                Box(Modifier.weight(1f)) {
                    if (value.isEmpty()) {
                        Text(
                            text = hint,
                            style = fonts.bodyMedium,
                            color = colors.onBackground.copy(alpha = 0.4f)
                        )
                    }
                    innerTextField()
                }

                trailingContent?.let {
                    Spacer(Modifier.width(8.dp))
                    it()
                }
            }
        }
    )
}


fun KeyboardTypeUi.toComposeKeyboardType(): KeyboardType =
    when (this) {
        KeyboardTypeUi.TEXT -> KeyboardType.Text
        KeyboardTypeUi.NUMBER -> KeyboardType.Number
        KeyboardTypeUi.EMAIL -> KeyboardType.Email
    }
