
package com.example.bitwise_assignment

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.SwapVert
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private val sortingAlgorithms = listOf(
    "Bubble Sort",
    "Selection Sort",
    "Insertion Sort",
    "Merge Sort",
    "Quick Sort"
)

// ======================================
// SORTING ALGORITHMS
// ======================================

private fun bubbleSort(data: List<Int>, ascending: Boolean): List<Int> {
    val arr = data.toMutableList()

    for (i in arr.indices) {
        for (j in 0 until arr.size - i - 1) {
            val needSwap = if (ascending) {
                arr[j] > arr[j + 1]
            } else {
                arr[j] < arr[j + 1]
            }

            if (needSwap) {
                val temp = arr[j]
                arr[j] = arr[j + 1]
                arr[j + 1] = temp
            }
        }
    }

    return arr
}

private fun selectionSort(data: List<Int>, ascending: Boolean): List<Int> {
    val arr = data.toMutableList()

    for (i in arr.indices) {
        var selectedIndex = i

        for (j in i + 1 until arr.size) {
            val better = if (ascending) {
                arr[j] < arr[selectedIndex]
            } else {
                arr[j] > arr[selectedIndex]
            }

            if (better) selectedIndex = j
        }

        val temp = arr[i]
        arr[i] = arr[selectedIndex]
        arr[selectedIndex] = temp
    }

    return arr
}

private fun insertionSort(data: List<Int>, ascending: Boolean): List<Int> {
    val arr = data.toMutableList()

    for (i in 1 until arr.size) {
        val key = arr[i]
        var j = i - 1

        while (
            j >= 0 &&
            if (ascending) arr[j] > key else arr[j] < key
        ) {
            arr[j + 1] = arr[j]
            j--
        }

        arr[j + 1] = key
    }

    return arr
}

private fun mergeSort(data: List<Int>, ascending: Boolean): List<Int> {
    if (data.size <= 1) return data

    val middle = data.size / 2

    val left = mergeSort(data.subList(0, middle), ascending)
    val right = mergeSort(data.subList(middle, data.size), ascending)

    val merged = mutableListOf<Int>()

    var i = 0
    var j = 0

    while (i < left.size && j < right.size) {
        val takeLeft = if (ascending) {
            left[i] <= right[j]
        } else {
            left[i] >= right[j]
        }

        if (takeLeft) {
            merged.add(left[i++])
        } else {
            merged.add(right[j++])
        }
    }

    while (i < left.size) merged.add(left[i++])
    while (j < right.size) merged.add(right[j++])

    return merged
}

private fun quickSort(data: List<Int>, ascending: Boolean): List<Int> {
    if (data.size <= 1) return data

    val pivot = data[data.size / 2]

    val left = mutableListOf<Int>()
    val middle = mutableListOf<Int>()
    val right = mutableListOf<Int>()

    data.forEach { value ->
        when {
            value == pivot -> middle.add(value)

            (ascending && value < pivot) ||
                    (!ascending && value > pivot) -> left.add(value)

            else -> right.add(value)
        }
    }

    return quickSort(left, ascending) +
            middle +
            quickSort(right, ascending)
}

private fun runSorting(
    data: List<Int>,
    algorithm: String,
    ascending: Boolean
): List<Int> {

    return when (algorithm) {
        "Bubble Sort" -> bubbleSort(data, ascending)
        "Selection Sort" -> selectionSort(data, ascending)
        "Insertion Sort" -> insertionSort(data, ascending)
        "Merge Sort" -> mergeSort(data, ascending)
        "Quick Sort" -> quickSort(data, ascending)
        else -> data
    }
}

// ======================================
// SORTING SCREEN
// ======================================

