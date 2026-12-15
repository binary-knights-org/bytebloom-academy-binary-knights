package edu.logiroute.logiroute.ui.components

import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.text.BasicText
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.style.TextAlign
import edu.logiroute.logiroute.ui.theme.ErrorRed
import edu.logiroute.logiroute.ui.theme.JetBlack
import edu.logiroute.logiroute.ui.theme.LightGreen
import edu.logiroute.logiroute.ui.theme.TextSecondary
import edu.logiroute.logiroute.ui.theme.WarningAmber
import edu.logiroute.logiroute.ui.theme.capacityBarHeight
import edu.logiroute.logiroute.ui.theme.capacityPercentageMinWidth
import edu.logiroute.logiroute.ui.theme.spaceMd
import kotlin.math.roundToInt

@Composable
fun VehicleCapacityIndicator(
    currentLoadKg: Double,
    maxCapacityKg: Double,
    modifier: Modifier = Modifier
) {
    val loadRatio = currentLoadKg / maxCapacityKg

    val visualRatio = loadRatio.coerceIn(0.0, 1.0).toFloat()
    val fillColor = when {
        loadRatio < 0.7 -> LightGreen
        loadRatio <= 0.9 -> WarningAmber
        else -> ErrorRed
    }

    Row(
        modifier = modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(spaceMd),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Box(
            modifier = Modifier
                .weight(1f)
                .height(capacityBarHeight)
                .drawBehind {
                    val radius = CornerRadius(size.height / 2)
                    drawRoundRect(
                        color = JetBlack,
                        cornerRadius = radius
                    )
                    drawRoundRect(
                        color = fillColor,
                        size = Size(
                            width = size.width * visualRatio,
                            height = size.height
                        ),
                        cornerRadius = radius
                    )
                }
        )
        BasicText(
            text = "${(loadRatio * 100).roundToInt()}%",
            modifier = Modifier.widthIn(min = capacityPercentageMinWidth),
            style = TextStyle(
                color = TextSecondary,
                textAlign = TextAlign.End
            ),
            maxLines = 1
        )
    }
}
