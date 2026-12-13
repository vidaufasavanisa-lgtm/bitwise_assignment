package com.example.bitwise_assignment

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun PollingScreen(
    onOpenDashboard: () -> Unit,
    onBack: () -> Unit
) {
    val context = LocalContext.current
    LaunchedEffect(Unit) {
        PollingStore.init(context)
    }

    var kelas by remember { mutableStateOf<String?>(null) }
    var berat by remember { mutableStateOf("") }
    var tinggi by remember { mutableStateOf("") }
    var baju by remember { mutableStateOf<String?>(null) }
    var sepatu by remember { mutableStateOf("") }
    var error by remember { mutableStateOf<String?>(null) }
    var success by remember { mutableStateOf(false) }

    val fieldColors = OutlinedTextFieldDefaults.colors(
        focusedContainerColor = CardBgColor,
        unfocusedContainerColor = CardBgColor,
        focusedBorderColor = Purple,
        unfocusedBorderColor = BorderColor,
        focusedTextColor = TextDark,
        unfocusedTextColor = TextDark
    )

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(BgColor)
            .statusBarsPadding()
            .verticalScroll(rememberScrollState())
            .imePadding()
            .padding(16.dp)
    ) {
        Text("Polling Kelas", fontSize = 28.sp, fontWeight = FontWeight.ExtraBold, color = TextDark)
        Spacer(Modifier.height(6.dp))
        Text(
            "Isi data dirimu. Hasilnya akan tampil di Dashboard Analitik Kelas.",
            fontSize = 14.sp, color = TextGray
        )
        Spacer(Modifier.height(20.dp))

        Card(
            shape = RoundedCornerShape(24.dp),
            colors = CardDefaults.cardColors(containerColor = CardBgColor),
            border = BorderStroke(1.dp, BorderColor),
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(modifier = Modifier.padding(18.dp)) {

                // ---- 1. KELAS ----
                PollLabel("1. Kelas")
                FlowRow(
                    horizontalArrangement = Arrangement.spacedBy(10.dp),
                    verticalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    PollingStore.kelasList.forEach { k ->
                        PollChip(k, kelas == k) { kelas = k; success = false }
                    }
                }
                Spacer(Modifier.height(16.dp))

                // ---- 2. BERAT ----
                PollLabel("2. Berat Badan (kg)")
                OutlinedTextField(
                    value = berat,
                    onValueChange = { berat = it; success = false },
                    singleLine = true,
                    placeholder = { Text("contoh: 60", color = MutedText) },
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal),
                    shape = RoundedCornerShape(14.dp),
                    colors = fieldColors,
                    modifier = Modifier.fillMaxWidth()
                )
                Spacer(Modifier.height(16.dp))

                // ---- 3. TINGGI ----
                PollLabel("3. Tinggi Badan (cm)")
                OutlinedTextField(
                    value = tinggi,
                    onValueChange = { tinggi = it; success = false },
                    singleLine = true,
                    placeholder = { Text("contoh: 165", color = MutedText) },
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal),
                    shape = RoundedCornerShape(14.dp),
                    colors = fieldColors,
                    modifier = Modifier.fillMaxWidth()
                )
                Spacer(Modifier.height(16.dp))

                // ---- 4. UKURAN BAJU ----
                PollLabel("4. Ukuran Baju")
                FlowRow(
                    horizontalArrangement = Arrangement.spacedBy(10.dp),
                    verticalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    PollingStore.bajuList.forEach { b ->
                        PollChip(b, baju == b) { baju = b; success = false }
                    }
                }
                Spacer(Modifier.height(16.dp))

                // ---- 5. UKURAN SEPATU ----
                PollLabel("5. Ukuran Sepatu")
                OutlinedTextField(
                    value = sepatu,
                    onValueChange = { sepatu = it.filter(Char::isDigit).take(2); success = false },
                    singleLine = true,
                    placeholder = { Text("contoh: 41", color = MutedText) },
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                    shape = RoundedCornerShape(14.dp),
                    colors = fieldColors,
                    modifier = Modifier.fillMaxWidth()
                )

                if (error != null) {
                    Spacer(Modifier.height(10.dp))
                    Text(error!!, color = Color(0xFFDC2626), fontSize = 12.sp)
                }
                if (success) {
                    Spacer(Modifier.height(10.dp))
                    Text("✓ Data berhasil disimpan!", color = Color(0xFF16A34A),
                        fontSize = 13.sp, fontWeight = FontWeight.Bold)
                }
            }
        }

        Spacer(Modifier.height(18.dp))

        Button(
            onClick = {
                val b = berat.replace(',', '.').toFloatOrNull()
                val t = tinggi.replace(',', '.').toFloatOrNull()
                val s = sepatu.toIntOrNull()
                when {
                    kelas == null -> error = "Pilih kelas terlebih dahulu."
                    b == null || b !in 20f..200f -> error = "Berat badan tidak valid (20–200 kg)."
                    t == null || t !in 100f..220f -> error = "Tinggi badan tidak valid (100–220 cm)."
                    baju == null -> error = "Pilih ukuran baju."
                    s == null || s !in 30..50 -> error = "Ukuran sepatu tidak valid (30–50)."
                    else -> {
                        PollingStore.add(PollEntry(kelas!!, b, t, baju!!, s), context)
                        error = null; success = true
                        kelas = null; berat = ""; tinggi = ""; baju = null; sepatu = ""
                    }
                }
            },
            modifier = Modifier.fillMaxWidth().height(48.dp),
            shape = RoundedCornerShape(12.dp),
            colors = ButtonDefaults.buttonColors(containerColor = Purple)
        ) { Text("Kirim Polling", color = Color.White, fontWeight = FontWeight.Bold) }

        Spacer(Modifier.height(10.dp))

        OutlinedButton(
            onClick = onOpenDashboard,
            modifier = Modifier.fillMaxWidth().height(48.dp),
            shape = RoundedCornerShape(12.dp),
            border = BorderStroke(1.dp, Purple)
        ) { Text("Lihat Dashboard (${PollingStore.entries.size} data)", color = Purple, fontWeight = FontWeight.Bold) }

        Spacer(Modifier.height(10.dp))

        TextButton(
            onClick = { PollingStore.seedDummy(context) },
            modifier = Modifier.fillMaxWidth()
        ) { Text("Isi 32 Data Contoh", color = TextGray) }

        Spacer(Modifier.height(24.dp))
    }
}

@Composable
private fun PollLabel(text: String) {
    Text(text, fontSize = 14.sp, fontWeight = FontWeight.Bold, color = TextDark)
    Spacer(Modifier.height(8.dp))
}

@Composable
private fun PollChip(label: String, selected: Boolean, onClick: () -> Unit) {
    Box(
        modifier = Modifier
            .clip(RoundedCornerShape(50.dp))
            .background(if (selected) Purple else Purple.copy(alpha = 0.12f))
            .clickable { onClick() }
            .padding(horizontal = 18.dp, vertical = 8.dp),
        contentAlignment = Alignment.Center
    ) {
        Text(
            label,
            color = if (selected) Color.White else Purple,
            fontWeight = FontWeight.Bold,
            fontSize = 14.sp
        )
    }
}