@Composable
fun SortingScreen(onBack: () -> Unit) {

    var selectedAlgorithm by remember {
        mutableStateOf("Bubble Sort")
    }

    var ascending by remember {
        mutableStateOf(true)
    }

    // INPUT KOSONG SAAT PERTAMA DIBUKA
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

        // ==================================
        // HEADER
        // ==================================

        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {

            Column(
                modifier = Modifier.weight(1f)
            ) {

                Text(
                    text = "SORTING LAB",
                    fontSize = 11.sp,
                    fontWeight = FontWeight.ExtraBold,
                    color = Purple,
                    letterSpacing = 2.sp
                )

                Spacer(Modifier.height(5.dp))

                Text(
                    text = "Sorting",
                    fontSize = 30.sp,
                    fontWeight = FontWeight.ExtraBold,
                    color = TextDark
                )

                Text(
                    text = "Let's organize your numbers!",
                    fontSize = 13.sp,
                    color = TextGray
                )
            }

            // HEADER ICON
            Box(
                modifier = Modifier
                    .size(65.dp)
                    .clip(RoundedCornerShape(20.dp))
                    .background(Purple.copy(alpha = 0.16f)),
                contentAlignment = Alignment.Center
            ) {

                Icon(
                    imageVector = Icons.Default.SwapVert,
                    contentDescription = "Sorting",
                    tint = Purple,
                    modifier = Modifier.size(40.dp)
                )
            }
        }

        Spacer(Modifier.height(22.dp))

        // ==================================
        // DECORATIVE NUMBER PREVIEW
        // ==================================

        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(22.dp),
            colors = CardDefaults.cardColors(
                containerColor = Color(0xFF35205F)
            )
        ) {

            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(18.dp)
            ) {

                Text(
                    text = "NUMBER ORGANIZER",
                    color = Color(0xFFC9B4FF),
                    fontSize = 10.sp,
                    fontWeight = FontWeight.Bold,
                    letterSpacing = 1.5.sp
                )

                Spacer(Modifier.height(14.dp))

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.Center,
                    verticalAlignment = Alignment.CenterVertically
                ) {

                    listOf("5", "1", "4", "2").forEachIndexed { index, number ->

                        Box(
                            modifier = Modifier
                                .weight(1f)
                                .padding(horizontal = 3.dp)
                                .height(48.dp)
                                .clip(RoundedCornerShape(11.dp))
                                .background(
                                    if (index == 1) Color(0xFFB68AFF)
                                    else Color(0xFF7041BB)
                                ),
                            contentAlignment = Alignment.Center
                        ) {

                            Text(
                                text = number,
                                fontSize = 21.sp,
                                color = Color.White,
                                fontWeight = FontWeight.ExtraBold
                            )
                        }
                    }
                }

                Spacer(Modifier.height(12.dp))

                Text(
                    text = "Arrange • Compare • Sort",
                    color = Color.White.copy(alpha = 0.85f),
                    fontSize = 12.sp,
                    modifier = Modifier.align(Alignment.CenterHorizontally)
                )
            }
        }

        Spacer(Modifier.height(22.dp))

        // ==================================
        // PILIH ALGORITMA
        // ==================================

        SortingSectionTitle(
            number = "01",
            title = "Pilih Algoritma",
            subtitle = "Tentukan metode pengurutan data"
        )

        Spacer(Modifier.height(12.dp))

        sortingAlgorithms.chunked(2).forEachIndexed { rowIndex, rowItems ->

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {

                rowItems.forEach { algorithm ->

                    val selected = selectedAlgorithm == algorithm

                    Card(
                        onClick = {
                            selectedAlgorithm = algorithm
                            sortedResult = null
                            errorMessage = null
                        },
                        modifier = Modifier
                            .weight(1f)
                            .height(76.dp),
                        shape = RoundedCornerShape(16.dp),
                        colors = CardDefaults.cardColors(
                            containerColor = if (selected) {
                                Purple.copy(alpha = 0.18f)
                            } else {
                                CardBgColor
                            }
                        ),
                        border = BorderStroke(
                            width = if (selected) 1.7.dp else 1.dp,
                            color = if (selected) Purple else BorderColor
                        )
                    ) {

                        Row(
                            modifier = Modifier
                                .fillMaxSize()
                                .padding(horizontal = 10.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {

                            Box(
                                modifier = Modifier
                                    .size(34.dp)
                                    .clip(RoundedCornerShape(10.dp))
                                    .background(
                                        if (selected) Purple else Purple.copy(alpha = 0.12f)
                                    ),
                                contentAlignment = Alignment.Center
                            ) {

                                Text(
                                    text = when (algorithm) {
                                        "Bubble Sort" -> "B"
                                        "Selection Sort" -> "S"
                                        "Insertion Sort" -> "I"
                                        "Merge Sort" -> "M"
                                        else -> "Q"
                                    },
                                    fontSize = 17.sp,
                                    fontWeight = FontWeight.ExtraBold,
                                    color = if (selected) Color.White else Purple
                                )
                            }

                            Spacer(Modifier.width(8.dp))

                            Column(
                                modifier = Modifier.weight(1f)
                            ) {

                                Text(
                                    text = algorithm,
                                    fontSize = 11.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = TextDark,
                                    lineHeight = 14.sp
                                )

                                Text(
                                    text = if (selected) "Selected" else "Choose",
                                    fontSize = 9.sp,
                                    color = if (selected) Purple else TextGray
                                )
                            }

                            if (selected) {
                                Icon(
                                    imageVector = Icons.Default.Check,
                                    contentDescription = "Selected",
                                    tint = Purple,
                                    modifier = Modifier.size(15.dp)
                                )
                            }
                        }
                    }
                }

                if (rowItems.size == 1) {
                    Spacer(Modifier.weight(1f))
                }
            }

            if (rowIndex != sortingAlgorithms.chunked(2).lastIndex) {
                Spacer(Modifier.height(10.dp))
            }
        }

        Spacer(Modifier.height(22.dp))

        // ==================================
        // MODE SORTING
        // ==================================

        SortingSectionTitle(
            number = "02",
            title = "Sorting Mode",
            subtitle = "Pilih arah pengurutan angka"
        )

        Spacer(Modifier.height(12.dp))

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(10.dp)
        ) {

            SortingModeCard(
                title = "Ascending",
                subtitle = "Kecil ke besar",
                symbol = "↑",
                selected = ascending,
                modifier = Modifier.weight(1f)
            ) {
                ascending = true
                sortedResult = null
            }

            SortingModeCard(
                title = "Descending",
                subtitle = "Besar ke kecil",
                symbol = "↓",
                selected = !ascending,
                modifier = Modifier.weight(1f)
            ) {
                ascending = false
                sortedResult = null
            }
        }

        Spacer(Modifier.height(22.dp))

        // ==================================
        // INPUT DATA
        // ==================================

        SortingSectionTitle(
            number = "03",
            title = "Input Your Numbers",
            subtitle = "Masukkan angka yang ingin diurutkan"
        )

        Spacer(Modifier.height(12.dp))

        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(20.dp),
            colors = CardDefaults.cardColors(
                containerColor = CardBgColor
            ),
            border = BorderStroke(1.dp, BorderColor)
        ) {

            Column(
                modifier = Modifier.padding(16.dp)
            ) {

                Text(
                    text = "Masukkan Data",
                    fontSize = 14.sp,
                    fontWeight = FontWeight.Bold,
                    color = TextDark
                )

                Spacer(Modifier.height(5.dp))

                Text(
                    text = "Pisahkan angka menggunakan koma atau spasi.",
                    fontSize = 11.sp,
                    color = TextGray
                )

                Spacer(Modifier.height(12.dp))

                OutlinedTextField(
                    value = inputData,
                    onValueChange = {
                        inputData = it
                        sortedResult = null
                        errorMessage = null
                    },
                    modifier = Modifier.fillMaxWidth(),
                    placeholder = {
                        Text(
                            text = "Contoh: 5, 1, 4, 2, 8",
                            color = TextGray.copy(alpha = 0.8f),
                            fontSize = 13.sp
                        )
                    },
                    minLines = 2,
                    shape = RoundedCornerShape(14.dp),
                    keyboardOptions = KeyboardOptions(
                        keyboardType = KeyboardType.Number
                    ),
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedContainerColor = BgColor,
                        unfocusedContainerColor = BgColor,
                        focusedBorderColor = Purple,
                        unfocusedBorderColor = BorderColor,
                        focusedTextColor = TextDark,
                        unfocusedTextColor = TextDark,
                        cursorColor = Purple
                    )
                )

                if (errorMessage != null) {

                    Spacer(Modifier.height(8.dp))

                    Text(
                        text = errorMessage.orEmpty(),
                        color = MaterialTheme.colorScheme.error,
                        fontSize = 12.sp
                    )
                }

                Spacer(Modifier.height(16.dp))

                Button(
                    onClick = {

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
                                errorMessage = "Data tidak valid. Masukkan angka bulat saja."
                                sortedResult = null
                            }

                            else -> {
                                sortedResult = runSorting(
                                    parsed,
                                    selectedAlgorithm,
                                    ascending
                                )
                                errorMessage = null
                            }
                        }
                    },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(52.dp),
                    shape = RoundedCornerShape(15.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = Purple
                    )
                ) {

                    Text(
                        text = "▶   Proses Sorting",
                        fontSize = 14.sp,
                        color = Color.White,
                        fontWeight = FontWeight.Bold
                    )
                }
            }
        }

        // ==================================
        // HASIL SORTING
        // ==================================

        if (sortedResult != null) {

            Spacer(Modifier.height(24.dp))

            SortingSectionTitle(
                number = "04",
                title = "Sorting Result",
                subtitle = "Data berhasil diurutkan!"
            )

            Spacer(Modifier.height(12.dp))

            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(22.dp),
                colors = CardDefaults.cardColors(
                    containerColor = CardBgColor
                ),
                border = BorderStroke(1.dp, BorderColor)
            ) {

                Column(
                    modifier = Modifier.padding(16.dp)
                ) {

                    // STATUS MODE
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clip(RoundedCornerShape(12.dp))
                            .background(Purple.copy(alpha = 0.14f))
                            .padding(12.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {

                        Box(
                            modifier = Modifier
                                .size(35.dp)
                                .clip(RoundedCornerShape(10.dp))
                                .background(Purple),
                            contentAlignment = Alignment.Center
                        ) {

                            Icon(
                                imageVector = Icons.Default.Check,
                                contentDescription = "Success",
                                tint = Color.White,
                                modifier = Modifier.size(22.dp)
                            )
                        }

                        Spacer(Modifier.width(10.dp))

                        Column {
                            Text(
                                text = if (ascending) "Ascending" else "Descending",
                                fontSize = 14.sp,
                                fontWeight = FontWeight.Bold,
                                color = Purple
                            )

                            Text(
                                text = if (ascending) {
                                    "Kecil ke besar"
                                } else {
                                    "Besar ke kecil"
                                },
                                fontSize = 11.sp,
                                color = TextGray
                            )
                        }
                    }

                    Spacer(Modifier.height(20.dp))

                    Text(
                        text = "DATA TERURUT",
                        fontSize = 11.sp,
                        fontWeight = FontWeight.ExtraBold,
                        letterSpacing = 1.2.sp,
                        color = TextGray
                    )

                    Spacer(Modifier.height(12.dp))


// HASIL SORTING DALAM GRID 5 KOLOM
                    Column(
                        modifier = Modifier.fillMaxWidth(),
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {

                        sortedResult!!.chunked(5).forEach { rowNumbers ->

                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.spacedBy(8.dp)
                            ) {

                                rowNumbers.forEachIndexed { index, number ->

                                    val actualIndex =
                                        sortedResult!!.indexOf(number)

                                    val isAccent =
                                        actualIndex == 0 ||
                                                actualIndex == sortedResult!!.lastIndex

                                    Box(
                                        modifier = Modifier
                                            .weight(1f)
                                            .height(52.dp)
                                            .clip(RoundedCornerShape(12.dp))
                                            .background(
                                                if (isAccent) {
                                                    Purple
                                                } else {
                                                    Purple.copy(alpha = 0.14f)
                                                }
                                            ),
                                        contentAlignment = Alignment.Center
                                    ) {

                                        Text(
                                            text = number.toString(),
                                            fontSize = 17.sp,
                                            fontWeight = FontWeight.ExtraBold,
                                            color = if (isAccent) {
                                                Color.White
                                            } else {
                                                TextDark
                                            }
                                        )
                                    }
                                }

                                // Ruang kosong jika jumlah angka kurang dari 5
                                repeat(5 - rowNumbers.size) {
                                    Spacer(
                                        modifier = Modifier.weight(1f)
                                    )
                                }
                            }
                        }
                    }


                    Spacer(Modifier.height(12.dp))

                    Text(
                        text = "Geser untuk melihat semua angka",
                        fontSize = 10.sp,
                        color = TextGray
                    )

                    Spacer(Modifier.height(20.dp))

                    HorizontalDivider(
                        color = BorderColor,
                        thickness = 1.dp
                    )

                    Spacer(Modifier.height(16.dp))

                    Text(
                        text = "ALGORITHM USED",
                        fontSize = 10.sp,
                        fontWeight = FontWeight.Bold,
                        letterSpacing = 1.2.sp,
                        color = TextGray,
                        modifier = Modifier.fillMaxWidth(),
                        textAlign = TextAlign.Center
                    )

                    Spacer(Modifier.height(5.dp))

                    Text(
                        text = selectedAlgorithm,
                        fontSize = 19.sp,
                        fontWeight = FontWeight.ExtraBold,
                        color = Purple,
                        modifier = Modifier.fillMaxWidth(),
                        textAlign = TextAlign.Center
                    )

                    Spacer(Modifier.height(18.dp))

                    OutlinedButton(
                        onClick = {
                            inputData = ""
                            sortedResult = null
                            errorMessage = null
                        },
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(48.dp),
                        shape = RoundedCornerShape(14.dp),
                        border = BorderStroke(1.dp, Purple)
                    ) {

                        Text(
                            text = "+   Urutkan Data Baru",
                            color = Purple,
                            fontWeight = FontWeight.Bold,
                            fontSize = 13.sp
                        )
                    }
                }
            }
        }

        Spacer(Modifier.height(24.dp))
    }
}

