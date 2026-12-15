package edu.logiroute.logiroute

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import edu.logiroute.logiroute.ui.components.PackagePriorityBadge
import edu.logiroute.logiroute.ui.components.WarehouseSummaryCard
import edu.logiroute.logiroute.ui.preview.PackagePreviewData
import edu.logiroute.logiroute.ui.preview.WarehousePreviewData
import edu.logiroute.logiroute.ui.theme.JetBlack
import edu.logiroute.logiroute.ui.theme.spaceLg
import edu.logiroute.logiroute.ui.theme.spaceSm

@Composable
fun App() {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(JetBlack)
            .padding(spaceLg),
        verticalArrangement = Arrangement.spacedBy(spaceSm)
    ) {
        WarehouseSummaryCard(
            warehouse = WarehousePreviewData.activeWarehouse,
            modifier = Modifier.fillMaxWidth()
        )

        PackagePriorityBadge(
            packageItem = PackagePreviewData.urgentPriorityPackage,
            modifier = Modifier.fillMaxWidth()
        )
    }
}
