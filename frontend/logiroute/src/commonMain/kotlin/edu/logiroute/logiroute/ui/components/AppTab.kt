package edu.logiroute.logiroute.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.selection.selectable
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicText
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.style.TextAlign
import edu.logiroute.logiroute.ui.theme.CharcoalBlue
import edu.logiroute.logiroute.ui.theme.CyberSprout
import edu.logiroute.logiroute.ui.theme.InkBlack
import edu.logiroute.logiroute.ui.theme.TextPrimary
import edu.logiroute.logiroute.ui.theme.smallCornerRadius
import edu.logiroute.logiroute.ui.theme.spaceMd

@Composable
fun AppTab(
    label: String,
    selected: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    selectedColor: Color = CyberSprout,
    unselectedColor: Color = CharcoalBlue,
    selectedTextColor: Color = InkBlack,
    unselectedTextColor: Color = TextPrimary,
    shape: Shape = RoundedCornerShape(smallCornerRadius),
    contentPadding: PaddingValues = PaddingValues(spaceMd)
) {
    val backgroundColor = if (selected) selectedColor else unselectedColor
    val textColor = if (selected) selectedTextColor else unselectedTextColor

    Row(
        modifier = modifier
            .clip(shape)
            .background(
                color = backgroundColor,
                shape = shape
            )
            .selectable(
                selected = selected,
                role = Role.Tab,
                onClick = onClick
            )
            .padding(contentPadding),
        horizontalArrangement = Arrangement.Center,
        verticalAlignment = Alignment.CenterVertically
    ) {
        BasicText(
            text = label,
            style = TextStyle(
                color = textColor,
                textAlign = TextAlign.Center
            )
        )
    }
}
