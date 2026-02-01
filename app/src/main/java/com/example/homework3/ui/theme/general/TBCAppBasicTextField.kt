package com.example.homework3.ui.theme.general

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
import androidx.compose.ui.unit.dp
import com.example.homework3.presentation.screen.home.model.keyboard.Keyboard
import com.example.homework3.ui.theme.local_theme.LocalColors
import com.example.homework3.ui.theme.local_theme.LocalTypography
import androidx.compose.ui.text.input.KeyboardType

@Composable
fun TBCAppBasicTextField(
    value: String,
    hint: String,
    onValueChange:(String)->Unit,
    modifier: Modifier = Modifier,
    singleLine: Boolean = true,
    trailingContent: (@Composable () -> Unit)? = null,
    readOnly: Boolean = false,
    keyboardType: Keyboard = Keyboard.TEXT,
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
            keyboardType = when (keyboardType) {
                Keyboard.NUMBER -> KeyboardType.Number
                Keyboard.TEXT -> KeyboardType.Text
                Keyboard.EMAIL -> KeyboardType.Email
            }
        ),
        decorationBox = { innerTextField ->

            Row(
                verticalAlignment = Alignment.CenterVertically
            ) {
                Box(
                    modifier = Modifier.weight(1f)
                ) {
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
