
package edu.logiroute.logiroute.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicText
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import domain.model.Package
import domain.model.Priority
import edu.logiroute.logiroute.ui.preview.WarehousePreviewData
import edu.logiroute.logiroute.ui.theme.Border
import edu.logiroute.logiroute.ui.theme.CharcoalBlue
import edu.logiroute.logiroute.ui.theme.InkBlack
import edu.logiroute.logiroute.ui.theme.TextPrimary
import edu.logiroute.logiroute.ui.theme.TextSecondary
import edu.logiroute.logiroute.ui.theme.borderWidth
import edu.logiroute.logiroute.ui.theme.cardCornerRadius
import edu.logiroute.logiroute.ui.theme.spaceLg
import edu.logiroute.logiroute.ui.theme.spaceMd
import edu.logiroute.logiroute.ui.theme.spaceSm


@Composable
fun WarehouseCargoQueueList(
    cargoQueue: List<Package>,
    modifier: Modifier = Modifier
) {

    fun Priority.priorityRank(): Int = when (this) {
        Priority.URGENT -> 0
        Priority.STANDARD -> 1
        Priority.LOW -> 2
    }

    val groupedCargo = cargoQueue
        .groupBy { it.priority }
        .entries
        .sortedBy { it.key.priorityRank() }


    val shape = RoundedCornerShape(cardCornerRadius)

    Box(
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
            )
    ) {
        LazyColumn(
            modifier = Modifier
                .fillMaxWidth()
                .padding(
                    start = spaceLg,
                    end = spaceLg,
                    top = spaceLg
                ),
            contentPadding = PaddingValues(bottom = spaceLg),
            verticalArrangement = Arrangement.spacedBy(spaceSm)
        ) {
            if (groupedCargo.isEmpty()) {
                item(
                    key = "empty-state",
                    contentType = "empty"
                ) {
                    Box(
                        modifier = Modifier.fillParentMaxSize(),
                        contentAlignment = Alignment.Center
                    ) {
                        BasicText(
                            text = "No Pending Cargo",
                            style = TextStyle(
                                color = TextSecondary,
                                textAlign = TextAlign.Center
                            ),
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(spaceLg)
                        )
                    }
                }
            } else {
                groupedCargo.forEach { (priority, packages) ->
                    stickyHeader(
                        key = "header-${priority.name}",
                        contentType = "header")
                    {
                        CargoPriorityHeader(title = "${priority.name} CARGO (${packages.size})")
                    }

                    items(
                        items = packages,
                        key = { it.id },
                        contentType = { "package" }
                    ) { packageItem ->
                        CargoQueueItem(packageItem = packageItem)
                    }
                }
            }
        }
    }
}

@Composable
private fun CargoPriorityHeader(title: String, modifier: Modifier = Modifier) {
    Column(
        modifier = modifier
            .fillMaxWidth()
            .background(InkBlack)
    ) {
        BasicText(
            text = title,
            style = TextStyle(color = TextPrimary),
            modifier = Modifier.padding(spaceSm),
            maxLines = 1,
            overflow = TextOverflow.Ellipsis
        )
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(borderWidth)
                .background(Border)
        )
    }
}


