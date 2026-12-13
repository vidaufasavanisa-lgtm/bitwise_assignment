package com.example.bitwise_assignment

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.PathEffect
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.text.TextMeasurer
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.drawText
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.rememberTextMeasurer
import androidx.compose.ui.unit.TextUnit
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import java.util.Locale
import kotlin.math.ceil
import kotlin.math.cos
import kotlin.math.floor
import kotlin.math.max
import kotlin.math.sin

// Palet ungu untuk chart
private val DashColors = listOf(
    Color(0xFF8B5CF6),
    Color(0xFF7C3AED),
    Color(0xFFA78BFA),
    Color(0xFFD8B4FE),
    Color(0xFF5B21B6)
)

private fun Float.f1() = String.format(Locale.US, "%.1f", this)

// =====================================================================
// SCREEN
// =====================================================================
@Composable
fun DashboardScreen(onBack: (() -> Unit)? = null) {

    val context = LocalContext.current
    LaunchedEffect(Unit) {
        PollingStore.init(context)
    }

    val data = PollingStore.entries
    val total = data.size
    val kelasList = PollingStore.kelasList

    // ---------- Agregasi ----------
    val avgBerat = if (total == 0) 0f else data.map { it.berat }.average().toFloat()
    val avgTinggi = if (total == 0) 0f else data.map { it.tinggi }.average().toFloat()

    val bajuCount = PollingStore.bajuList.map { b -> data.count { it.ukuranBaju == b } }
    val bajuTerbanyak = if (total == 0) "-" else
        PollingStore.bajuList[bajuCount.indexOf(bajuCount.max())]

    val sepatuTerbanyak = if (total == 0) "-" else
        data.groupingBy { it.ukuranSepatu }.eachCount().maxByOrNull { it.value }!!.key.toString()

    val beratPerKelas = kelasList.map { k ->
        val l = data.filter { it.kelas == k }
        if (l.isEmpty()) 0f else l.map { it.berat }.average().toFloat()
    }
    val tinggiPerKelas: List<Float?> = kelasList.map { k ->
        val l = data.filter { it.kelas == k }
        if (l.isEmpty()) null else l.map { it.tinggi }.average().toFloat()
    }

    val sepatuLabels = listOf("≤ 40", "41 – 42", "43 – 44", "> 44")
    val sepatuCount = listOf(
        data.count { it.ukuranSepatu <= 40 },
        data.count { it.ukuranSepatu in 41..42 },
        data.count { it.ukuranSepatu in 43..44 },
        data.count { it.ukuranSepatu > 44 }
    )

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(BgColor)
            .verticalScroll(rememberScrollState())
            .padding(16.dp)
    ) {
        // ---------- LOGO BITWISE ----------
        AppHeader()
        Spacer(Modifier.height(30.dp))

        // ---------- HEADER ----------
        Row(
            verticalAlignment = Alignment.CenterVertically
        ) {
            if (onBack != null) {
                IconButton(onClick = onBack) {
                    Icon(
                        imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                        contentDescription = "Kembali",
                        tint = Purple
                    )
                }
                Spacer(Modifier.width(4.dp))
            }
            Column {
                Text(
                    "DASHBOARD",
                    color = Purple,
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold,
                    letterSpacing = 1.sp
                )
            }
        }
        Spacer(Modifier.height(16.dp))

        // ---------- KPI ----------
        Row(
            modifier = Modifier.horizontalScroll(rememberScrollState()),
            horizontalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            KpiCard("👥", "$total", "Total Siswa")
            KpiCard("⚖️", "${avgBerat.f1()} kg", "Rata-rata Berat")
            KpiCard("📏", "${avgTinggi.f1()} cm", "Rata-rata Tinggi")
            KpiCard("👕", bajuTerbanyak, "Baju Terbanyak")
            KpiCard("👟", sepatuTerbanyak, "Sepatu Terbanyak")
        }
        Spacer(Modifier.height(16.dp))

        if (total == 0) {
            DashCard("Belum ada data") {
                Text(
                    "Isi polling terlebih dahulu agar grafik muncul.",
                    color = TextGray, fontSize = 13.sp
                )
            }
            return@Column
        }

        // ---------- 1. DONUT: Distribusi Ukuran Baju ----------
        DashCard("👕  Distribusi Ukuran Baju") {
            Row(verticalAlignment = Alignment.CenterVertically) {
                DonutChart(
                    values = bajuCount,
                    modifier = Modifier.size(140.dp),
                    centerTop = "$total",
                    centerBottom = "Siswa"
                )
                Spacer(Modifier.width(20.dp))
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    PollingStore.bajuList.forEachIndexed { i, b ->
                        LegendRow(DashColors[i], b, bajuCount[i], total)
                    }
                }
            }
        }
        Spacer(Modifier.height(14.dp))

        // ---------- 2. BAR: Rata-rata Berat per Kelas ----------
        DashCard("⚖️  Rata-rata Berat Badan per Kelas") {
            Text(
                "Rata-rata keseluruhan: ${avgBerat.f1()} kg",
                fontSize = 12.sp, color = Purple, fontWeight = FontWeight.Bold
            )
            Spacer(Modifier.height(8.dp))
            BarChart(
                labels = kelasList,
                values = beratPerKelas,
                average = avgBerat,
                modifier = Modifier.fillMaxWidth().height(230.dp)
            )
        }
        Spacer(Modifier.height(14.dp))

        // ---------- 3. PIE: Distribusi Ukuran Sepatu ----------
        DashCard("👟  Distribusi Ukuran Sepatu") {
            Row(verticalAlignment = Alignment.CenterVertically) {
                SolidPieChart(
                    values = sepatuCount,
                    modifier = Modifier.size(150.dp)
                )
                Spacer(Modifier.width(18.dp))
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    sepatuLabels.forEachIndexed { i, l ->
                        LegendRow(DashColors[i], l, sepatuCount[i], total)
                    }
                }
            }
        }
        Spacer(Modifier.height(14.dp))

        // ---------- 4. LINE: Tinggi Badan per Kelas ----------
        DashCard("📏  Tinggi Badan Siswa (rata-rata per kelas)") {
            LineChart(
                labels = kelasList,
                values = tinggiPerKelas,
                modifier = Modifier.fillMaxWidth().height(230.dp)
            )
        }
        Spacer(Modifier.height(14.dp))

        // ---------- 5. HORIZONTAL BAR: Jumlah per Ukuran Baju ----------
        DashCard("#  Distribusi Ukuran Baju") {
            HorizontalBarChart(
                labels = PollingStore.bajuList,
                values = bajuCount
            )
        }

        Spacer(Modifier.height(16.dp))
        OutlinedButton(
            onClick = { PollingStore.clearAll(context) },
            modifier = Modifier.fillMaxWidth().height(48.dp),
            shape = RoundedCornerShape(12.dp),
            border = BorderStroke(1.dp, Color(0xFFDC2626))
        ) { Text("Hapus Semua Data Polling", color = Color(0xFFDC2626), fontWeight = FontWeight.Bold) }

        Spacer(Modifier.height(24.dp))
    }
}

