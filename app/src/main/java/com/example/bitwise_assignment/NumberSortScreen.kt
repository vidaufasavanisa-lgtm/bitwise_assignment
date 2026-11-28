
package com.example.bitwise_assignment

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp

@Composable
fun NumberSortScreen(
    onBack: () -> Unit
) {

    var selectedAlgorithm by remember {
        mutableStateOf("Bubble Sort")
    }

    var ascending by remember {
        mutableStateOf(true)
    }

    var inputData by remember {
        mutableStateOf("")
    }

    var sortedResult by remember {
        mutableStateOf<List<Int>?>(null)
    }

    var errorMessage by remember {
        mutableStateOf<String?>(null)
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(BgColor)
            .statusBarsPadding()
            .verticalScroll(rememberScrollState())
            .imePadding()
            .padding(horizontal = 18.dp)
    ) {

        Spacer(Modifier.height(12.dp))

        // HEADER

        SortingHeader(
            title = "Number Sorting",
            subtitle = "Let's organize your numbers!",
            symbol = "123"
        )

        Spacer(Modifier.height(22.dp))

        // PREVIEW

        SortingPreviewCard(
            title = "NUMBER ORGANIZER",
            items = listOf("5", "1", "4", "2")
        )

        Spacer(Modifier.height(22.dp))

        // ALGORITHM

        SortingSectionTitle(
            number = "01",
            title = "Pilih Algoritma",
            subtitle = "Tentukan metode pengurutan data"
        )

        Spacer(Modifier.height(12.dp))

        SortingAlgorithmSelector(
            selectedAlgorithm = selectedAlgorithm,
            onAlgorithmSelected = {
                selectedAlgorithm = it
                sortedResult = null
                errorMessage = null
            }
        )

        Spacer(Modifier.height(22.dp))

        // SORTING MODE

        SortingSectionTitle(
            number = "02",
            title = "Sorting Mode",
            subtitle = "Pilih arah pengurutan angka"
        )

        Spacer(Modifier.height(12.dp))

        SortingModeSelector(
            ascending = ascending,
            onModeSelected = {
                ascending = it
                sortedResult = null
            }
        )

        Spacer(Modifier.height(22.dp))

        // INPUT

        SortingSectionTitle(
            number = "03",
            title = "Input Your Numbers",
            subtitle = "Masukkan angka yang ingin diurutkan"
        )

        Spacer(Modifier.height(12.dp))

        SortingInputCard(
            title = "Masukkan Data",
            description = "Pisahkan angka menggunakan koma atau spasi.",
            placeholder = "Contoh: 5, 1, 4, 2, 8",
            inputData = inputData,
            onInputChange = {
                inputData = it
                sortedResult = null
                errorMessage = null
            },
            errorMessage = errorMessage,
            keyboardType = KeyboardType.Number,
            onProcess = {

                val tokens = inputData.trim()
                    .split(Regex("[,\\s]+"))
                    .filter { it.isNotBlank() }

                val parsed = tokens.mapNotNull {
                    it.toIntOrNull()
                }

                when {
                    tokens.isEmpty() -> {
                        errorMessage = "Masukkan minimal satu angka."
                        sortedResult = null
                    }

                    parsed.size != tokens.size -> {
                        errorMessage =
                            "Data tidak valid. Masukkan angka bulat saja."
                        sortedResult = null
                    }

                    else -> {
                        sortedResult = sortData(
                            data = parsed,
                            algorithm = selectedAlgorithm,
                            ascending = ascending
                        )

                        errorMessage = null
                    }
                }
            }
        )

        // RESULT

        if (sortedResult != null) {

            Spacer(Modifier.height(24.dp))

            SortingSectionTitle(
                number = "04",
                title = "Sorting Result",
                subtitle = "Data berhasil diurutkan!"
            )

            Spacer(Modifier.height(12.dp))

            SortingResultCard(
                result = sortedResult!!.map { it.toString() },
                ascending = ascending,
                selectedAlgorithm = selectedAlgorithm,
                itemLabel = "angka",
                onReset = {
                    inputData = ""
                    sortedResult = null
                    errorMessage = null
                }
            )
        }

        Spacer(Modifier.height(24.dp))
    }
}