@Composable
private fun CargoQueueItem(packageItem: Package, modifier: Modifier = Modifier) {
    Row(
        modifier = modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(spaceMd),
        verticalAlignment = Alignment.CenterVertically
    ) {
        PackagePriorityBadge(
            packageItem = packageItem,
            modifier = Modifier.weight(0.65f)
        )
        BasicText(
            text = packageItem.destinationHub.name,
            style = TextStyle(color = TextSecondary),
            modifier = Modifier.weight(0.35f),
            maxLines = 1,
            overflow = TextOverflow.Ellipsis
        )
    }
}
@Preview
@Composable
fun WarehouseCargoQueueListPreview() {
    val samplePackages = listOf(
        Package("PKG-001", 10.0, Priority.URGENT, WarehousePreviewData.originWarehouse, WarehousePreviewData.destinationWarehouse),
        Package("PKG-002", 5.0, Priority.STANDARD, WarehousePreviewData.originWarehouse, WarehousePreviewData.destinationWarehouse),
        Package("PKG-003", 2.5, Priority.LOW, WarehousePreviewData.originWarehouse, WarehousePreviewData.destinationWarehouse),
        Package("PKG-004", 8.0, Priority.URGENT, WarehousePreviewData.originWarehouse, WarehousePreviewData.destinationWarehouse),
        Package("PKG-055", 3.0, Priority.STANDARD, WarehousePreviewData.originWarehouse, WarehousePreviewData.destinationWarehouse),
        Package("PKG-905", 3.0, Priority.STANDARD, WarehousePreviewData.originWarehouse, WarehousePreviewData.destinationWarehouse),
        Package("PKG-805", 3.0, Priority.STANDARD, WarehousePreviewData.originWarehouse, WarehousePreviewData.destinationWarehouse),
        Package("PKG-705", 3.0, Priority.STANDARD, WarehousePreviewData.originWarehouse, WarehousePreviewData.destinationWarehouse),
        Package("PKG-605", 3.0, Priority.STANDARD, WarehousePreviewData.originWarehouse, WarehousePreviewData.destinationWarehouse),
        Package("PKG-505", 3.0, Priority.STANDARD, WarehousePreviewData.originWarehouse, WarehousePreviewData.destinationWarehouse),
        Package("PKG-405", 3.0, Priority.STANDARD, WarehousePreviewData.originWarehouse, WarehousePreviewData.destinationWarehouse),
        Package("PKG-305", 3.0, Priority.STANDARD, WarehousePreviewData.originWarehouse, WarehousePreviewData.destinationWarehouse),
        Package("PKG-105", 3.0, Priority.STANDARD, WarehousePreviewData.originWarehouse, WarehousePreviewData.destinationWarehouse),
        Package("PKG-205", 3.0, Priority.STANDARD, WarehousePreviewData.originWarehouse, WarehousePreviewData.destinationWarehouse),
        Package("PKG-213205", 3.0, Priority.STANDARD, WarehousePreviewData.originWarehouse, WarehousePreviewData.destinationWarehouse),
        Package("PKG-212222205", 3.0, Priority.STANDARD, WarehousePreviewData.originWarehouse, WarehousePreviewData.destinationWarehouse),
        Package("PKG-212105", 3.0, Priority.STANDARD, WarehousePreviewData.originWarehouse, WarehousePreviewData.destinationWarehouse),
        Package("PKG-2235", 3.0, Priority.STANDARD, WarehousePreviewData.originWarehouse, WarehousePreviewData.destinationWarehouse),
        Package("PKG-0225", 3.0, Priority.STANDARD, WarehousePreviewData.originWarehouse, WarehousePreviewData.destinationWarehouse),
        Package("PKG-22105", 3.0, Priority.STANDARD, WarehousePreviewData.originWarehouse, WarehousePreviewData.destinationWarehouse),
        Package("PKG-09024", 8.0, Priority.URGENT, WarehousePreviewData.originWarehouse, WarehousePreviewData.destinationWarehouse),
        Package("PKG-08024", 8.0, Priority.URGENT, WarehousePreviewData.originWarehouse, WarehousePreviewData.destinationWarehouse),
        Package("PKG-0022724", 8.0, Priority.URGENT, WarehousePreviewData.originWarehouse, WarehousePreviewData.destinationWarehouse),
        Package("PKG-08025", 8.0, Priority.URGENT, WarehousePreviewData.originWarehouse, WarehousePreviewData.destinationWarehouse),
        Package("PKG-07024", 8.0, Priority.URGENT, WarehousePreviewData.originWarehouse, WarehousePreviewData.destinationWarehouse),
        Package("PKG-088204", 8.0, Priority.URGENT, WarehousePreviewData.originWarehouse, WarehousePreviewData.destinationWarehouse),
        Package("PKG-09025", 8.0, Priority.URGENT, WarehousePreviewData.originWarehouse, WarehousePreviewData.destinationWarehouse),
        Package("PKG-085204", 8.0, Priority.URGENT, WarehousePreviewData.originWarehouse, WarehousePreviewData.destinationWarehouse),
        Package("PKG-520204", 8.0, Priority.URGENT, WarehousePreviewData.originWarehouse, WarehousePreviewData.destinationWarehouse),
        Package("PKG-02024", 8.0, Priority.URGENT, WarehousePreviewData.originWarehouse, WarehousePreviewData.destinationWarehouse),
        Package("PKG-5202504", 8.0, Priority.URGENT, WarehousePreviewData.originWarehouse, WarehousePreviewData.destinationWarehouse),
        Package("PKG-20204", 8.0, Priority.URGENT, WarehousePreviewData.originWarehouse, WarehousePreviewData.destinationWarehouse),
        Package("PKG-32004", 8.0, Priority.URGENT, WarehousePreviewData.originWarehouse, WarehousePreviewData.destinationWarehouse),
        Package("PKG-20014", 8.0, Priority.URGENT, WarehousePreviewData.originWarehouse, WarehousePreviewData.destinationWarehouse)
    )
    WarehouseCargoQueueList(cargoQueue = samplePackages)
}











