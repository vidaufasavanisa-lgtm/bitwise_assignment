package com.example.bitwise_assignment

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.SportsEsports
import androidx.compose.material.icons.filled.Checklist
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import java.util.Locale

// ======================================
// PROJECTS SCREEN
// ======================================

@Composable
fun ProjectsScreen(
    onLearningClick: () -> Unit,
    onQuizClick: () -> Unit,
    onQuestionnaireClick: () -> Unit,
    onGamesClick: () -> Unit,
    onTodoClick: (() -> Unit)? = null,
    onPollingClick: () -> Unit = {}
) {

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(BgColor)
            .verticalScroll(rememberScrollState())
            .imePadding()
            .padding(16.dp)
    ) {

        AppHeader()

        Spacer(Modifier.height(30.dp))

        Text(
            "EXPLORE",
            color = Purple,
            fontSize = 18.sp,
            fontWeight = FontWeight.Bold,
            letterSpacing = 1.sp
        )

        Spacer(Modifier.height(16.dp))

        // 1. LEARNING
        Card(
            onClick = onLearningClick,
            shape = RoundedCornerShape(24.dp),
            colors = CardDefaults.cardColors(
                containerColor = CardBgColor
            ),
            border = BorderStroke(1.dp, BorderColor),
            modifier = Modifier.fillMaxWidth()
        ) {

            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(18.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {

                LearningIllustration()

                Column(
                    modifier = Modifier
                        .weight(1f)
                        .padding(horizontal = 14.dp)
                ) {

                    Text(
                        "Learning",
                        fontSize = 18.sp,
                        fontWeight = FontWeight.Bold,
                        color = TextDark
                    )

                    Spacer(Modifier.height(4.dp))

                    Text(
                        "Materi & kalkulator interaktif (Pencabangan, GeoMath, Bilangan & Sorting)",
                        fontSize = 13.sp,
                        color = TextGray
                    )
                }

                ArrowCardButton()
            }
        }

        Spacer(Modifier.height(14.dp))

        // 2. KUIS
        Card(
            onClick = onQuizClick,
            shape = RoundedCornerShape(24.dp),
            colors = CardDefaults.cardColors(
                containerColor = CardBgColor
            ),
            border = BorderStroke(1.dp, BorderColor),
            modifier = Modifier.fillMaxWidth()
        ) {

            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(18.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {

                QuizIllustration()

                Column(
                    modifier = Modifier
                        .weight(1f)
                        .padding(horizontal = 14.dp)
                ) {

                    Text(
                        "Kuis",
                        fontSize = 18.sp,
                        fontWeight = FontWeight.Bold,
                        color = TextDark
                    )

                    Spacer(Modifier.height(4.dp))

                    Text(
                        "Uji pemahamanmu lewat kuis interaktif",
                        fontSize = 13.sp,
                        color = TextGray
                    )
                }

                ArrowCardButton()
            }
        }

        Spacer(Modifier.height(14.dp))

        // 3. KUESIONER
        Card(
            onClick = onQuestionnaireClick,
            shape = RoundedCornerShape(24.dp),
            colors = CardDefaults.cardColors(
                containerColor = CardBgColor
            ),
            border = BorderStroke(1.dp, BorderColor),
            modifier = Modifier.fillMaxWidth()
        ) {

            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(18.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {

                QuestionnaireIllustration()

                Column(
                    modifier = Modifier
                        .weight(1f)
                        .padding(horizontal = 14.dp)
                ) {

                    Text(
                        "Kuesioner",
                        fontSize = 18.sp,
                        fontWeight = FontWeight.Bold,
                        color = TextDark
                    )

                    Spacer(Modifier.height(4.dp))

                    Text(
                        "Isi kuesioner kebiasaan & preferensi",
                        fontSize = 13.sp,
                        color = TextGray
                    )
                }

                ArrowCardButton()
            }
        }

        Spacer(Modifier.height(14.dp))

        // 4. GAMES
        Card(
            onClick = onGamesClick,
            shape = RoundedCornerShape(24.dp),
            colors = CardDefaults.cardColors(
                containerColor = CardBgColor
            ),
            border = BorderStroke(1.dp, BorderColor),
            modifier = Modifier.fillMaxWidth()
        ) {

            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(18.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {

                Box(
                    modifier = Modifier
                        .size(56.dp)
                        .clip(RoundedCornerShape(16.dp))
                        .background(Purple.copy(alpha = 0.15f)),
                    contentAlignment = Alignment.Center
                ) {

                    Icon(
                        imageVector = Icons.Default.SportsEsports,
                        contentDescription = "Games",
                        tint = Purple,
                        modifier = Modifier.size(32.dp)
                    )
                }

                Column(
                    modifier = Modifier
                        .weight(1f)
                        .padding(horizontal = 14.dp)
                ) {

                    Text(
                        "Games",
                        fontSize = 18.sp,
                        fontWeight = FontWeight.Bold,
                        color = TextDark
                    )

                    Spacer(Modifier.height(4.dp))

                    Text(
                        "Belajar sambil bermain melalui berbagai game interaktif",
                        fontSize = 13.sp,
                        color = TextGray
                    )
                }

                ArrowCardButton()
            }
        }

        Spacer(Modifier.height(14.dp))

        // 5. TODO LIST (ROOM DATABASE)
        Card(
            onClick = { onTodoClick?.invoke() },
            shape = RoundedCornerShape(24.dp),
            colors = CardDefaults.cardColors(
                containerColor = CardBgColor
            ),
            border = BorderStroke(1.dp, BorderColor),
            modifier = Modifier.fillMaxWidth()
        ) {

            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(18.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {

                Box(
                    modifier = Modifier
                        .size(56.dp)
                        .clip(RoundedCornerShape(16.dp))
                        .background(Color(0xFF7C4DFF).copy(alpha = 0.15f)),
                    contentAlignment = Alignment.Center
                ) {

                    Icon(
                        imageVector = Icons.Default.Checklist,
                        contentDescription = "ToDo List",
                        tint = Color(0xFF7C4DFF),
                        modifier = Modifier.size(32.dp)
                    )
                }

                Column(
                    modifier = Modifier
                        .weight(1f)
                        .padding(horizontal = 14.dp)
                ) {

                    Text(
                        "ToDo List",
                        fontSize = 18.sp,
                        fontWeight = FontWeight.Bold,
                        color = TextDark
                    )

                    Spacer(Modifier.height(4.dp))

                    Text(
                        "Kelola daftar tugas harian menggunakan SQLite Room Database",
                        fontSize = 13.sp,
                        color = TextGray
                    )
                }

                ArrowCardButton()
            }
        }

        Spacer(Modifier.height(14.dp))

        // 6. POLLING KELAS
        Card(
            onClick = onPollingClick,
            shape = RoundedCornerShape(24.dp),
            colors = CardDefaults.cardColors(
                containerColor = CardBgColor
            ),
            border = BorderStroke(1.dp, BorderColor),
            modifier = Modifier.fillMaxWidth()
        ) {

            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(18.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {

                PollingIllustration()

                Column(
                    modifier = Modifier
                        .weight(1f)
                        .padding(horizontal = 14.dp)
                ) {

                    Text(
                        "Polling Kelas",
                        fontSize = 18.sp,
                        fontWeight = FontWeight.Bold,
                        color = TextDark
                    )

                    Spacer(Modifier.height(4.dp))

                    Text(
                        "Isi data berat, tinggi, ukuran baju & sepatu kelasmu",
                        fontSize = 13.sp,
                        color = TextGray
                    )
                }

                ArrowCardButton()
            }
        }
    }
}

// ======================================
// REUSABLE ARROW BUTTON
// ======================================

@Composable
private fun ArrowCardButton() {

    Box(
        modifier = Modifier
            .size(40.dp)
            .clip(RoundedCornerShape(12.dp))
            .background(Purple),
        contentAlignment = Alignment.Center
    ) {

        Text(
            "→",
            fontSize = 18.sp,
            fontWeight = FontWeight.Bold,
            color = Color.White
        )
    }
}

// ======================================
// REUSABLE SORTING MENU CARD
// ======================================

@Composable
private fun SortingMenuCard(
    symbol: String,
    title: String,
    description: String,
    onClick: () -> Unit
) {

    Card(
        onClick = onClick,
        shape = RoundedCornerShape(24.dp),
        colors = CardDefaults.cardColors(
            containerColor = CardBgColor
        ),
        border = BorderStroke(1.dp, BorderColor),
        modifier = Modifier.fillMaxWidth()
    ) {

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(18.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {

            Box(
                modifier = Modifier
                    .size(56.dp)
                    .clip(RoundedCornerShape(16.dp))
                    .background(Purple.copy(alpha = 0.15f)),
                contentAlignment = Alignment.Center
            ) {

                Text(
                    text = symbol,
                    fontSize = if (symbol.length > 1) 16.sp else 28.sp,
                    fontWeight = FontWeight.ExtraBold,
                    color = Purple
                )
            }

            Column(
                modifier = Modifier
                    .weight(1f)
                    .padding(horizontal = 14.dp)
            ) {

                Text(
                    title,
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold,
                    color = TextDark
                )

                Spacer(Modifier.height(4.dp))

                Text(
                    description,
                    fontSize = 13.sp,
                    color = TextGray
                )
            }

            ArrowCardButton()
        }
    }
}

// ======================================
// LEARNING MENU SCREEN
// ======================================

@Composable
fun LearningMenuScreen(
    onBranchingClick: () -> Unit,
    onGeometryClick: () -> Unit,
    onNumberClick: (String) -> Unit,
    onSortNumberClick: () -> Unit,
    onSortLetterClick: () -> Unit,
    onBack: () -> Unit
) {

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(BgColor)
            .statusBarsPadding()
            .verticalScroll(rememberScrollState())
            .imePadding()
            .padding(16.dp)
    ) {

        // HEADER
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(bottom = 8.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {

            Text(
                text = "Learning",
                fontSize = 28.sp,
                fontWeight = FontWeight.ExtraBold,
                color = TextDark,
                modifier = Modifier.padding(start = 4.dp)
            )
        }

        Text(
            text = "Pilih modul atau praktikum yang ingin kamu pelajari",
            fontSize = 14.sp,
            color = TextGray
        )

        Spacer(Modifier.height(24.dp))

        // CARD 1: BRANCHLAB
        Card(
            onClick = onBranchingClick,
            shape = RoundedCornerShape(24.dp),
            colors = CardDefaults.cardColors(
                containerColor = CardBgColor
            ),
            border = BorderStroke(1.dp, BorderColor),
            modifier = Modifier.fillMaxWidth()
        ) {

            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(18.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {

                BranchingIllustration()

                Column(
                    modifier = Modifier
                        .weight(1f)
                        .padding(horizontal = 14.dp)
                ) {

                    Text(
                        "BranchLab",
                        fontSize = 18.sp,
                        fontWeight = FontWeight.Bold,
                        color = TextDark
                    )

                    Spacer(Modifier.height(4.dp))

                    Text(
                        "Praktikum IF-ELSE, Nested IF, dan Switch-Case",
                        fontSize = 13.sp,
                        color = TextGray
                    )
                }

                ArrowCardButton()
            }
        }

        Spacer(Modifier.height(14.dp))

        // CARD 2: GEOMATH
        Card(
            onClick = onGeometryClick,
            shape = RoundedCornerShape(24.dp),
            colors = CardDefaults.cardColors(
                containerColor = CardBgColor
            ),
            border = BorderStroke(1.dp, BorderColor),
            modifier = Modifier.fillMaxWidth()
        ) {

            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(18.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {

                GeoMathIllustration()

                Column(
                    modifier = Modifier
                        .weight(1f)
                        .padding(horizontal = 14.dp)
                ) {

                    Text(
                        "GeoMath",
                        fontSize = 18.sp,
                        fontWeight = FontWeight.Bold,
                        color = TextDark
                    )

                    Spacer(Modifier.height(4.dp))

                    Text(
                        "Kalkulator geometri & bangun ruang",
                        fontSize = 13.sp,
                        color = TextGray
                    )
                }

                ArrowCardButton()
            }
        }

        Spacer(Modifier.height(14.dp))

        // CARD 3-6: BILANGAN
        NumberMenuCards(
            onNumberClick = onNumberClick
        )

        Spacer(Modifier.height(14.dp))

        // CARD 7: SORTING ANGKA
        SortingMenuCard(
            symbol = "123",
            title = "Sorting Angka",
            description = "Urutkan angka dengan Bubble, Selection, Insertion, Merge & Quick Sort",
            onClick = onSortNumberClick
        )

        Spacer(Modifier.height(14.dp))

        // CARD 8: SORTING HURUF
        SortingMenuCard(
            symbol = "ABC",
            title = "Sorting Huruf",
            description = "Urutkan huruf A–Z dengan 5 algoritma sorting",
            onClick = onSortLetterClick
        )

        Spacer(Modifier.height(16.dp))
    }
}

// ======================================
// LEARNING ILLUSTRATION
// ======================================

@Composable
private fun LearningIllustration(
    modifier: Modifier = Modifier
) {

    Box(
        modifier = modifier
            .size(56.dp)
            .clip(RoundedCornerShape(16.dp))
            .background(Purple.copy(alpha = 0.15f)),
        contentAlignment = Alignment.Center
    ) {

        val color = Purple

        Canvas(modifier = Modifier.size(32.dp)) {

            val w = size.width
            val h = size.height
            val strokeW = 2.5.dp.toPx()

            val leftPage = Path().apply {
                moveTo(w * 0.5f, h * 0.25f)
                cubicTo(
                    w * 0.35f, h * 0.2f,
                    w * 0.2f, h * 0.25f,
                    w * 0.12f, h * 0.22f
                )
                lineTo(w * 0.12f, h * 0.78f)
                cubicTo(
                    w * 0.2f, h * 0.8f,
                    w * 0.35f, h * 0.75f,
                    w * 0.5f, h * 0.8f
                )
            }

            drawPath(
                leftPage,
                color,
                style = Stroke(
                    width = strokeW,
                    cap = StrokeCap.Round,
                    join = StrokeJoin.Round
                )
            )

            val rightPage = Path().apply {
                moveTo(w * 0.5f, h * 0.25f)
                cubicTo(
                    w * 0.65f, h * 0.2f,
                    w * 0.8f, h * 0.25f,
                    w * 0.88f, h * 0.22f
                )
                lineTo(w * 0.88f, h * 0.78f)
                cubicTo(
                    w * 0.8f, h * 0.8f,
                    w * 0.65f, h * 0.75f,
                    w * 0.5f, h * 0.8f
                )
            }

            drawPath(
                rightPage,
                color,
                style = Stroke(
                    width = strokeW,
                    cap = StrokeCap.Round,
                    join = StrokeJoin.Round
                )
            )

            drawLine(
                color,
                Offset(w * 0.5f, h * 0.25f),
                Offset(w * 0.5f, h * 0.8f),
                strokeWidth = strokeW
            )
        }
    }
}

// ======================================
// BRANCHING ILLUSTRATION
// ======================================

@Composable
private fun BranchingIllustration(
    modifier: Modifier = Modifier
) {

    Box(
        modifier = modifier
            .size(56.dp)
            .clip(RoundedCornerShape(16.dp))
            .background(Purple.copy(alpha = 0.15f)),
        contentAlignment = Alignment.Center
    ) {

        val color = Purple

        Canvas(modifier = Modifier.size(32.dp)) {

            val w = size.width
            val h = size.height
            val strokeW = 2.5.dp.toPx()

            drawCircle(
                color = color,
                radius = w * 0.1f,
                center = Offset(w * 0.2f, h * 0.5f)
            )

            val branchTop = Path().apply {
                moveTo(w * 0.3f, h * 0.5f)
                cubicTo(
                    w * 0.5f, h * 0.5f,
                    w * 0.5f, h * 0.2f,
                    w * 0.7f, h * 0.2f
                )
            }

            drawPath(
                branchTop,
                color = color,
                style = Stroke(
                    width = strokeW,
                    cap = StrokeCap.Round
                )
            )

            val branchBottom = Path().apply {
                moveTo(w * 0.3f, h * 0.5f)
                cubicTo(
                    w * 0.5f, h * 0.5f,
                    w * 0.5f, h * 0.8f,
                    w * 0.7f, h * 0.8f
                )
            }

            drawPath(
                branchBottom,
                color = color,
                style = Stroke(
                    width = strokeW,
                    cap = StrokeCap.Round
                )
            )

            drawCircle(
                color = color,
                radius = w * 0.08f,
                center = Offset(w * 0.8f, h * 0.2f)
            )

            drawCircle(
                color = color,
                radius = w * 0.08f,
                center = Offset(w * 0.8f, h * 0.8f)
            )
        }
    }
}

// ======================================
// GEOMATH ILLUSTRATION
// ======================================

@Composable
private fun GeoMathIllustration(
    modifier: Modifier = Modifier
) {

    Box(
        modifier = modifier
            .size(56.dp)
            .clip(RoundedCornerShape(16.dp))
            .background(Purple.copy(alpha = 0.15f)),
        contentAlignment = Alignment.Center
    ) {

        val color = Purple

        Canvas(modifier = Modifier.size(32.dp)) {

            val w = size.width
            val h = size.height
            val strokeW = 2.5.dp.toPx()

            val path = Path().apply {
                moveTo(w * 0.5f, h * 0.15f)
                lineTo(w * 0.88f, h * 0.85f)
                lineTo(w * 0.12f, h * 0.85f)
                close()
            }

            drawPath(
                path = path,
                color = color,
                style = Stroke(width = strokeW)
            )

            drawCircle(
                color = color,
                radius = w * 0.22f,
                center = Offset(w * 0.5f, h * 0.58f),
                style = Stroke(width = strokeW)
            )
        }
    }
}

// ======================================
// QUIZ ILLUSTRATION
// ======================================

@Composable
private fun QuizIllustration(
    modifier: Modifier = Modifier
) {

    Box(
        modifier = modifier
            .size(56.dp)
            .clip(RoundedCornerShape(16.dp))
            .background(Purple.copy(alpha = 0.15f)),
        contentAlignment = Alignment.Center
    ) {

        val color = Purple

        Canvas(modifier = Modifier.size(32.dp)) {

            val w = size.width
            val h = size.height
            val strokeW = 2.5.dp.toPx()

            drawRoundRect(
                color = color,
                topLeft = Offset(w * 0.15f, h * 0.1f),
                size = Size(w * 0.7f, h * 0.8f),
                cornerRadius = CornerRadius(4.dp.toPx()),
                style = Stroke(width = strokeW)
            )

            val startX = w * 0.42f
            val endX = w * 0.72f

            drawLine(
                color,
                Offset(startX, h * 0.3f),
                Offset(endX, h * 0.3f),
                strokeWidth = strokeW,
                cap = StrokeCap.Round
            )

            drawLine(
                color,
                Offset(startX, h * 0.5f),
                Offset(endX, h * 0.5f),
                strokeWidth = strokeW,
                cap = StrokeCap.Round
            )

            drawLine(
                color,
                Offset(startX, h * 0.7f),
                Offset(endX, h * 0.7f),
                strokeWidth = strokeW,
                cap = StrokeCap.Round
            )

            val check1 = Path().apply {
                moveTo(w * 0.25f, h * 0.3f)
                lineTo(w * 0.3f, h * 0.34f)
                lineTo(w * 0.36f, h * 0.26f)
            }

            drawPath(
                check1,
                color,
                style = Stroke(
                    width = strokeW,
                    cap = StrokeCap.Round
                )
            )

            val check2 = Path().apply {
                moveTo(w * 0.25f, h * 0.5f)
                lineTo(w * 0.3f, h * 0.54f)
                lineTo(w * 0.36f, h * 0.46f)
            }

            drawPath(
                check2,
                color,
                style = Stroke(
                    width = strokeW,
                    cap = StrokeCap.Round
                )
            )
        }
    }
}

// ======================================
// QUESTIONNAIRE ILLUSTRATION
// ======================================

@Composable
private fun QuestionnaireIllustration(
    modifier: Modifier = Modifier
) {

    Box(
        modifier = modifier
            .size(56.dp)
            .clip(RoundedCornerShape(16.dp))
            .background(Purple.copy(alpha = 0.15f)),
        contentAlignment = Alignment.Center
    ) {

        val color = Purple

        Canvas(modifier = Modifier.size(32.dp)) {

            val w = size.width
            val h = size.height
            val strokeW = 2.5.dp.toPx()
            val barWidth = w * 0.18f
            val cornerRadius = CornerRadius(3.dp.toPx())

            drawLine(
                color,
                Offset(w * 0.1f, h * 0.88f),
                Offset(w * 0.9f, h * 0.88f),
                strokeWidth = strokeW,
                cap = StrokeCap.Round
            )

            val h1 = h * 0.35f

            drawRoundRect(
                color = color.copy(alpha = 0.5f),
                topLeft = Offset(w * 0.16f, h * 0.88f - h1),
                size = Size(barWidth, h1),
                cornerRadius = cornerRadius
            )

            val h2 = h * 0.65f

            drawRoundRect(
                color = color,
                topLeft = Offset(w * 0.41f, h * 0.88f - h2),
                size = Size(barWidth, h2),
                cornerRadius = cornerRadius
            )

            val h3 = h * 0.48f

            drawRoundRect(
                color = color.copy(alpha = 0.75f),
                topLeft = Offset(w * 0.66f, h * 0.88f - h3),
                size = Size(barWidth, h3),
                cornerRadius = cornerRadius
            )
        }
    }
}

// ======================================
// POLLING ILLUSTRATION
// ======================================

@Composable
private fun PollingIllustration(
    modifier: Modifier = Modifier
) {

    Box(
        modifier = modifier
            .size(56.dp)
            .clip(RoundedCornerShape(16.dp))
            .background(Purple.copy(alpha = 0.15f)),
        contentAlignment = Alignment.Center
    ) {

        val color = Purple

        Canvas(modifier = Modifier.size(32.dp)) {

            val w = size.width
            val h = size.height
            val strokeW = 2.5.dp.toPx()

            // papan polling
            drawRoundRect(
                color = color,
                topLeft = Offset(w * 0.15f, h * 0.1f),
                size = Size(w * 0.7f, h * 0.8f),
                cornerRadius = CornerRadius(4.dp.toPx()),
                style = Stroke(width = strokeW)
            )

            // 3 baris pilihan: titik + garis
            val rows = listOf(0.3f, 0.5f, 0.7f)
            val ends = listOf(0.72f, 0.6f, 0.68f)

            rows.forEachIndexed { i, y ->
                drawCircle(
                    color = color,
                    radius = 2.dp.toPx(),
                    center = Offset(w * 0.29f, h * y)
                )

                drawLine(
                    color,
                    Offset(w * 0.4f, h * y),
                    Offset(w * ends[i], h * y),
                    strokeWidth = strokeW,
                    cap = StrokeCap.Round
                )
            }
        }
    }
}

// ======================================
// GEOMETRY FORMULAS SCREEN
// ======================================

@Composable
fun GeometryFormulasScreen(
    onBack: () -> Unit
) {

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(BgColor)
            .statusBarsPadding()
            .verticalScroll(rememberScrollState())
            .imePadding()
            .padding(16.dp)
    ) {

        Text(
            "GeoMath",
            fontSize = 28.sp,
            fontWeight = FontWeight.ExtraBold,
            color = TextDark
        )

        Spacer(Modifier.height(6.dp))

        Text(
            "Kalkulator geometri untuk menghitung luas bangun datar & bangun ruang",
            fontSize = 14.sp,
            color = TextGray
        )

        Spacer(Modifier.height(24.dp))

        // BANGUN DATAR
        FormulaSection(
            title = "A. Bangun Datar",
            items = listOf(
                FormulaItem("persegi", "Luas Persegi", "Luas = s × s"),
                FormulaItem("segitiga", "Luas Segitiga", "Luas = ½ × a × t"),
                FormulaItem("lingkaran", "Luas Lingkaran", "Luas = π × r²")
            )
        )

        Spacer(Modifier.height(20.dp))

        // BANGUN RUANG
        FormulaSection(
            title = "B. Bangun Ruang",
            items = listOf(
                FormulaItem("tabung", "Isi Tabung", "Volume = π × r² × t")
            )
        )
    }
}

// ======================================
// FORMULA DATA
// ======================================

data class FormulaItem(
    val id: String,
    val name: String,
    val formula: String
)

// ======================================
// FORMULA SECTION
// ======================================

@Composable
fun FormulaSection(
    title: String,
    items: List<FormulaItem>
) {

    Column(
        modifier = Modifier.fillMaxWidth()
    ) {

        Text(
            text = title,
            fontSize = 16.sp,
            fontWeight = FontWeight.Bold,
            color = Purple
        )

        Spacer(Modifier.height(12.dp))

        items.forEach { item ->
            FormulaCalculatorCard(item = item)
        }
    }
}

// ======================================
// GEOMETRY ILLUSTRATION
// ======================================

@Composable
fun GeometryIllustration(id: String) {

    val strokeColor = Purple
    val fillColor = Purple.copy(alpha = 0.15f)

    Box(
        modifier = Modifier
            .fillMaxWidth()
            .height(100.dp)
            .padding(vertical = 4.dp),
        contentAlignment = Alignment.Center
    ) {

        Canvas(
            modifier = Modifier.size(140.dp, 90.dp)
        ) {

            val w = size.width
            val h = size.height

            when (id) {

                "persegi" -> {

                    val side = minOf(w, h) * 0.65f
                    val left = (w - side) / 2f - 10f
                    val top = (h - side) / 2f

                    drawRect(
                        color = fillColor,
                        topLeft = Offset(left, top),
                        size = Size(side, side)
                    )

                    drawRect(
                        color = strokeColor,
                        topLeft = Offset(left, top),
                        size = Size(side, side),
                        style = Stroke(width = 3.dp.toPx())
                    )
                }

                "segitiga" -> {

                    val path = Path().apply {
                        moveTo(w / 2f, h * 0.08f)
                        lineTo(w * 0.78f, h * 0.75f)
                        lineTo(w * 0.22f, h * 0.75f)
                        close()
                    }

                    drawPath(path, color = fillColor)

                    drawPath(
                        path,
                        color = strokeColor,
                        style = Stroke(width = 3.dp.toPx())
                    )

                    drawLine(
                        color = strokeColor.copy(alpha = 0.6f),
                        start = Offset(w / 2f, h * 0.08f),
                        end = Offset(w / 2f, h * 0.75f),
                        strokeWidth = 2.dp.toPx()
                    )
                }

                "lingkaran" -> {

                    val radius = minOf(w, h) * 0.35f
                    val center = Offset(w / 2f, h / 2f)

                    drawCircle(
                        color = fillColor,
                        radius = radius,
                        center = center
                    )

                    drawCircle(
                        color = strokeColor,
                        radius = radius,
                        center = center,
                        style = Stroke(width = 3.dp.toPx())
                    )

                    drawLine(
                        color = strokeColor,
                        start = center,
                        end = Offset(center.x + radius, center.y),
                        strokeWidth = 2.dp.toPx()
                    )

                    drawCircle(
                        color = strokeColor,
                        radius = 3.dp.toPx(),
                        center = center
                    )
                }

                "tabung" -> {

                    val rx = w * 0.25f
                    val ry = h * 0.12f
                    val cx = w / 2f
                    val topCy = h * 0.3f
                    val botCy = h * 0.8f

                    drawRect(
                        color = fillColor,
                        topLeft = Offset(cx - rx, topCy),
                        size = Size(rx * 2f, botCy - topCy)
                    )

                    drawLine(
                        color = strokeColor,
                        start = Offset(cx - rx, topCy),
                        end = Offset(cx - rx, botCy),
                        strokeWidth = 3.dp.toPx()
                    )

                    drawLine(
                        color = strokeColor,
                        start = Offset(cx + rx, topCy),
                        end = Offset(cx + rx, botCy),
                        strokeWidth = 3.dp.toPx()
                    )

                    drawOval(
                        color = fillColor,
                        topLeft = Offset(cx - rx, botCy - ry),
                        size = Size(rx * 2f, ry * 2f)
                    )

                    drawOval(
                        color = strokeColor,
                        topLeft = Offset(cx - rx, botCy - ry),
                        size = Size(rx * 2f, ry * 2f),
                        style = Stroke(width = 3.dp.toPx())
                    )

                    drawOval(
                        color = fillColor,
                        topLeft = Offset(cx - rx, topCy - ry),
                        size = Size(rx * 2f, ry * 2f)
                    )

                    drawOval(
                        color = strokeColor,
                        topLeft = Offset(cx - rx, topCy - ry),
                        size = Size(rx * 2f, ry * 2f),
                        style = Stroke(width = 3.dp.toPx())
                    )
                }
            }
        }

        // LABEL ILUSTRASI
        when (id) {

            "persegi" -> {

                Box(
                    modifier = Modifier.fillMaxSize(),
                    contentAlignment = Alignment.Center
                ) {

                    Row(
                        modifier = Modifier.width(95.dp),
                        horizontalArrangement = Arrangement.End
                    ) {

                        Text(
                            "s",
                            fontSize = 14.sp,
                            fontWeight = FontWeight.Bold,
                            color = Purple
                        )
                    }
                }
            }

            "segitiga" -> {

                Box(
                    modifier = Modifier.fillMaxSize()
                ) {

                    Box(
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(bottom = 6.dp),
                        contentAlignment = Alignment.BottomCenter
                    ) {

                        Text(
                            "a",
                            fontSize = 14.sp,
                            fontWeight = FontWeight.Bold,
                            color = Purple
                        )
                    }

                    Box(
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(bottom = 25.dp, start = 18.dp),
                        contentAlignment = Alignment.Center
                    ) {

                        Text(
                            "t",
                            fontSize = 14.sp,
                            fontWeight = FontWeight.Bold,
                            color = Purple
                        )
                    }
                }
            }

            "lingkaran" -> {

                Box(
                    modifier = Modifier.fillMaxSize()
                ) {

                    Box(
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(bottom = 18.dp),
                        contentAlignment = Alignment.Center
                    ) {

                        Text(
                            "r",
                            fontSize = 14.sp,
                            fontWeight = FontWeight.Bold,
                            color = Purple
                        )
                    }
                }
            }

            "tabung" -> {

                Box(
                    modifier = Modifier.fillMaxSize()
                ) {

                    Box(
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(bottom = 45.dp),
                        contentAlignment = Alignment.Center
                    ) {

                        Text(
                            "r",
                            fontSize = 14.sp,
                            fontWeight = FontWeight.Bold,
                            color = Purple
                        )
                    }

                    Box(
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(start = 105.dp),
                        contentAlignment = Alignment.Center
                    ) {

                        Text(
                            "t",
                            fontSize = 14.sp,
                            fontWeight = FontWeight.Bold,
                            color = Purple
                        )
                    }
                }
            }
        }
    }
}

// ======================================
// FORMULA CALCULATOR CARD
// ======================================

@Composable
fun FormulaCalculatorCard(item: FormulaItem) {

    var input1 by remember {
        mutableStateOf("")
    }

    var input2 by remember {
        mutableStateOf("")
    }

    var result by remember {
        mutableStateOf<String?>(null)
    }

    Card(
        shape = RoundedCornerShape(18.dp),
        colors = CardDefaults.cardColors(
            containerColor = CardBgColor
        ),
        border = BorderStroke(1.dp, BorderColor),
        modifier = Modifier
            .fillMaxWidth()
            .padding(bottom = 12.dp)
    ) {

        Column(
            modifier = Modifier.padding(16.dp)
        ) {

            Text(
                text = item.name,
                fontSize = 16.sp,
                fontWeight = FontWeight.Bold,
                color = TextDark
            )

            Spacer(Modifier.height(6.dp))

            Text(
                text = item.formula,
                fontSize = 14.sp,
                color = TextGray,
                lineHeight = 22.sp
            )

            Spacer(Modifier.height(8.dp))

            GeometryIllustration(id = item.id)

            Spacer(Modifier.height(12.dp))

            // INPUT SESUAI BANGUN
            when (item.id) {

                "persegi" -> {

                    OutlinedTextField(
                        value = input1,
                        onValueChange = {
                            input1 = it
                        },
                        label = {
                            Text("Panjang Sisi (s)", color = TextGray)
                        },
                        singleLine = true,
                        keyboardOptions = KeyboardOptions(
                            keyboardType = KeyboardType.Number
                        ),
                        modifier = Modifier.fillMaxWidth(),
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedContainerColor = CardBgColor,
                            unfocusedContainerColor = CardBgColor,
                            focusedBorderColor = Purple,
                            unfocusedBorderColor = BorderColor,
                            focusedTextColor = TextDark,
                            unfocusedTextColor = TextDark
                        )
                    )
                }

                "segitiga" -> {

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {

                        OutlinedTextField(
                            value = input1,
                            onValueChange = {
                                input1 = it
                            },
                            label = {
                                Text("Alas (a)", color = TextGray)
                            },
                            singleLine = true,
                            keyboardOptions = KeyboardOptions(
                                keyboardType = KeyboardType.Number
                            ),
                            modifier = Modifier.weight(1f),
                            colors = OutlinedTextFieldDefaults.colors(
                                focusedContainerColor = CardBgColor,
                                unfocusedContainerColor = CardBgColor,
                                focusedBorderColor = Purple,
                                unfocusedBorderColor = BorderColor,
                                focusedTextColor = TextDark,
                                unfocusedTextColor = TextDark
                            )
                        )

                        OutlinedTextField(
                            value = input2,
                            onValueChange = {
                                input2 = it
                            },
                            label = {
                                Text("Tinggi (t)", color = TextGray)
                            },
                            singleLine = true,
                            keyboardOptions = KeyboardOptions(
                                keyboardType = KeyboardType.Number
                            ),
                            modifier = Modifier.weight(1f),
                            colors = OutlinedTextFieldDefaults.colors(
                                focusedContainerColor = CardBgColor,
                                unfocusedContainerColor = CardBgColor,
                                focusedBorderColor = Purple,
                                unfocusedBorderColor = BorderColor,
                                focusedTextColor = TextDark,
                                unfocusedTextColor = TextDark
                            )
                        )
                    }
                }

                "lingkaran" -> {

                    OutlinedTextField(
                        value = input1,
                        onValueChange = {
                            input1 = it
                        },
                        label = {
                            Text("Jari-jari (r)", color = TextGray)
                        },
                        singleLine = true,
                        keyboardOptions = KeyboardOptions(
                            keyboardType = KeyboardType.Number
                        ),
                        modifier = Modifier.fillMaxWidth(),
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedContainerColor = CardBgColor,
                            unfocusedContainerColor = CardBgColor,
                            focusedBorderColor = Purple,
                            unfocusedBorderColor = BorderColor,
                            focusedTextColor = TextDark,
                            unfocusedTextColor = TextDark
                        )
                    )
                }

                "tabung" -> {

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {

                        OutlinedTextField(
                            value = input1,
                            onValueChange = {
                                input1 = it
                            },
                            label = {
                                Text("Jari-jari (r)", color = TextGray)
                            },
                            singleLine = true,
                            keyboardOptions = KeyboardOptions(
                                keyboardType = KeyboardType.Number
                            ),
                            modifier = Modifier.weight(1f),
                            colors = OutlinedTextFieldDefaults.colors(
                                focusedContainerColor = CardBgColor,
                                unfocusedContainerColor = CardBgColor,
                                focusedBorderColor = Purple,
                                unfocusedBorderColor = BorderColor,
                                focusedTextColor = TextDark,
                                unfocusedTextColor = TextDark
                            )
                        )

                        OutlinedTextField(
                            value = input2,
                            onValueChange = {
                                input2 = it
                            },
                            label = {
                                Text("Tinggi (t)", color = TextGray)
                            },
                            singleLine = true,
                            keyboardOptions = KeyboardOptions(
                                keyboardType = KeyboardType.Number
                            ),
                            modifier = Modifier.weight(1f),
                            colors = OutlinedTextFieldDefaults.colors(
                                focusedContainerColor = CardBgColor,
                                unfocusedContainerColor = CardBgColor,
                                focusedBorderColor = Purple,
                                unfocusedBorderColor = BorderColor,
                                focusedTextColor = TextDark,
                                unfocusedTextColor = TextDark
                            )
                        )
                    }
                }
            }

            Spacer(Modifier.height(12.dp))

            // HASIL DAN TOMBOL HITUNG
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {

                if (result != null) {

                    Text(
                        text = "Hasil: $result",
                        fontSize = 15.sp,
                        fontWeight = FontWeight.Bold,
                        color = Purple
                    )

                } else {

                    Spacer(Modifier.width(1.dp))
                }

                Button(
                    onClick = {

                        val v1 = input1.toDoubleOrNull() ?: 0.0
                        val v2 = input2.toDoubleOrNull() ?: 0.0

                        result = when (item.id) {

                            "persegi" -> String.format(
                                Locale.getDefault(),
                                "%.2f",
                                v1 * v1
                            )

                            "segitiga" -> String.format(
                                Locale.getDefault(),
                                "%.2f",
                                0.5 * v1 * v2
                            )

                            "lingkaran" -> String.format(
                                Locale.getDefault(),
                                "%.2f",
                                Math.PI * v1 * v1
                            )

                            "tabung" -> String.format(
                                Locale.getDefault(),
                                "%.2f",
                                Math.PI * v1 * v1 * v2
                            )

                            else -> "0"
                        }
                    },
                    colors = ButtonDefaults.buttonColors(
                        containerColor = Purple
                    ),
                    shape = RoundedCornerShape(12.dp)
                ) {

                    Text(
                        "Hitung",
                        color = Color.White,
                        fontSize = 13.sp,
                        fontWeight = FontWeight.Bold
                    )
                }
            }
        }
    }
}