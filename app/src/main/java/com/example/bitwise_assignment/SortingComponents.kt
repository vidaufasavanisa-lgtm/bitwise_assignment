package com.example.bitwise_assignment

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Check
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

// =====================================
// SECTION TITLE
// =====================================

@Composable
fun SortingSectionTitle(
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

// =====================================
// ALGORITHM CARD
// =====================================

@Composable
fun SortingAlgorithmSelector(
    selectedAlgorithm: String,
    onAlgorithmSelected: (String) -> Unit
) {
    sortingAlgorithms.chunked(2).forEachIndexed { rowIndex, rowItems ->

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(10.dp)
        ) {

            rowItems.forEach { algorithm ->

                val selected = selectedAlgorithm == algorithm

                Card(
                    onClick = {
                        onAlgorithmSelected(algorithm)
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
                                    if (selected) Purple
                                    else Purple.copy(alpha = 0.12f)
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
}

// =====================================
// SORTING MODE CARD
// =====================================

@Composable
fun SortingModeSelector(
    ascending: Boolean,
    onModeSelected: (Boolean) -> Unit
) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(10.dp)
    ) {

        SortingModeCard(
            title = "Ascending",
            subtitle = "A ke Z / Kecil ke besar",
            symbol = "↑",
            selected = ascending,
            modifier = Modifier.weight(1f)
        ) {
            onModeSelected(true)
        }

        SortingModeCard(
            title = "Descending",
            subtitle = "Z ke A / Besar ke kecil",
            symbol = "↓",
            selected = !ascending,
            modifier = Modifier.weight(1f)
        ) {
            onModeSelected(false)
        }
    }
}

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

// =====================================
// INPUT CARD
// =====================================

@Composable
fun SortingInputCard(
    title: String,
    description: String,
    placeholder: String,
    inputData: String,
    onInputChange: (String) -> Unit,
    onProcess: () -> Unit,
    errorMessage: String?,
    keyboardType: androidx.compose.ui.text.input.KeyboardType
) {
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
                text = title,
                fontSize = 14.sp,
                fontWeight = FontWeight.Bold,
                color = TextDark
            )

            Spacer(Modifier.height(5.dp))

            Text(
                text = description,
                fontSize = 11.sp,
                color = TextGray
            )

            Spacer(Modifier.height(12.dp))

            OutlinedTextField(
                value = inputData,
                onValueChange = onInputChange,
                modifier = Modifier.fillMaxWidth(),
                placeholder = {
                    Text(
                        text = placeholder,
                        color = TextGray.copy(alpha = 0.8f),
                        fontSize = 13.sp
                    )
                },
                minLines = 2,
                shape = RoundedCornerShape(14.dp),
                keyboardOptions = androidx.compose.foundation.text.KeyboardOptions(
                    keyboardType = keyboardType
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
                    text = errorMessage,
                    color = MaterialTheme.colorScheme.error,
                    fontSize = 12.sp
                )
            }

            Spacer(Modifier.height(16.dp))

            Button(
                onClick = onProcess,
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
}

// =====================================
// RESULT CARD
// =====================================

@Composable
fun SortingResultCard(
    result: List<String>,
    ascending: Boolean,
    selectedAlgorithm: String,
    itemLabel: String,
    onReset: () -> Unit
) {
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
                            "Urutan naik"
                        } else {
                            "Urutan turun"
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

            Column(
                modifier = Modifier.fillMaxWidth(),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {

                result.chunked(5).forEachIndexed { rowIndex, rowItems ->

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {

                        rowItems.forEachIndexed { columnIndex, item ->

                            val actualIndex = rowIndex * 5 + columnIndex

                            val isAccent =
                                actualIndex == 0 ||
                                        actualIndex == result.lastIndex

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
                                    text = item,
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

                        repeat(5 - rowItems.size) {
                            Spacer(Modifier.weight(1f))
                        }
                    }
                }
            }

            Spacer(Modifier.height(12.dp))

            Text(
                text = "Jumlah $itemLabel: ${result.size}",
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
                onClick = onReset,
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

// =====================================
// COMMON HEADER
// =====================================

@Composable
fun SortingHeader(
    title: String,
    subtitle: String,
    symbol: String
) {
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
                text = title,
                fontSize = 30.sp,
                fontWeight = FontWeight.ExtraBold,
                color = TextDark
            )

            Text(
                text = subtitle,
                fontSize = 13.sp,
                color = TextGray
            )
        }

        Spacer(Modifier.width(12.dp))

        Box(
            modifier = Modifier
                .size(65.dp)
                .clip(RoundedCornerShape(20.dp))
                .background(Purple.copy(alpha = 0.16f)),
            contentAlignment = Alignment.Center
        ) {
            Text(
                text = symbol,
                fontSize = if (symbol.length > 2) 22.sp else 35.sp,
                fontWeight = FontWeight.ExtraBold,
                color = Purple,
                maxLines = 1,
                softWrap = false,
                textAlign = TextAlign.Center
            )
        }
    }
}

// =====================================
// PREVIEW CARD
// =====================================

@Composable
fun SortingPreviewCard(
    title: String,
    items: List<String>
) {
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
                text = title,
                color = Color(0xFFC9B4FF),
                fontSize = 10.sp,
                fontWeight = FontWeight.Bold,
                letterSpacing = 1.5.sp
            )

            Spacer(Modifier.height(14.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(6.dp)
            ) {

                items.forEachIndexed { index, item ->

                    Box(
                        modifier = Modifier
                            .weight(1f)
                            .height(48.dp)
                            .clip(RoundedCornerShape(11.dp))
                            .background(
                                if (index == 1) Color(0xFFB68AFF)
                                else Color(0xFF7041BB)
                            ),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = item,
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
}