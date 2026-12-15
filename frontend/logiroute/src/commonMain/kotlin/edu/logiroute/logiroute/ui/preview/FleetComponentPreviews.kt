package edu.logiroute.logiroute.ui.preview

import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview
import domain.model.Route
import edu.logiroute.logiroute.ui.components.RouteDetailCard
import edu.logiroute.logiroute.ui.components.VehicleDetailCard

@Preview(name = "Vehicle Card Safe Load")
@Composable
fun VehicleDetailCardSafeLoadPreview() {
    VehicleDetailCard(VehiclePreviewData.sampleVehicle, currentLoadKg = 2_500.0)
}

@Preview(name = "Vehicle Card Heavy Load")
@Composable
fun VehicleDetailCardHeavyLoadPreview() {
    VehicleDetailCard(VehiclePreviewData.sampleVehicle, currentLoadKg = 8_200.0)
}

@Preview(name = "Vehicle Card Overloaded")
@Composable
fun VehicleDetailCardOverloadedPreview() {
    VehicleDetailCard(VehiclePreviewData.sampleVehicle, currentLoadKg = 10_500.0)
}

@Preview(name = "Route Card Short Local Transit")
@Composable
fun RouteDetailCardShortTransitPreview() {
    RouteDetailCard(
        route = Route(
            id = "RT-LOCAL",
            distanceKm = 18.5,
            typicalDelayMin = 25,
            originHub = WarehousePreviewData.originWarehouse,
            destinationHub = WarehousePreviewData.destinationWarehouse
        )
    )
}

@Preview(name = "Route Card Long Cross Country")
@Composable
fun RouteDetailCardLongTransitPreview() {
    RouteDetailCard(
        route = Route(
            id = "RT-LONG",
            distanceKm = 2_450.0,
            typicalDelayMin = 135,
            originHub = WarehousePreviewData.longNameOriginWarehouse,
            destinationHub = WarehousePreviewData.longNameDestinationWarehouse
        )
    )
}
