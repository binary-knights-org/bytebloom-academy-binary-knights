package edu.logiroute.logiroute.ui.preview

import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview
import edu.logiroute.logiroute.ui.components.PackagePriorityBadge
import edu.logiroute.logiroute.ui.components.WarehouseSummaryCard

@Preview(name = "Package Badge Urgent")
@Composable
fun PackagePriorityBadgeUrgentPreview() {
    PackagePriorityBadge(PackagePreviewData.urgentPriorityPackage)
}

@Preview(name = "Package Badge Standard")
@Composable
fun PackagePriorityBadgeStandardPreview() {
    PackagePriorityBadge(PackagePreviewData.standardPriorityPackage)
}

@Preview(name = "Package Badge Low")
@Composable
fun PackagePriorityBadgeLowPreview() {
    PackagePriorityBadge(PackagePreviewData.lowPriorityPackage)
}

@Preview(name = "Warehouse Summary Active Queue")
@Composable
fun WarehouseSummaryCardActivePreview() {
    WarehouseSummaryCard(WarehousePreviewData.activeWarehouse)
}

@Preview(name = "Warehouse Summary Empty Queue")
@Composable
fun WarehouseSummaryCardEmptyPreview() {
    WarehouseSummaryCard(WarehousePreviewData.emptyWarehouse)
}