// =====================================================================
// KOMPONEN UMUM
// =====================================================================
@Composable
private fun DashCard(title: String, content: @Composable ColumnScope.() -> Unit) {
    Card(
        shape = RoundedCornerShape(24.dp),
        colors = CardDefaults.cardColors(containerColor = CardBgColor),
        border = BorderStroke(1.dp, BorderColor),
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(title, fontWeight = FontWeight.Bold, fontSize = 16.sp, color = TextDark)
            Spacer(Modifier.height(12.dp))
            content()
        }
    }
}

@Composable
private fun KpiCard(icon: String, value: String, label: String) {
    Card(
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(containerColor = CardBgColor),
        border = BorderStroke(1.dp, BorderColor),
        modifier = Modifier.width(112.dp)
    ) {
        Column(
            modifier = Modifier.fillMaxWidth().padding(vertical = 14.dp, horizontal = 8.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Box(
                modifier = Modifier.size(36.dp).clip(CircleShape)
                    .background(Purple.copy(alpha = 0.15f)),
                contentAlignment = Alignment.Center
            ) { Text(icon, fontSize = 18.sp) }
            Spacer(Modifier.height(8.dp))
            Text(value, fontWeight = FontWeight.ExtraBold, fontSize = 18.sp, color = TextDark)
            Spacer(Modifier.height(2.dp))
            Text(label, fontSize = 11.sp, color = TextGray)
        }
    }
}

@Composable
private fun LegendRow(color: Color, label: String, count: Int, total: Int) {
    val pct = if (total == 0) 0f else count * 100f / total
    Row(verticalAlignment = Alignment.CenterVertically) {
        Box(Modifier.size(12.dp).clip(CircleShape).background(color))
        Spacer(Modifier.width(8.dp))
        Text(label, fontSize = 13.sp, color = TextDark,
            fontWeight = FontWeight.SemiBold, modifier = Modifier.width(58.dp))
        Text("$count (${pct.f1()}%)", fontSize = 13.sp, color = TextGray)
    }
}

private fun DrawScope.drawLabel(
    tm: TextMeasurer, text: String, x: Float, y: Float, color: Color,
    size: TextUnit = 10.sp, bold: Boolean = false, align: Int = 0 // -1 kanan-rata, 0 tengah, 1 kiri-rata
) {
    val r = tm.measure(
        text,
        TextStyle(color = color, fontSize = size,
            fontWeight = if (bold) FontWeight.Bold else FontWeight.Normal)
    )
    val dx = when (align) {
        -1 -> x - r.size.width
        0 -> x - r.size.width / 2f
        else -> x
    }
    drawText(r, topLeft = Offset(dx, y - r.size.height / 2f))
}

// =====================================================================
// 1. DONUT CHART
// =====================================================================
@Composable
private fun DonutChart(
    values: List<Int>,
    modifier: Modifier = Modifier,
    centerTop: String,
    centerBottom: String
) {
    val total = values.sum()
    Box(modifier = modifier, contentAlignment = Alignment.Center) {
        val track = BorderColor
        Canvas(Modifier.fillMaxSize()) {
            val sw = size.minDimension * 0.22f
            val d = size.minDimension - sw
            val tl = Offset(sw / 2f, sw / 2f)
            val arcSize = Size(d, d)
            if (total == 0) {
                drawArc(track, 0f, 360f, false, tl, arcSize, style = Stroke(sw))
            } else {
                var start = -90f
                values.forEachIndexed { i, v ->
                    if (v > 0) {
                        val sweep = 360f * v / total
                        drawArc(DashColors[i % DashColors.size], start, sweep - 1.5f,
                            false, tl, arcSize, style = Stroke(sw))
                        start += sweep
                    }
                }
            }
        }
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            Text(centerTop, fontSize = 24.sp, fontWeight = FontWeight.ExtraBold, color = TextDark)
            Text(centerBottom, fontSize = 12.sp, color = TextGray)
        }
    }
}

