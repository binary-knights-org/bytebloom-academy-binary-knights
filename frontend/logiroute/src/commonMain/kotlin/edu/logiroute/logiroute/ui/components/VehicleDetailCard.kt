package edu.logiroute.logiroute.ui.components

import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicText
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.text.withStyle
import domain.model.Vehicle
import edu.logiroute.logiroute.ui.theme.Border
import edu.logiroute.logiroute.ui.theme.CyberSprout
import edu.logiroute.logiroute.ui.theme.LightGreen
import edu.logiroute.logiroute.ui.theme.TextPrimary
import edu.logiroute.logiroute.ui.theme.TextSecondary
import edu.logiroute.logiroute.ui.theme.borderWidth
import edu.logiroute.logiroute.ui.theme.smallCornerRadius
import edu.logiroute.logiroute.ui.theme.spaceMd
import edu.logiroute.logiroute.ui.theme.spaceSm
import edu.logiroute.logiroute.ui.theme.spaceXs


@Composable
fun VehicleDetailCard(
    vehicle: Vehicle,
    modifier: Modifier = Modifier,
    currentLoadKg: Double = vehicle.currentLoadKg,
    borderColor: Color = Border,

) {

    val operationalMetrics = buildAnnotatedString {
        withStyle(
            style = SpanStyle(
                color = LightGreen,
                fontWeight = FontWeight.Bold
            )
        ) {
            append("$${"%.2f".format(vehicle.costPerKm)}")
        }

        withStyle(
            style = SpanStyle(color = TextSecondary)
        ) {
            append(" /km")
        }

        withStyle(
            style = SpanStyle(color = TextSecondary)
        ) {
            append("  |  ${"%.2f".format(vehicle.maxCapacityKg)} kg")
        }
    }

    AppCard(
        modifier = modifier,
        borderColor = borderColor,
        borderWidth = borderWidth,
        verticalArrangement = Arrangement.spacedBy(spaceMd)
    )
    {

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(spaceSm),
                verticalAlignment = Alignment.CenterVertically

            ) {
                BasicText(
                    text = vehicle.id,
                    style = TextStyle(
                        color = TextPrimary,
                        fontWeight = FontWeight.Bold
                    ),
                    modifier = Modifier.weight(1f),
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
                BasicText(
                    text = vehicle.currentHub.name,
                    style = TextStyle(color = TextPrimary),
                    modifier = Modifier.stationedHubTag(),
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )

            }
            BasicText(
                text = operationalMetrics,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
            VehicleCapacityIndicator(
                currentLoadKg = currentLoadKg,
                maxCapacityKg = vehicle.maxCapacityKg
            )
        }
    }
private fun Modifier.stationedHubTag(
    shape: Shape = RoundedCornerShape(smallCornerRadius)
): Modifier {
    return this
        .border(
            width = borderWidth,
            color = CyberSprout,
            shape = shape
        )
        .padding(
            horizontal = spaceSm,
            vertical = spaceXs
        )
}
