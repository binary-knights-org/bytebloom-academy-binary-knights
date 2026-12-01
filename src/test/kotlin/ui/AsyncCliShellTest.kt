
package ui

import io.mockk.mockk
import kotlinx.coroutines.test.runTest
import org.junit.jupiter.api.Assertions.assertTrue
import org.junit.jupiter.api.Test
import ui.cli.AsyncCliShell
import ui.cli.PackageClassificationCli
import ui.cli.SearchCli
import domain.repository.WarehouseRepository
import domain.usecase.routing.FindOptimalPathUseCase
import domain.usecase.telemetry.TrackActiveFleetUseCase
import java.io.ByteArrayInputStream
import java.io.ByteArrayOutputStream
import java.io.PrintStream

class AsyncCliShellTest {

    private val warehouseRepository =
        mockk<WarehouseRepository>(relaxed = true)

    private val findOptimalPathUseCase =
        mockk<FindOptimalPathUseCase>(relaxed = true)

    private val trackActiveFleetUseCase =
        mockk<TrackActiveFleetUseCase>(relaxed = true)

    private val packageClassificationCli =
        mockk<PackageClassificationCli>(relaxed = true)

    private val searchCli =
        mockk<SearchCli>(relaxed = true)

    private val shell = AsyncCliShell(
        warehouseRepository = warehouseRepository,
        findOptimalPathUseCase = findOptimalPathUseCase,
        trackActiveFleetUseCase = trackActiveFleetUseCase,
        packageClassificationCli = packageClassificationCli,
        searchCli = searchCli
    )

    @Test
    fun `should exit when option zero is selected`() = runTest {
        val output = captureOutput("0\n")

        assertTrue(output.contains("Goodbye!"))
    }

    @Test
    fun `should exit when input ends`() = runTest {
        val output = captureOutput("")

        assertTrue(output.contains("Goodbye!"))
    }

    @Test
    fun `should report invalid menu option`() = runTest {
        val output = captureOutput("9\n0\n")

        assertTrue(
            output.contains(
                "Invalid option. Please choose 0, 1, 2, 3, or 4."
            )
        )
    }

    private suspend fun captureOutput(input: String): String {
        val originalIn = System.`in`
        val originalOut = System.out
        val output = ByteArrayOutputStream()

        return try {
            System.setIn(ByteArrayInputStream(input.toByteArray()))
            System.setOut(PrintStream(output))

            shell.run()

            output.toString()
        } finally {
            System.setIn(originalIn)
            System.setOut(originalOut)
        }
    }
}
