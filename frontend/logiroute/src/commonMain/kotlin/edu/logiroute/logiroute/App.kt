package edu.logiroute.logiroute

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import edu.logiroute.logiroute.ui.components.WarehouseOperationalOverview
import edu.logiroute.logiroute.ui.preview.WarehousePreviewData
import edu.logiroute.logiroute.ui.theme.JetBlack
import edu.logiroute.logiroute.ui.theme.spaceLg

@Composable
fun App() {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(JetBlack)
            .padding(spaceLg),
    ) {
        WarehouseOperationalOverview(
            warehouse = WarehousePreviewData.overloadedWarehouse,
            modifier = Modifier.fillMaxWidth()
        )
    }
}