// =====================================================================
// 2. BAR CHART (vertikal) + garis rata-rata putus-putus
// =====================================================================
@Composable
private fun BarChart(
    labels: List<String>,
    values: List<Float>,
    average: Float,
    modifier: Modifier = Modifier
) {
    val tm = rememberTextMeasurer()
    val axisColor = MutedText
    val gridColor = BorderColor
    val valueColor = TextDark

    Canvas(modifier = modifier) {
        val left = 30.dp.toPx()
        val bottom = 24.dp.toPx()
        val top = 16.dp.toPx()
        val chartW = size.width - left
        val chartH = size.height - bottom - top

        val maxV = max(20f, ceil(max(values.maxOrNull() ?: 0f, average) / 20f) * 20f)
        val steps = (maxV / 20f).toInt()

        // grid + label Y
        for (s in 0..steps) {
            val y = top + chartH - chartH * (s * 20f / maxV)
            drawLine(gridColor, Offset(left, y), Offset(size.width, y), 1.dp.toPx())
            drawLabel(tm, "${s * 20}", left - 6.dp.toPx(), y, axisColor, align = -1)
        }

        val slot = chartW / labels.size
        val barW = slot * 0.55f
        labels.forEachIndexed { i, l ->
            val v = values[i]
            val h = chartH * (v / maxV)
            val x = left + slot * i + (slot - barW) / 2f
            drawRoundRect(
                color = DashColors[0],
                topLeft = Offset(x, top + chartH - h),
                size = Size(barW, h),
                cornerRadius = androidx.compose.ui.geometry.CornerRadius(6.dp.toPx())
            )
            drawLabel(tm, v.f1(), x + barW / 2f, top + chartH - h - 9.dp.toPx(),
                valueColor, bold = true)
            drawLabel(tm, l, x + barW / 2f, size.height - 8.dp.toPx(), axisColor, size = 11.sp)
        }

        // garis rata-rata
        val ay = top + chartH - chartH * (average / maxV)
        drawLine(
            color = Color(0xFFC4B5FD),
            start = Offset(left, ay), end = Offset(size.width, ay),
            strokeWidth = 1.5.dp.toPx(),
            pathEffect = PathEffect.dashPathEffect(floatArrayOf(14f, 10f))
        )
    }
}

// =====================================================================
// 3. PIE CHART (solid) + persentase di dalam
// =====================================================================
@Composable
private fun SolidPieChart(values: List<Int>, modifier: Modifier = Modifier) {
    val total = values.sum()
    val tm = rememberTextMeasurer()
    Canvas(modifier = modifier) {
        if (total == 0) return@Canvas
        var start = -90f
        val radius = size.minDimension / 2f
        val center = Offset(size.width / 2f, size.height / 2f)
        values.forEachIndexed { i, v ->
            if (v > 0) {
                val sweep = 360f * v / total
                drawArc(
                    DashColors[i % DashColors.size], start, sweep, true,
                    topLeft = Offset(center.x - radius, center.y - radius),
                    size = Size(radius * 2, radius * 2)
                )
                if (sweep > 25f) {
                    val mid = Math.toRadians((start + sweep / 2f).toDouble())
                    val lx = center.x + (radius * 0.62f * cos(mid)).toFloat()
                    val ly = center.y + (radius * 0.62f * sin(mid)).toFloat()
                    drawLabel(tm, "${(v * 100f / total).f1()}%", lx, ly,
                        Color.White, size = 11.sp, bold = true)
                }
                start += sweep
            }
        }
    }
}

