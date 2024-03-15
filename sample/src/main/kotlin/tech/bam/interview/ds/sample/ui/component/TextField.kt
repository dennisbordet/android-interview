package tech.bam.interview.ds.sample.ui.component

import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import tech.bam.interview.ds.theme.DSTheme

@Composable
fun TextField(
    modifier: Modifier = Modifier,
    text: String,
    onTextChanged: (String) -> Unit,
) {
    OutlinedTextField(
        modifier = modifier,
        value = text,
        onValueChange = onTextChanged,
        colors = OutlinedTextFieldDefaults.colors(
            focusedContainerColor = DSTheme.colors.background.primary,
            unfocusedContainerColor = DSTheme.colors.background.primary,
            focusedTextColor = DSTheme.colors.content.primary,
            unfocusedTextColor = DSTheme.colors.content.secondary,
            focusedBorderColor = DSTheme.colors.content.primary,
            unfocusedBorderColor = DSTheme.colors.content.tertiary,
        ),
    )
}
