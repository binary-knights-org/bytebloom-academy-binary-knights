package edu.logiroute.logiroute.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicText
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.style.TextAlign
import domain.model.Vehicle
import edu.logiroute.logiroute.ui.theme.Border
import edu.logiroute.logiroute.ui.theme.CharcoalBlue
import edu.logiroute.logiroute.ui.theme.TextSecondary
import edu.logiroute.logiroute.ui.theme.WarningAmber
import edu.logiroute.logiroute.ui.theme.borderWidth
import edu.logiroute.logiroute.ui.theme.cardCornerRadius
import edu.logiroute.logiroute.ui.theme.fleetCardMinWidth
import edu.logiroute.logiroute.ui.theme.spaceLg

@Composable
fun ActiveFleetGrid(
    vehicles: List<Vehicle>,
    modifier: Modifier = Modifier,
    vehicleLoads: Map<String, Double> = emptyMap()

) {


    if (vehicles.isEmpty()) {
        AppCard(
            modifier = modifier,
            verticalArrangement = Arrangement.Center
        ) {
            BasicText(
                text = "No Stationed Vehicles",
                modifier = Modifier.fillMaxWidth(),
                style = TextStyle(
                    color = TextSecondary,
                    textAlign = TextAlign.Center
                )
            )
        }
    } else {
        val shape = RoundedCornerShape(cardCornerRadius)
        LazyVerticalGrid(
            columns = GridCells.Adaptive(minSize = fleetCardMinWidth),
            modifier = modifier
                .fillMaxWidth()
                .clip(shape)
                .background(
                    color = CharcoalBlue,
                    shape = shape
                )
                .border(
                    width = borderWidth,
                    color = Border,
                    shape = shape
                ),
            contentPadding = PaddingValues(spaceLg),
            verticalArrangement = Arrangement.spacedBy(spaceLg),
            horizontalArrangement = Arrangement.spacedBy(spaceLg)
        ) {
            items(
                items = vehicles,
                key = { it.id },
                contentType = { "vehicle" }
            ) { vehicle ->

                val currentLoadKg = vehicleLoads[vehicle.id] ?: vehicle.currentLoadKg
                val loadRatio = currentLoadKg / vehicle.maxCapacityKg
                val borderColor = if (loadRatio > 0.85) WarningAmber else Border

                VehicleDetailCard(
                    vehicle = vehicle,
                    currentLoadKg = currentLoadKg,
                    borderColor = borderColor,
                    modifier = Modifier.fillMaxWidth()
                )
            }
        }
    }

}