// =====================================================================
// 4. LINE CHART (area) — tinggi rata-rata per kelas
// =====================================================================
@Composable
private fun LineChart(
    labels: List<String>,
    values: List<Float?>,
    modifier: Modifier = Modifier
) {
    val tm = rememberTextMeasurer()
    val axisColor = MutedText
    val gridColor = BorderColor
    val valueColor = TextDark

    Column {
        Canvas(modifier = modifier) {
            val left = 34.dp.toPx()
            val bottom = 24.dp.toPx()
            val top = 20.dp.toPx()
            val chartW = size.width - left
            val chartH = size.height - bottom - top

            val nonNull = values.filterNotNull()
            val lo = floor((nonNull.minOrNull() ?: 150f) / 5f) * 5f - 5f
            val hi = ceil((nonNull.maxOrNull() ?: 175f) / 5f) * 5f + 5f
            val range = max(hi - lo, 5f)
            val gridSteps = 5

            for (s in 0..gridSteps) {
                val v = lo + range * s / gridSteps
                val y = top + chartH - chartH * (s.toFloat() / gridSteps)
                drawLine(gridColor, Offset(left, y), Offset(size.width, y), 1.dp.toPx())
                drawLabel(tm, v.toInt().toString(), left - 6.dp.toPx(), y, axisColor, align = -1)
            }

            val slot = chartW / labels.size
            val pts = values.mapIndexed { i, v ->
                if (v == null) null else Offset(
                    left + slot * i + slot / 2f,
                    top + chartH - chartH * ((v - lo) / range)
                )
            }

            // area
            val valid = pts.filterNotNull()
            if (valid.size >= 2) {
                val area = Path().apply {
                    moveTo(valid.first().x, top + chartH)
                    valid.forEach { lineTo(it.x, it.y) }
                    lineTo(valid.last().x, top + chartH)
                    close()
                }
                drawPath(area, DashColors[0].copy(alpha = 0.18f))

                val line = Path().apply {
                    moveTo(valid.first().x, valid.first().y)
                    valid.drop(1).forEach { lineTo(it.x, it.y) }
                }
                drawPath(line, DashColors[0],
                    style = Stroke(3.dp.toPx(), cap = StrokeCap.Round))
            }

            pts.forEachIndexed { i, p ->
                if (p != null) {
                    drawCircle(Color.White, 6.dp.toPx(), p)
                    drawCircle(DashColors[0], 4.5.dp.toPx(), p)
                    drawLabel(tm, values[i]!!.f1(), p.x, p.y - 14.dp.toPx(),
                        valueColor, bold = true)
                }
                drawLabel(tm, labels[i], left + slot * i + slot / 2f,
                    size.height - 8.dp.toPx(), axisColor, size = 11.sp)
            }
        }
        Spacer(Modifier.height(6.dp))
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.Center,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(Modifier.size(10.dp).clip(CircleShape).background(DashColors[0]))
            Spacer(Modifier.width(6.dp))
            Text("Rata-rata Tinggi (cm)", fontSize = 12.sp, color = TextGray)
        }
    }
}

// =====================================================================
// 5. HORIZONTAL BAR CHART
// =====================================================================
@Composable
private fun HorizontalBarChart(labels: List<String>, values: List<Int>) {
    val maxV = max(1, values.maxOrNull() ?: 1)
    Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
        labels.forEachIndexed { i, l ->
            Row(verticalAlignment = Alignment.CenterVertically) {
                Text(l, fontWeight = FontWeight.Bold, color = TextDark,
                    fontSize = 14.sp, modifier = Modifier.width(32.dp))
                Box(
                    modifier = Modifier
                        .weight(1f)
                        .height(24.dp)
                        .clip(RoundedCornerShape(8.dp))
                        .background(Purple.copy(alpha = 0.10f))
                ) {
                    Box(
                        modifier = Modifier
                            .fillMaxHeight()
                            .fillMaxWidth(values[i].toFloat() / maxV)
                            .clip(RoundedCornerShape(8.dp))
                            .background(DashColors[i % DashColors.size])
                    )
                }
                Spacer(Modifier.width(10.dp))
                Text("${values[i]}", fontWeight = FontWeight.Bold,
                    color = TextDark, fontSize = 14.sp, modifier = Modifier.width(28.dp))
            }
        }
        Row(
            modifier = Modifier.fillMaxWidth().padding(top = 4.dp),
            horizontalArrangement = Arrangement.Center,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(Modifier.size(10.dp).clip(CircleShape).background(DashColors[0]))
            Spacer(Modifier.width(6.dp))
            Text("Jumlah Siswa", fontSize = 12.sp, color = TextGray)
        }
    }
}