// ======================================
// SECTION TITLE
// ======================================

@Composable
private fun SortingSectionTitle(
    number: String,
    title: String,
    subtitle: String
) {

    Row(
        verticalAlignment = Alignment.CenterVertically
    ) {

        Box(
            modifier = Modifier
                .size(34.dp)
                .clip(RoundedCornerShape(11.dp))
                .background(Purple),
            contentAlignment = Alignment.Center
        ) {

            Text(
                text = number,
                fontSize = 12.sp,
                fontWeight = FontWeight.ExtraBold,
                color = Color.White
            )
        }

        Spacer(Modifier.width(11.dp))

        Column {

            Text(
                text = title,
                fontSize = 16.sp,
                fontWeight = FontWeight.Bold,
                color = TextDark
            )

            Text(
                text = subtitle,
                fontSize = 11.sp,
                color = TextGray
            )
        }
    }
}

// ======================================
// SORTING MODE CARD
// ======================================

@Composable
private fun SortingModeCard(
    title: String,
    subtitle: String,
    symbol: String,
    selected: Boolean,
    modifier: Modifier = Modifier,
    onClick: () -> Unit
) {

    Card(
        modifier = modifier
            .height(90.dp)
            .clickable(onClick = onClick),
        shape = RoundedCornerShape(17.dp),
        colors = CardDefaults.cardColors(
            containerColor = if (selected) {
                Purple.copy(alpha = 0.16f)
            } else {
                CardBgColor
            }
        ),
        border = BorderStroke(
            width = if (selected) 1.7.dp else 1.dp,
            color = if (selected) Purple else BorderColor
        )
    ) {

        Row(
            modifier = Modifier
                .fillMaxSize()
                .padding(12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {

            Text(
                text = symbol,
                fontSize = 29.sp,
                fontWeight = FontWeight.ExtraBold,
                color = Purple
            )

            Spacer(Modifier.width(9.dp))

            Column(
                modifier = Modifier.weight(1f)
            ) {

                Text(
                    text = title,
                    fontSize = 12.sp,
                    fontWeight = FontWeight.Bold,
                    color = TextDark
                )

                Spacer(Modifier.height(3.dp))

                Text(
                    text = subtitle,
                    fontSize = 10.sp,
                    color = TextGray
                )

                if (selected) {

                    Text(
                        text = "SELECTED",
                        fontSize = 8.sp,
                        fontWeight = FontWeight.ExtraBold,
                        color = Purple
                    )
                }
            }
        }
    }
}
