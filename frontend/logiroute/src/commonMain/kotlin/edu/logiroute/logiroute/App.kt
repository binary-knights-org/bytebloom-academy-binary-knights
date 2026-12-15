package edu.logiroute.logiroute

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import domain.model.Route
import edu.logiroute.logiroute.ui.components.RouteDetailCard
import edu.logiroute.logiroute.ui.components.VehicleDetailCard
import edu.logiroute.logiroute.ui.preview.VehiclePreviewData
import edu.logiroute.logiroute.ui.preview.WarehousePreviewData
import edu.logiroute.logiroute.ui.theme.JetBlack
import edu.logiroute.logiroute.ui.theme.spaceLg
import edu.logiroute.logiroute.ui.theme.spaceSm

@Composable
fun App() {
    val sampleRoute = Route(
        id = "RT-LONG",
        distanceKm = 2_450.0,
        typicalDelayMin = 135,
        originHub = WarehousePreviewData.longNameOriginWarehouse,
        destinationHub = WarehousePreviewData.longNameDestinationWarehouse
    )

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(JetBlack)
            .padding(spaceLg),
        verticalArrangement = Arrangement.spacedBy(spaceSm)
    ) {
        VehicleDetailCard(
            vehicle = VehiclePreviewData.sampleVehicle,
            currentLoadKg = 8_200.0,
            modifier = Modifier.fillMaxWidth()
        )

        RouteDetailCard(
            route = sampleRoute,
            modifier = Modifier.fillMaxWidth()
        )
    }
}
