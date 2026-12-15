package edu.logiroute.logiroute.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicText
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.style.TextOverflow
import domain.model.Package
import domain.model.Priority
import edu.logiroute.logiroute.ui.theme.CharcoalBlue
import edu.logiroute.logiroute.ui.theme.ErrorRed
import edu.logiroute.logiroute.ui.theme.InkBlack
import edu.logiroute.logiroute.ui.theme.LightGreen
import edu.logiroute.logiroute.ui.theme.TextSecondary
import edu.logiroute.logiroute.ui.theme.cardCornerRadius
import edu.logiroute.logiroute.ui.theme.spaceSm
import edu.logiroute.logiroute.ui.theme.spaceXs

@Composable
fun PackagePriorityBadge(
    packageItem: Package,
    modifier: Modifier = Modifier
) {
    val priority = packageItem.priority
    val backgroundColor = when (priority) {
        Priority.URGENT -> ErrorRed
        Priority.STANDARD -> LightGreen
        Priority.LOW -> CharcoalBlue
    }
    val textColor = when (priority) {
        Priority.URGENT, Priority.STANDARD -> InkBlack
        Priority.LOW -> TextSecondary
    }

    Row(
        modifier = modifier
            .background(
                color = backgroundColor,
                shape = RoundedCornerShape(cardCornerRadius)
            )
            .padding(
                horizontal = spaceSm,
                vertical = spaceXs
            ),
        horizontalArrangement = Arrangement.spacedBy(spaceSm),
        verticalAlignment = Alignment.CenterVertically
    ) {
        BasicText(
            text = "${packageItem.id} - ${priority.name}",
            style = TextStyle(color = textColor),
            modifier = Modifier.weight(1f),
            maxLines = 1,
            overflow = TextOverflow.Ellipsis
        )

        BasicText(
            text = "${packageItem.weight} kg",
            style = TextStyle(color = TextSecondary),
            maxLines = 1
        )
    }
}
