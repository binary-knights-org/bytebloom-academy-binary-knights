package edu.logiroute.logiroute.ui.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.text.BasicText
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import domain.model.Warehouse
import edu.logiroute.logiroute.ui.theme.ErrorRed
import edu.logiroute.logiroute.ui.theme.OnError
import edu.logiroute.logiroute.ui.theme.operationalOverviewHeight
import edu.logiroute.logiroute.ui.theme.spaceLg
import edu.logiroute.logiroute.ui.theme.spaceSm
import edu.logiroute.logiroute.ui.theme.wideLayoutBreakpoint
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue

private enum class OperationalSection {
    CargoQueue,
    StationedFleet
}

@Composable
fun WarehouseOperationalOverview(
    warehouse: Warehouse,
    modifier: Modifier = Modifier
) {
    val totalQueueWeight = warehouse.cargoQueue.sumOf { it.weight }
    val totalFleetCapacity = warehouse.stationedVehicles.sumOf { it.maxCapacityKg }
    val overloadKg = totalQueueWeight - totalFleetCapacity

    AppCard(
        modifier = modifier,
        verticalArrangement = Arrangement.spacedBy(spaceLg)
    ) {
        WarehouseSummaryCard(
            warehouse = warehouse,
            modifier = Modifier.fillMaxWidth()
        )

        if (overloadKg > 0.0) {
            WarehouseOverloadBanner(
                overloadKg = overloadKg,
                modifier = Modifier.fillMaxWidth()
            )
        }

        BoxWithConstraints(
            modifier = Modifier.fillMaxWidth()
                .height(operationalOverviewHeight)

        ) {
            if (maxWidth >= wideLayoutBreakpoint) {
                WideOperationalLayout(
                    warehouse = warehouse,
                    modifier = Modifier.fillMaxSize()
                )
            } else {
                CompactOperationalLayout(
                    warehouse = warehouse,
                    modifier = Modifier.fillMaxSize()
                )
            }
        }
    }
}

@Composable
private fun WideOperationalLayout(
    warehouse: Warehouse,
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(spaceSm)
    ) {
        WarehouseCargoQueueList(
            cargoQueue = warehouse.cargoQueue,
            modifier = Modifier
                .weight(0.4f)
                .fillMaxHeight()
        )

        ActiveFleetGrid(
            vehicles = warehouse.stationedVehicles,
            modifier = Modifier
                .weight(0.6f)
                .fillMaxHeight()
        )
    }
}

@Composable
private fun CompactOperationalLayout(
    warehouse: Warehouse,
    modifier: Modifier = Modifier
) {
    var selectedSection by remember {
        mutableStateOf(OperationalSection.StationedFleet)
    }

    Column(
        modifier = modifier,
        verticalArrangement = Arrangement.spacedBy(spaceSm)

    ) {
        Row(
            modifier = Modifier,
            horizontalArrangement = Arrangement.spacedBy(spaceSm)
        ) {
            AppTab(
                label = "Cargo Queue",
                selected = selectedSection == OperationalSection.CargoQueue,
                onClick = { selectedSection = OperationalSection.CargoQueue },
                modifier = Modifier.weight(1f)
            )

            AppTab(
                label = "Stationed Fleet",
                selected = selectedSection == OperationalSection.StationedFleet,
                onClick = { selectedSection = OperationalSection.StationedFleet },
                modifier = Modifier.weight(1f)
            )
        }


        when (selectedSection) {
            OperationalSection.CargoQueue -> WarehouseCargoQueueList(
                cargoQueue = warehouse.cargoQueue,
                modifier = Modifier.weight(1f)
            )

            OperationalSection.StationedFleet -> ActiveFleetGrid(
                vehicles = warehouse.stationedVehicles,
                modifier = Modifier.weight(1f)
            )
        }

    }
}

@Composable
private fun WarehouseOverloadBanner(
    overloadKg: Double,
    modifier: Modifier = Modifier
) {
    AppCard(
        modifier = modifier,
        backgroundColor = ErrorRed,

    ) {
        BasicText(
            modifier = Modifier.fillMaxWidth(),
            text = "⚠️ Warehouse Overloaded: Cargo queue weight exceeds stationed fleet capacity by ${"%.1f".format(overloadKg)} kg.",
            style = TextStyle(
                color = OnError,
                textAlign = TextAlign.Center,
                fontWeight = FontWeight.Bold
            )
        )
    }
}
