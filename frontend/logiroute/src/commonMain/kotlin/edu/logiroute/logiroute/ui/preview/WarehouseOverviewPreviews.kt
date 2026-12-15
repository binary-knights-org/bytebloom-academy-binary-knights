package edu.logiroute.logiroute.ui.preview

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import edu.logiroute.logiroute.ui.components.WarehouseOperationalOverview
import edu.logiroute.logiroute.ui.theme.operationalOverviewPreviewHeight

@Preview(name = "Overview Heavy Data - Mobile", widthDp = 390, heightDp = 800)
@Composable
fun WarehouseOverviewHeavyDataMobilePreview() {
    WarehouseOperationalOverview(
        warehouse = WarehousePreviewData.heavyWarehouse,
        modifier = Modifier.fillMaxWidth().height(operationalOverviewPreviewHeight)
    )
}

@Preview(name = "Overview Heavy Data - Desktop", widthDp = 1200, heightDp = 800)
@Composable
fun WarehouseOverviewHeavyDataDesktopPreview() {
    WarehouseOperationalOverview(
        warehouse = WarehousePreviewData.heavyWarehouse,
        modifier = Modifier.fillMaxWidth().height(operationalOverviewPreviewHeight)
    )
}

@Preview(name = "Overview Overloaded", widthDp = 900, heightDp = 700)
@Composable
fun WarehouseOverviewOverloadedPreview() {
    WarehouseOperationalOverview(
        warehouse = WarehousePreviewData.overloadedWarehouse,
        modifier = Modifier.fillMaxWidth().height(operationalOverviewPreviewHeight)
    )
}

@Preview(name = "Overview Zero State - Mobile", widthDp = 390, heightDp = 800)
@Composable
fun WarehouseOverviewZeroStateMobilePreview() {
    WarehouseOperationalOverview(
        warehouse = WarehousePreviewData.emptyWarehouse,
        modifier = Modifier.fillMaxWidth().height(operationalOverviewPreviewHeight)
    )
}

@Preview(name = "Overview Zero State - Desktop", widthDp = 900, heightDp = 700)
@Composable
fun WarehouseOverviewZeroStateDesktopPreview() {
    WarehouseOperationalOverview(
        warehouse = WarehousePreviewData.emptyWarehouse,
        modifier = Modifier.fillMaxWidth().height(operationalOverviewPreviewHeight)
    )
}
