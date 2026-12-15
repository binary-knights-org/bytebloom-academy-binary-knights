package edu.logiroute.logiroute.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicText
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.style.TextOverflow
import domain.model.Warehouse
import edu.logiroute.logiroute.ui.theme.CharcoalBlue
import edu.logiroute.logiroute.ui.theme.CyberSprout
import edu.logiroute.logiroute.ui.theme.InkBlack
import edu.logiroute.logiroute.ui.theme.TextPrimary
import edu.logiroute.logiroute.ui.theme.TextSecondary
import edu.logiroute.logiroute.ui.theme.cardCornerRadius
import edu.logiroute.logiroute.ui.theme.smallCornerRadius
import edu.logiroute.logiroute.ui.theme.spaceMd
import edu.logiroute.logiroute.ui.theme.spaceSm
import edu.logiroute.logiroute.ui.theme.spaceXs

@Composable
fun WarehouseIdentityBadge(
    warehouse: Warehouse,
    modifier: Modifier = Modifier,
    onClick: (() -> Unit)? = null
) {
    val shape = RoundedCornerShape(cardCornerRadius)

    Row(
        modifier = modifier
            .fillMaxWidth()
            .clip(shape)
            .background(color = CharcoalBlue, shape = shape)
            .then(if (onClick != null) Modifier.clickable(onClick = onClick) else Modifier)
            .padding(spaceMd),
        horizontalArrangement = Arrangement.spacedBy(spaceSm),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Row(
            modifier = Modifier.weight(1f),
            horizontalArrangement = Arrangement.spacedBy(spaceSm),
            verticalAlignment = Alignment.CenterVertically
        ) {
            BasicText(
                text = warehouse.name,
                style = TextStyle(color = TextPrimary),
                modifier = Modifier.weight(1f, fill = false),
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
            BasicText(
                text = warehouse.id,
                style = TextStyle(
                    color = TextSecondary,
                    fontFamily = FontFamily.Monospace
                ),
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
        }

        Box(
            modifier = Modifier
                .background(
                    color = CyberSprout,
                    shape = RoundedCornerShape(smallCornerRadius)
                )
                .padding(horizontal = spaceSm, vertical = spaceXs)
        ) {
            BasicText(
                text = warehouse.regionalZone.name,
                style = TextStyle(color = InkBlack),
                maxLines = 1
            )
        }
    }
}

