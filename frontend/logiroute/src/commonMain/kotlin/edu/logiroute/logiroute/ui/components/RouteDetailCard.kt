package edu.logiroute.logiroute.ui.components


import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.text.BasicText
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import domain.model.Route
import edu.logiroute.logiroute.ui.theme.SapphireSky
import edu.logiroute.logiroute.ui.theme.TextPrimary
import edu.logiroute.logiroute.ui.theme.TextSecondary
import edu.logiroute.logiroute.ui.theme.WarningAmber
import edu.logiroute.logiroute.ui.theme.spaceLg
import edu.logiroute.logiroute.ui.theme.spaceMd
import edu.logiroute.logiroute.ui.theme.spaceSm
import edu.logiroute.logiroute.ui.theme.fontSizeXs

@Composable
fun RouteDetailCard(
    route: Route,
    modifier: Modifier = Modifier,
    onClick: (Route) -> Unit = {}
) {
    val delayColor = if (route.typicalDelayMin > 60)  WarningAmber else TextSecondary

    AppCard(
        modifier = modifier,
        onClick = { onClick(route) },
        contentPadding = PaddingValues(
            horizontal = spaceLg,
            vertical = spaceMd
        ),
            verticalArrangement = Arrangement.spacedBy(spaceSm)
        )

    {

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement =  Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            )
            {
                BasicText(
                    text = route.originHub.name,
                    style = TextStyle(color = TextPrimary),
                    modifier = Modifier.weight(1f),
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )

                BasicText(
                    text = "→",
                    modifier = Modifier.padding(horizontal = spaceSm),
                    style = TextStyle(
                        color = SapphireSky,
                        fontWeight = FontWeight.Bold
                    )
                )

                BasicText(
                    text = route.destinationHub.name,
                    modifier = Modifier.weight(1f),
                    style = TextStyle(
                        color = TextPrimary,
                        textAlign = TextAlign.End
                    ),
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
            }
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            )
            {
                BasicText(
                    text = "${route.distanceKm} km",
                    style = TextStyle(
                        color = TextSecondary,
                        fontSize = fontSizeXs,
                    )
                )

                BasicText(
                    text = "${route.typicalDelayMin} min delay",
                    style = TextStyle(
                        color = delayColor,
                        fontSize = fontSizeXs
                    )
                )
            }
        }


}
