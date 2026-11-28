
package com.example.bitwise_assignment

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp

@Composable
fun LetterSortScreen(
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
        mutableStateOf<List<Char>?>(null)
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
            title = "Letter Sorting",
            subtitle = "Let's organize your letters!",
            symbol = "ABC"
        )

        Spacer(Modifier.height(22.dp))

        // PREVIEW

        SortingPreviewCard(
            title = "LETTER ORGANIZER",
            items = listOf("D", "A", "C", "B")
        )

        Spacer(Modifier.height(22.dp))

        // ALGORITHM

        SortingSectionTitle(
            number = "01",
            title = "Pilih Algoritma",
            subtitle = "Tentukan metode pengurutan huruf"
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
            subtitle = "Pilih arah pengurutan huruf"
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
            title = "Input Your Letters",
            subtitle = "Masukkan huruf A sampai Z"
        )

        Spacer(Modifier.height(12.dp))

        SortingInputCard(
            title = "Masukkan Data",
            description = "Pisahkan huruf menggunakan koma atau spasi.",
            placeholder = "Contoh: D, A, C, B, E",
            inputData = inputData,
            onInputChange = {
                inputData = it
                sortedResult = null
                errorMessage = null
            },
            errorMessage = errorMessage,
            keyboardType = KeyboardType.Text,
            onProcess = {

                val tokens = inputData.trim()
                    .split(Regex("[,\\s]+"))
                    .filter { it.isNotBlank() }

                val normalizedTokens = tokens.map {
                    it.uppercase()
                }

                when {
                    tokens.isEmpty() -> {
                        errorMessage = "Masukkan minimal satu huruf."
                        sortedResult = null
                    }

                    normalizedTokens.any {
                        it.length != 1 ||
                                it[0] !in 'A'..'Z'
                    } -> {
                        errorMessage =
                            "Data tidak valid. Gunakan huruf A sampai Z saja."
                        sortedResult = null
                    }

                    else -> {

                        val letters = normalizedTokens.map {
                            it[0]
                        }

                        sortedResult = sortData(
                            data = letters,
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
                subtitle = "Huruf berhasil diurutkan!"
            )

            Spacer(Modifier.height(12.dp))

            SortingResultCard(
                result = sortedResult!!.map { it.toString() },
                ascending = ascending,
                selectedAlgorithm = selectedAlgorithm,
                itemLabel = "huruf",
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
