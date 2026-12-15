package edu.logiroute.logiroute.ui.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.text.BasicText
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.withStyle
import domain.model.Priority
import domain.model.Warehouse
import edu.logiroute.logiroute.ui.theme.TextDisabled
import edu.logiroute.logiroute.ui.theme.TextPrimary
import edu.logiroute.logiroute.ui.theme.TextSecondary
import edu.logiroute.logiroute.ui.theme.spaceMd
import edu.logiroute.logiroute.ui.theme.spaceSm


@Composable
fun WarehouseSummaryCard(
    warehouse: Warehouse,
    modifier: Modifier = Modifier
) {

    fun Priority.priorityRank(): Int = when (this) {
        Priority.URGENT -> 0
        Priority.STANDARD -> 1
        Priority.LOW -> 2
    }
    val highestPriorityPackage = warehouse.cargoQueue.minByOrNull { it.priority.priorityRank() }

    val queuedText = buildAnnotatedString {
        withStyle(SpanStyle(color = TextSecondary)) {
            append("Queued Packages: ")
        }
        withStyle(SpanStyle(color = TextPrimary)) {
            append(warehouse.cargoQueue.size.toString())
        }
    }

    val vehiclesText = buildAnnotatedString {
        withStyle(SpanStyle(color = TextSecondary)) {
            append("Stationed Vehicles: ")
        }
        withStyle(SpanStyle(color = TextPrimary)) {
            append(warehouse.stationedVehicles.size.toString())
        }
    }

    AppCard(
        modifier = modifier,
        verticalArrangement = Arrangement.spacedBy(spaceSm),
    ) {

            WarehouseIdentityBadge(
                warehouse = warehouse
            )

            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = spaceMd),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                BasicText(text = queuedText)
                BasicText(text = vehiclesText)
            }

            if (highestPriorityPackage != null) {
                PackagePriorityBadge(
                    packageItem = highestPriorityPackage,
                    modifier = Modifier.fillMaxWidth()
                )
            } else {

                BasicText(
                    text = "No Pending Cargo",
                    modifier = Modifier.fillMaxWidth(),
                    style = TextStyle(color = TextDisabled,
                        textAlign = TextAlign.Center)
                )
            }
        }
    }
