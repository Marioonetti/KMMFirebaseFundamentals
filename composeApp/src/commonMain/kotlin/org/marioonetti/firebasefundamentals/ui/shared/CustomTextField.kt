package org.marioonetti.firebasefundamentals.ui.shared

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Visibility
import androidx.compose.material.icons.filled.VisibilityOff
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.unit.sp
import org.marioonetti.firebasefundamentals.utils.MyAppColors
import org.marioonetti.firebasefundamentals.utils.Spacings

@Composable
fun NormalTextFieldComposable(
    value: String,
    hint: String,
    semanticText: String,
    onValueChange: (String) -> Unit,
    isError: Boolean = false,
    errorMessage: String? = null
) {
    OutlinedTextField(
        value = value,
        onValueChange = { onValueChange(it) },
        label = { Text( hint , color =  Color.Red, fontWeight = FontWeight.Bold) },
        singleLine = true,
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = Spacings.p8)
            .semantics { contentDescription = semanticText },
        colors = TextFieldDefaults.colors().copy(
            focusedContainerColor = Color.White,
            cursorColor = Color.Black,
            unfocusedContainerColor = MyAppColors.BackGroundAppColor
        ),
        isError = isError,
        supportingText = {
            if (isError) {
                Text(
                    text = errorMessage ?: "",
                    color = MaterialTheme.colorScheme.error,
                    modifier = Modifier.fillMaxWidth(),
                    fontWeight = FontWeight.Bold,
                    fontSize = 18.sp
                )
            }
        }
    )
}

@Composable
fun PasswordTextFieldComposable(
    value: String,
    hint: String,
    passwordVisible: Boolean,
    semanticText: String,
    onValueChange: (String) -> Unit,
    onPasswordVisibilityChange: () -> Unit,
    isError: Boolean = false,
    errorMessage: String? = null
) {
    OutlinedTextField(
        value = value,
        onValueChange = {
            onValueChange(it)
        },
        label = { Text(hint, color =  Color.Red, fontWeight = FontWeight.Bold) },
        singleLine = true,
        visualTransformation = if (passwordVisible) VisualTransformation.None else PasswordVisualTransformation(),
        trailingIcon = {
            val icon = if (passwordVisible) Icons.Filled.Visibility else Icons.Filled.VisibilityOff
            IconButton(
                onClick = { onPasswordVisibilityChange() },
                content = {
                    Icon(imageVector = icon, contentDescription = "Toggle password visibility")
                }
            )
        },
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = Spacings.p8)
            .semantics { contentDescription = semanticText },
        colors = TextFieldDefaults.colors().copy(
            focusedContainerColor = Color.White,
            cursorColor = Color.Black,
            unfocusedContainerColor = MyAppColors.BackGroundAppColor
        ),
        isError = isError,
        supportingText = {
            if (isError) {
                Text(
                    text = errorMessage ?: "",
                    color = MaterialTheme.colorScheme.error,
                    modifier = Modifier.fillMaxWidth(),
                    fontWeight = FontWeight.Bold,
                    fontSize = 18.sp
                )
            }
        }
    )
}