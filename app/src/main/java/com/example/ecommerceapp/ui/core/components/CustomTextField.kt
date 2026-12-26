package com.example.ecommerceapp.ui.core.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.ColorScheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.ecommerceapp.ui.theme.RouteNavyDeep
import com.example.ecommerceapp.ui.theme.RoutePlaceholder
import com.example.ecommerceapp.ui.theme.RouteWhite
@Composable
fun CustomTextField(
    modifier: Modifier = Modifier,
    value: String,
    onValueChange: (String) -> Unit,
    hintText: String,
    colorScheme: ColorScheme = MaterialTheme.colorScheme,
    label: String? = null,
    hintStyle: TextStyle? = null,
    textStyle: TextStyle? = null,
    trailingIcon: @Composable (() -> Unit)? = null,
    errorMessage: String? = null,
    supportingText: @Composable (() -> Unit)? = null,
    visualTransformation: VisualTransformation = VisualTransformation.None,
    keyboardOptions: KeyboardOptions = KeyboardOptions.Default,
) {
    val resolvedHintStyle = hintStyle
        ?: MaterialTheme.typography.bodyLarge.copy(color = RoutePlaceholder)
    val resolvedTextStyle = textStyle
        ?: MaterialTheme.typography.bodyLarge.copy(color = RouteNavyDeep)
    val shape = RoundedCornerShape(size = 15.dp)

    Column(modifier = modifier.fillMaxWidth()) {
        if (label != null) {
            Text(
                text = label,
                style = MaterialTheme.typography.labelMedium,
                color = colorScheme.secondary
            )
            Spacer(modifier = Modifier.height(19.dp))
        }

        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(58.dp)
                .background(color = colorScheme.secondary, shape = shape)
                .then(
                    if (errorMessage != null) {
                        Modifier.border(width = 1.dp, color = colorScheme.error, shape = shape)
                    } else {
                        Modifier
                    }
                ),
            contentAlignment = Alignment.CenterStart
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Box(
                    modifier = Modifier
                        .weight(1f)
                        .padding(start = 16.dp)
                ) {
                    if (value.isEmpty()) {
                        Text(
                            text = hintText,
                            style = resolvedHintStyle,
                            maxLines = 1,
                            overflow = TextOverflow.Clip
                        )
                    }
                    BasicTextField(
                        value = value,
                        onValueChange = onValueChange,
                        modifier = Modifier.fillMaxWidth(),
                        textStyle = resolvedTextStyle,
                        singleLine = true,
                        cursorBrush = SolidColor(colorScheme.primary),
                        visualTransformation = visualTransformation,
                        keyboardOptions = keyboardOptions
                    )
                }

                if (trailingIcon != null) {
                    Box(modifier = Modifier.padding(end = 4.dp)) {
                        trailingIcon()
                    }
                }
            }
        }

        if (supportingText != null) {
            supportingText()
        }
    }
}
