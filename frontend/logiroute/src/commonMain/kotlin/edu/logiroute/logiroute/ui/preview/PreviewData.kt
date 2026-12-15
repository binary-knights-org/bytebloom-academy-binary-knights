package edu.logiroute.logiroute.ui.preview

import domain.model.Package
import domain.model.Priority
import domain.model.RegionalZone
import domain.model.Vehicle
import domain.model.Warehouse

object WarehousePreviewData {
    val originWarehouse = Warehouse("WH-001", "HUB-001", RegionalZone.CENTRAL, 37.91, -88.46)
    val destinationWarehouse = Warehouse("WH-096", "HUB-096", RegionalZone.WEST, 34.60, -81.62)

    val longNameOriginWarehouse = Warehouse(
        "WH-LONG-001", "North American Regional Distribution Center",
        RegionalZone.NORTH, 44.27, -84.12
    )
    val longNameDestinationWarehouse = Warehouse(
        "WH-LONG-002", "Southern International Freight Consolidation Hub",
        RegionalZone.SOUTH, 34.60, -81.62
    )

    val activeWarehouse: Warehouse by lazy {
        val warehouse = Warehouse("WH-077", "Hub-077", RegionalZone.NORTH, 44.27, -84.12)

        warehouse.addPackage(Package("PKG-000001", 12.5, Priority.URGENT, warehouse, destinationWarehouse))
        warehouse.addPackage(Package("PKG-000200", 111.67, Priority.STANDARD, warehouse, destinationWarehouse))
        warehouse.addPackage(Package("PKG-000199", 281.07, Priority.LOW, warehouse, destinationWarehouse))

        val truck = Vehicle("TRK-0077", 10_000.0, 1.70, warehouse)
        truck.loadPackage(Package("LOAD-0077", 8_700.0, Priority.STANDARD, warehouse, destinationWarehouse))
        warehouse.addVehicle(truck)

        warehouse
    }

    val emptyWarehouse = Warehouse("WH-002", "Hub-002", RegionalZone.CENTRAL, 37.91, -88.46)

    val heavyWarehouse: Warehouse by lazy {
        val warehouse = Warehouse("WH-HEAVY", "Heavy Data Hub", RegionalZone.CENTRAL, 37.91, -88.46)

        repeat(50) { i ->
            warehouse.addPackage(
                Package(
                    id = "PKG-${(i + 1).toString().padStart(6, '0')}",
                    weight = 10.0 + (i * 37) % 290,
                    priority = Priority.entries[i % Priority.entries.size],
                    originHub = warehouse,
                    destinationHub = if (i % 2 == 0) destinationWarehouse else longNameDestinationWarehouse
                )
            )
        }

        val loadRatios = listOf(0.20, 0.50, 0.65, 0.80, 0.87, 0.95, 0.30, 1.00, 0.0, 0.72, 0.88, 0.40)
        repeat(12) { i ->
            val capacity = 8_000.0 + i * 500
            val truck = Vehicle(
                id = "TRK-${(i + 1).toString().padStart(4, '0')}",
                maxCapacityKg = capacity,
                costPerKm = 1.5 + i * 0.1,
                currentHub = warehouse
            )
            if (loadRatios[i] > 0.0) {
                truck.loadPackage(
                    Package(
                        "LOAD-${i + 1}",
                        capacity * loadRatios[i],
                        Priority.STANDARD,
                        warehouse,
                        destinationWarehouse
                    )
                )
            }
            warehouse.addVehicle(truck)
        }

        warehouse
    }

    val overloadedWarehouse: Warehouse by lazy {
        val warehouse = Warehouse("WH-OVER", "Overloaded Hub", RegionalZone.NORTH, 44.27, -84.12)

        repeat(8) { i ->
            warehouse.addPackage(
                Package(
                    id = "PKG-9${(i + 1).toString().padStart(5, '0')}",
                    weight = 550.0 + i * 25,
                    priority = Priority.entries[i % Priority.entries.size],
                    originHub = warehouse,
                    destinationHub = destinationWarehouse
                )
            )
        }
        warehouse.addVehicle(Vehicle("TRK-9001", 1_000.0, 1.70, warehouse))
        warehouse.addVehicle(Vehicle("TRK-9002", 1_000.0, 1.70, warehouse))

        warehouse
    }

}

object PackagePreviewData {
    val urgentPriorityPackage = Package(
        "PKG-000001", 12.5, Priority.URGENT,
        WarehousePreviewData.originWarehouse,
        WarehousePreviewData.destinationWarehouse
    )
    val standardPriorityPackage = Package(
        "PKG-000200", 111.67, Priority.STANDARD,
        WarehousePreviewData.originWarehouse,
        WarehousePreviewData.destinationWarehouse
    )
    val lowPriorityPackage = Package(
        "PKG-000199", 281.07, Priority.LOW,
        WarehousePreviewData.originWarehouse,
        WarehousePreviewData.destinationWarehouse
    )
}

object VehiclePreviewData {
    val sampleVehicle = Vehicle(
        "TRK-0012", 10000.0, 1.70,
        WarehousePreviewData.originWarehouse
    )
}

