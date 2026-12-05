package com.example.bitwise_assignment

import android.app.Application
import android.app.DatePickerDialog
import android.app.TimePickerDialog
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.filled.FormatListBulleted
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.CalendarToday
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Description
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.filled.MoreVert
import androidx.compose.material.icons.filled.Schedule
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.text.style.TextAlign
import androidx.lifecycle.viewmodel.compose.viewModel
import java.text.SimpleDateFormat
import java.util.Calendar
import java.util.Locale
import com.example.bitwise_assignment.R
import com.example.bitwise_assignment.UserProfileManager

// ======================================
// PALET WARNA HAMPIR IDENTIK DENGAN REFERENSI
// ======================================
private val PrimaryPurple = Color(0xFF7A44EC)
private val LightPurplePill = Color(0xFFEDE8FD)
private val DarkPurpleText = Color(0xFF1E1735)
private val MutedPurpleText = Color(0xFF7D7595)
private val BackgroundLavender = Color(0xFFF6F4FD)
private val CardBorderColor = Color(0xFFEBE6FC)
private val TodoCardWhiteBg = Color.White
private val DeleteRed = Color(0xFFE53935)


private val IndonesianLocale = Locale("id", "ID")

private fun parseTaskDate(value: String): Calendar {
    val calendar = Calendar.getInstance()
    when (value) {
        "Today", "" -> Unit
        "Tomorrow" -> calendar.add(Calendar.DAY_OF_MONTH, 1)
        else -> {
            runCatching {
                val parsed = SimpleDateFormat("yyyy-MM-dd", Locale.US).parse(value)
                if (parsed != null) calendar.time = parsed
            }
        }
    }
    return calendar
}

private fun formatTaskDate(calendar: Calendar): String =
    SimpleDateFormat("yyyy-MM-dd", Locale.US).format(calendar.time)

private fun displayTaskDate(value: String): String {
    val calendar = parseTaskDate(value)
    return SimpleDateFormat("EEEE, d MMMM yyyy", IndonesianLocale).format(calendar.time)
}

private fun normalizeTaskTime(value: String): String {
    val normalized = value.replace('.', ':')
    return if (Regex("^[0-9]{2}:[0-9]{2}$").matches(normalized)) normalized else "10:00"
}

@Composable
fun TodoListScreen(
    onBack: (() -> Unit)? = null,
    onSettingsClick: (() -> Unit)? = null,
    viewModel: TodoViewModel = viewModel(
        factory = TodoViewModel.Factory(
            LocalContext.current.applicationContext as Application
        )
    )
) {
    val allTodos by viewModel.allTodos.collectAsState()
    val filteredTodos by viewModel.filteredTodos.collectAsState()
    val activeFilter by viewModel.filterState.collectAsState()

    var activeScreenState by remember { mutableStateOf("MAIN") } // "MAIN", "ADD", "EDIT", "DETAIL"
    var todoToEdit by remember { mutableStateOf<TodoEntity?>(null) }
    var todoToViewDetail by remember { mutableStateOf<TodoEntity?>(null) }
    var todoToDelete by remember { mutableStateOf<TodoEntity?>(null) }

    Surface(
        modifier = Modifier.fillMaxSize(),
        color = BackgroundLavender
    ) {
        when (activeScreenState) {
            "ADD" -> {
                TaskFormScreen(
                    screenTitle = "Tambah Task",
                    initialTitle = "",
                    initialDetail = "",
                    initialDate = formatTaskDate(Calendar.getInstance()),
                    initialTime = "10:00",
                    onBackClick = { activeScreenState = "MAIN" },
                    onSaveClick = { title, detail, date, time, onError ->
                        viewModel.addTodo(
                            title = title,
                            detail = detail,
                            date = date,
                            time = time,
                            onSuccess = { activeScreenState = "MAIN" },
                            onError = onError
                        )
                    }
                )
            }

            "EDIT" -> {
                todoToEdit?.let { todo ->
                    TaskFormScreen(
                        screenTitle = "Edit Task",
                        initialTitle = todo.title,
                        initialDetail = todo.detail,
                        initialDate = todo.date,
                        initialTime = todo.time,
                        onBackClick = {
                            todoToEdit = null
                            activeScreenState = "MAIN"
                        },
                        onSaveClick = { newTitle, newDetail, newDate, newTime, onError ->
                            viewModel.updateTodo(
                                todo = todo,
                                newTitle = newTitle,
                                newDetail = newDetail,
                                newDate = newDate,
                                newTime = newTime,
                                onSuccess = {
                                    todoToEdit = null
                                    activeScreenState = "MAIN"
                                },
                                onError = onError
                            )
                        }
                    )
                }
            }

            else -> { // "MAIN"
                MainTodoListContent(
                    allTodos = allTodos,
                    filteredTodos = filteredTodos,
                    activeFilter = activeFilter,
                    onFilterSelect = { viewModel.setFilter(it) },
                    onAddClick = { activeScreenState = "ADD" },
                    onToggleComplete = { viewModel.toggleTodoCompleted(it) },
                    onEditClick = { todo ->
                        todoToEdit = todo
                        activeScreenState = "EDIT"
                    },
                    onDeleteClick = { todo ->
                        todoToDelete = todo
                    },
                    onDetailClick = { todo ->
                        todoToViewDetail = todo
                    },
                    onClearCompleted = {
                        viewModel.deleteCompletedTodos()
                    },
                    onSettingsClick = onSettingsClick
                )
            }
        }

        // Dialog Detail Tugas
        todoToViewDetail?.let { todo ->
            TaskDetailDialog(
                todo = todo,
                onDismiss = { todoToViewDetail = null },
                onEdit = {
                    todoToViewDetail = null
                    todoToEdit = todo
                    activeScreenState = "EDIT"
                },
                onDelete = {
                    todoToViewDetail = null
                    todoToDelete = todo
                }
            )
        }

        // Dialog Konfirmasi Hapus
        todoToDelete?.let { todo ->
            DeleteConfirmationDialog(
                todoTitle = todo.title,
                onDismiss = { todoToDelete = null },
                onConfirmDelete = {
                    viewModel.deleteTodo(todo)
                    todoToDelete = null
                }
            )
        }
    }
}

// ======================================
// SCREEN 2: TAMPILAN UTAMA MAIN TODO LIST
// ======================================
@Composable
private fun MainTodoListContent(
    allTodos: List<TodoEntity>,
    filteredTodos: List<TodoEntity>,
    activeFilter: TodoFilter,
    onFilterSelect: (TodoFilter) -> Unit,
    onAddClick: () -> Unit,
    onToggleComplete: (TodoEntity) -> Unit,
    onEditClick: (TodoEntity) -> Unit,
    onDeleteClick: (TodoEntity) -> Unit,
    onDetailClick: (TodoEntity) -> Unit,
    onClearCompleted: () -> Unit,
    onSettingsClick: (() -> Unit)? = null
) {
    val context = LocalContext.current
    val bioVersion = UserProfileManager.bioStateVersion // Trigger recomposition when bio changes
    val activeMember = UserProfileManager.getActiveMember(context)
    val activeBio = UserProfileManager.getBio(context, activeMember.id)
    val avatarRes = if (activeMember.photoResId != 0) activeMember.photoResId else R.drawable.logo

    Scaffold(
        containerColor = BackgroundLavender,
        floatingActionButton = {
            FloatingActionButton(
                onClick = onAddClick,
                containerColor = PrimaryPurple,
                contentColor = Color.White,
                shape = CircleShape,
                modifier = Modifier.size(56.dp)
            ) {
                Icon(
                    imageVector = Icons.Default.Add,
                    contentDescription = "Tambah Task",
                    modifier = Modifier.size(28.dp)
                )
            }
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .padding(horizontal = 20.dp)
        ) {
            Spacer(modifier = Modifier.height(16.dp))

            // 1. TOP HEADER (Avatar, Hi [Nickname]!, Settings Icon)
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier.weight(1f)
                ) {
                    Image(
                        painter = painterResource(id = avatarRes),
                        contentDescription = "Avatar ${activeMember.nickname}",
                        contentScale = ContentScale.Crop,
                        modifier = Modifier
                            .size(48.dp)
                            .clip(CircleShape)
                            .border(1.5.dp, LightPurplePill, CircleShape)
                    )

                    Spacer(modifier = Modifier.width(12.dp))

                    Column {
                        Text(
                            text = "Hi, ${activeMember.nickname}!",
                            fontSize = 18.sp,
                            fontWeight = FontWeight.Bold,
                            color = DarkPurpleText
                        )
                        Text(
                            text = activeBio,
                            fontSize = 13.sp,
                            color = MutedPurpleText,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                    }
                }

                IconButton(
                    onClick = { onSettingsClick?.invoke() },
                    modifier = Modifier
                        .size(40.dp)
                        .clip(CircleShape)
                        .background(Color.White)
                ) {
                    Icon(
                        imageVector = Icons.Default.Settings,
                        contentDescription = "Pengaturan",
                        tint = DarkPurpleText,
                        modifier = Modifier.size(22.dp)
                    )
                }
            }

            Spacer(modifier = Modifier.height(20.dp))

            // 2. TOTAL TASKS GRADIENT SUMMARY BANNER CARD
            Card(
                shape = RoundedCornerShape(22.dp),
                colors = CardDefaults.cardColors(containerColor = Color.Transparent),
                modifier = Modifier.fillMaxWidth()
            ) {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(
                            brush = Brush.horizontalGradient(
                                colors = listOf(Color(0xFF8B52FF), Color(0xFF6B27EC))
                            ),
                            shape = RoundedCornerShape(22.dp)
                        )
                        .padding(20.dp)
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Column {
                            Text(
                                text = "Total Tasks",
                                fontSize = 14.sp,
                                fontWeight = FontWeight.Medium,
                                color = Color.White.copy(alpha = 0.9f)
                            )
                            Spacer(modifier = Modifier.height(4.dp))
                            Text(
                                text = allTodos.size.toString(),
                                fontSize = 36.sp,
                                fontWeight = FontWeight.ExtraBold,
                                color = Color.White
                            )
                        }

                        Image(
                            painter = painterResource(id = R.drawable.fox_happy),
                            contentDescription = "Fox Mascot",
                            modifier = Modifier
                                .size(72.dp)
                                .clip(RoundedCornerShape(16.dp)),
                            contentScale = ContentScale.Fit
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(20.dp))

            // 3. SECTION TITLE "My Tasks" & FILTER PILLS
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text(
                    text = "My Tasks",
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold,
                    color = DarkPurpleText
                )

                if (activeFilter == TodoFilter.COMPLETED && filteredTodos.isNotEmpty()) {
                    IconButton(
                        onClick = onClearCompleted,
                        modifier = Modifier.size(32.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Default.Delete,
                            contentDescription = "Hapus Tugas Selesai",
                            tint = DeleteRed
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(12.dp))

            // FILTER CHIPS (All, Active, Completed)
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                FilterChipPill(
                    label = "All",
                    isSelected = activeFilter == TodoFilter.ALL,
                    onClick = { onFilterSelect(TodoFilter.ALL) }
                )
                FilterChipPill(
                    label = "Active",
                    isSelected = activeFilter == TodoFilter.ACTIVE,
                    onClick = { onFilterSelect(TodoFilter.ACTIVE) }
                )
                FilterChipPill(
                    label = "Completed",
                    isSelected = activeFilter == TodoFilter.COMPLETED,
                    onClick = { onFilterSelect(TodoFilter.COMPLETED) }
                )
            }

            Spacer(modifier = Modifier.height(16.dp))

            // 4. DAFTAR TUGAS ATAU EMPTY STATE
            if (filteredTodos.isEmpty()) {
                if (activeFilter == TodoFilter.COMPLETED) {
                    AllTasksCompletedView(onAddClick = onAddClick)
                } else {
                    EmptyStateFoxView(onAddClick = onAddClick)
                }
            } else {
                LazyColumn(
                    verticalArrangement = Arrangement.spacedBy(12.dp),
                    contentPadding = PaddingValues(bottom = 80.dp),
                    modifier = Modifier.fillMaxSize()
                ) {
                    items(
                        items = filteredTodos,
                        key = { it.id }
                    ) { todo ->
                        TodoCardItemReference(
                            todo = todo,
                            onToggleComplete = { onToggleComplete(todo) },
                            onEditClick = { onEditClick(todo) },
                            onDeleteClick = { onDeleteClick(todo) },
                            onCardClick = { onDetailClick(todo) }
                        )
                    }
                }
            }
        }
    }
}

// ======================================
// COMPONENT: FILTER CHIP PILL
// ======================================
@Composable
private fun FilterChipPill(
    label: String,
    isSelected: Boolean,
    onClick: () -> Unit
) {
    Box(
        modifier = Modifier
            .clip(RoundedCornerShape(50.dp))
            .background(if (isSelected) PrimaryPurple else LightPurplePill)
            .clickable { onClick() }
            .padding(horizontal = 20.dp, vertical = 8.dp),
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = label,
            fontSize = 14.sp,
            fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Medium,
            color = if (isSelected) Color.White else PrimaryPurple
        )
    }
}

// ======================================
// COMPONENT: CARD TUGAS (SCREEN 2 REFERENSI)
// ======================================
@Composable
private fun TodoCardItemReference(
    todo: TodoEntity,
    onToggleComplete: () -> Unit,
    onEditClick: () -> Unit,
    onDeleteClick: () -> Unit,
    onCardClick: () -> Unit
) {
    var showMenu by remember { mutableStateOf(false) }

    Card(
        shape = RoundedCornerShape(18.dp),
        colors = CardDefaults.cardColors(containerColor = TodoCardWhiteBg),
        elevation = CardDefaults.cardElevation(defaultElevation = 0.dp),
        modifier = Modifier
            .fillMaxWidth()
            .border(1.dp, CardBorderColor, RoundedCornerShape(18.dp))
            .clickable { onCardClick() }
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp, vertical = 14.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            // Radio/Check circle button
            Box(
                modifier = Modifier
                    .size(28.dp)
                    .clip(CircleShape)
                    .background(if (todo.isCompleted) PrimaryPurple else Color.Transparent)
                    .border(
                        width = if (todo.isCompleted) 0.dp else 2.dp,
                        color = if (todo.isCompleted) Color.Transparent else Color(0xFFC7B8F5),
                        shape = CircleShape
                    )
                    .clickable { onToggleComplete() },
                contentAlignment = Alignment.Center
            ) {
                if (todo.isCompleted) {
                    Icon(
                        imageVector = Icons.Default.Check,
                        contentDescription = "Selesai",
                        tint = Color.White,
                        modifier = Modifier.size(16.dp)
                    )
                }
            }

            Spacer(modifier = Modifier.width(14.dp))

            // Title & subtext
            Column(
                modifier = Modifier.weight(1f)
            ) {
                Text(
                    text = todo.title,
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Bold,
                    color = if (todo.isCompleted) MutedPurpleText else DarkPurpleText,
                    textDecoration = if (todo.isCompleted) TextDecoration.LineThrough else TextDecoration.None,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )

                Spacer(modifier = Modifier.height(4.dp))

                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(
                        imageVector = Icons.Default.CalendarToday,
                        contentDescription = null,
                        tint = MutedPurpleText,
                        modifier = Modifier.size(13.dp)
                    )
                    Spacer(modifier = Modifier.width(4.dp))
                    Text(
                        text = "${displayTaskDate(todo.date)} • ${normalizeTaskTime(todo.time).replace(':', '.')}",
                        fontSize = 13.sp,
                        color = MutedPurpleText
                    )
                }
            }

            // Dropdown 3-dot menu
            Box {
                IconButton(
                    onClick = { showMenu = true },
                    modifier = Modifier.size(32.dp)
                ) {
                    Icon(
                        imageVector = Icons.Default.MoreVert,
                        contentDescription = "Opsi",
                        tint = MutedPurpleText
                    )
                }

                DropdownMenu(
                    expanded = showMenu,
                    onDismissRequest = { showMenu = false },
                    modifier = Modifier.background(Color.White)
                ) {
                    DropdownMenuItem(
                        text = { Text("Detail / Edit", color = DarkPurpleText) },
                        leadingIcon = {
                            Icon(
                                Icons.Default.Edit,
                                contentDescription = null,
                                tint = PrimaryPurple
                            )
                        },
                        onClick = {
                            showMenu = false
                            onEditClick()
                        }
                    )
                    DropdownMenuItem(
                        text = { Text("Hapus", color = DeleteRed) },
                        leadingIcon = {
                            Icon(
                                Icons.Default.Delete,
                                contentDescription = null,
                                tint = DeleteRed
                            )
                        },
                        onClick = {
                            showMenu = false
                            onDeleteClick()
                        }
                    )
                }
            }
        }
    }
}

// ======================================
// SCREEN 5: EMPTY STATE FOX VIEW
// ======================================
@Composable
private fun EmptyStateFoxView(onAddClick: () -> Unit) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Box(
            modifier = Modifier
                .size(160.dp)
                .clip(CircleShape)
                .background(Color(0xFFEDE5FF)),
            contentAlignment = Alignment.Center
        ) {
            Image(
                painter = painterResource(id = R.drawable.fox_normal),
                contentDescription = "Mascot Fox Sleeping",
                modifier = Modifier.size(120.dp),
                contentScale = ContentScale.Fit
            )
        }

        Spacer(modifier = Modifier.height(24.dp))

        Text(
            text = "Belum ada tugas",
            fontSize = 20.sp,
            fontWeight = FontWeight.Bold,
            color = DarkPurpleText
        )

        Spacer(modifier = Modifier.height(8.dp))

        Text(
            text = "Yuk, tambahkan tugas baru\nuntuk mulai hari ini!",
            fontSize = 14.sp,
            color = MutedPurpleText,
            lineHeight = 20.sp,
            textAlign = TextAlign.Center,
            modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp)
        )

        Spacer(modifier = Modifier.height(24.dp))
    }
}

// ======================================
// SCREEN 6: ALL TASKS COMPLETED VIEW
// ======================================
@Composable
private fun AllTasksCompletedView(onAddClick: () -> Unit) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Box(
            modifier = Modifier
                .size(120.dp)
                .clip(CircleShape)
                .background(PrimaryPurple),
            contentAlignment = Alignment.Center
        ) {
            Icon(
                imageVector = Icons.Default.Check,
                contentDescription = "Hebat",
                tint = Color.White,
                modifier = Modifier.size(64.dp)
            )
        }

        Spacer(modifier = Modifier.height(24.dp))

        Text(
            text = "Hebat!",
            fontSize = 24.sp,
            fontWeight = FontWeight.Bold,
            color = DarkPurpleText
        )

        Spacer(modifier = Modifier.height(8.dp))

        Text(
            text = "Semua tugas sudah selesai 🎉",
            fontSize = 15.sp,
            color = MutedPurpleText
        )

        Spacer(modifier = Modifier.height(28.dp))

        Button(
            onClick = onAddClick,
            colors = ButtonDefaults.buttonColors(containerColor = PrimaryPurple),
            shape = RoundedCornerShape(16.dp),
            modifier = Modifier
                .fillMaxWidth(0.75f)
                .height(48.dp)
        ) {
            Text(
                text = "Kembali ke Daftar",
                fontSize = 15.sp,
                fontWeight = FontWeight.Bold,
                color = Color.White
            )
        }
    }
}

// ======================================
// SCREEN 3 & 4: FORM TAMBAH / EDIT TASK
// ======================================

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun TaskFormScreen(
    screenTitle: String,
    initialTitle: String,
    initialDetail: String,
    initialDate: String,
    initialTime: String,
    onBackClick: () -> Unit,
    onSaveClick: (
        title: String,
        detail: String,
        date: String,
        time: String,
        onError: (String) -> Unit
    ) -> Unit
) {
    val context = LocalContext.current

    var titleText by remember { mutableStateOf(initialTitle) }
    var detailText by remember { mutableStateOf(initialDetail) }
    var selectedDate by remember { mutableStateOf(initialDate) }
    var selectedTime by remember {
        mutableStateOf(normalizeTaskTime(initialTime))
    }
    var errorMessage by remember { mutableStateOf<String?>(null) }

    Scaffold(
        containerColor = BackgroundLavender,
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        text = screenTitle,
                        fontSize = 20.sp,
                        fontWeight = FontWeight.Bold,
                        color = DarkPurpleText
                    )
                },
                navigationIcon = {
                    IconButton(onClick = onBackClick) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = "Kembali",
                            tint = DarkPurpleText
                        )
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = Color.Transparent
                )
            )
        }
    ) { innerPadding ->

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .padding(horizontal = 20.dp)
        ) {
            Spacer(modifier = Modifier.height(8.dp))

            // Ilustrasi kalender dan jam
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(130.dp)
                    .clip(RoundedCornerShape(20.dp))
                    .background(LightPurplePill),
                contentAlignment = Alignment.Center
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.Center
                ) {
                    Icon(
                        imageVector = Icons.Default.CalendarToday,
                        contentDescription = null,
                        tint = PrimaryPurple,
                        modifier = Modifier.size(54.dp)
                    )

                    Spacer(modifier = Modifier.width(16.dp))

                    Icon(
                        imageVector = Icons.Default.Schedule,
                        contentDescription = null,
                        tint = PrimaryPurple,
                        modifier = Modifier.size(42.dp)
                    )
                }
            }

            Spacer(modifier = Modifier.height(24.dp))

            // Judul Task
            OutlinedTextField(
                value = titleText,
                onValueChange = {
                    titleText = it.take(32)
                    errorMessage = null
                },
                placeholder = {
                    Text(
                        "Judul Task",
                        color = MutedPurpleText
                    )
                },
                leadingIcon = {
                    Icon(
                        imageVector = Icons.AutoMirrored.Filled.FormatListBulleted,
                        contentDescription = null,
                        tint = MutedPurpleText
                    )
                },
                singleLine = true,
                isError = errorMessage != null,
                shape = RoundedCornerShape(16.dp),
                colors = OutlinedTextFieldDefaults.colors(
                    focusedContainerColor = Color.White,
                    unfocusedContainerColor = Color.White,
                    focusedBorderColor = PrimaryPurple,
                    unfocusedBorderColor = CardBorderColor
                ),
                modifier = Modifier.fillMaxWidth()
            )

            // Jumlah karakter dan pesan error
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 4.dp, vertical = 4.dp),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                if (errorMessage != null) {
                    Text(
                        text = errorMessage!!,
                        color = DeleteRed,
                        fontSize = 12.sp
                    )
                } else {
                    Spacer(modifier = Modifier.width(1.dp))
                }

                Text(
                    text = "${titleText.trim().length}/32",
                    fontSize = 12.sp,
                    color = MutedPurpleText
                )
            }

            Spacer(modifier = Modifier.height(12.dp))

            // Detail Task
            OutlinedTextField(
                value = detailText,
                onValueChange = {
                    detailText = it
                },
                placeholder = {
                    Text(
                        "Detail (opsional)",
                        color = MutedPurpleText
                    )
                },
                leadingIcon = {
                    Icon(
                        imageVector = Icons.Default.Description,
                        contentDescription = null,
                        tint = MutedPurpleText
                    )
                },
                minLines = 3,
                maxLines = 5,
                shape = RoundedCornerShape(16.dp),
                colors = OutlinedTextFieldDefaults.colors(
                    focusedContainerColor = Color.White,
                    unfocusedContainerColor = Color.White,
                    focusedBorderColor = PrimaryPurple,
                    unfocusedBorderColor = CardBorderColor
                ),
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(modifier = Modifier.height(16.dp))

            // Pilihan tanggal dan waktu
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {

                // DATE PICKER
                Box(
                    modifier = Modifier
                        .weight(1f)
                        .clip(RoundedCornerShape(14.dp))
                        .background(Color.White)
                        .border(
                            1.dp,
                            CardBorderColor,
                            RoundedCornerShape(14.dp)
                        )
                        .clickable {
                            val calendar = parseTaskDate(selectedDate)

                            DatePickerDialog(
                                context,
                                { _, year, month, dayOfMonth ->
                                    val chosenDate =
                                        Calendar.getInstance().apply {
                                            set(
                                                year,
                                                month,
                                                dayOfMonth
                                            )
                                        }

                                    selectedDate =
                                        formatTaskDate(chosenDate)
                                },
                                calendar.get(Calendar.YEAR),
                                calendar.get(Calendar.MONTH),
                                calendar.get(Calendar.DAY_OF_MONTH)
                            ).apply {
                                datePicker.firstDayOfWeek =
                                    Calendar.MONDAY
                            }.show()
                        }
                        .padding(
                            horizontal = 12.dp,
                            vertical = 12.dp
                        )
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(
                            imageVector = Icons.Default.CalendarToday,
                            contentDescription = null,
                            tint = PrimaryPurple,
                            modifier = Modifier.size(18.dp)
                        )

                        Spacer(modifier = Modifier.width(8.dp))

                        Text(
                            text = displayTaskDate(selectedDate),
                            fontSize = 12.sp,
                            color = DarkPurpleText,
                            maxLines = 2
                        )
                    }
                }

                // TIME PICKER
                Box(
                    modifier = Modifier
                        .weight(1f)
                        .clip(RoundedCornerShape(14.dp))
                        .background(Color.White)
                        .border(
                            1.dp,
                            CardBorderColor,
                            RoundedCornerShape(14.dp)
                        )
                        .clickable {
                            val time =
                                normalizeTaskTime(selectedTime)

                            val parts = time.split(":")

                            TimePickerDialog(
                                context,
                                { _, hourOfDay, minute ->
                                    selectedTime = String.format(
                                        Locale.US,
                                        "%02d:%02d",
                                        hourOfDay,
                                        minute
                                    )
                                },
                                parts[0].toInt(),
                                parts[1].toInt(),
                                true
                            ).show()
                        }
                        .padding(
                            horizontal = 14.dp,
                            vertical = 12.dp
                        )
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(
                            imageVector = Icons.Default.Schedule,
                            contentDescription = null,
                            tint = PrimaryPurple,
                            modifier = Modifier.size(18.dp)
                        )

                        Spacer(modifier = Modifier.width(8.dp))

                        Text(
                            text = normalizeTaskTime(selectedTime)
                                .replace(':', '.'),
                            fontSize = 13.sp,
                            color = DarkPurpleText
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.weight(1f))

            // BUTTON SIMPAN
            Button(
                onClick = {
                    val cleanTitle = titleText.trim()

                    val words = cleanTitle
                        .split(Regex("\\s+"))
                        .filter { it.isNotBlank() }

                    when {
                        cleanTitle.isBlank() -> {
                            errorMessage =
                                "Judul task tidak boleh kosong."
                        }

                        cleanTitle.length < 6 -> {
                            errorMessage =
                                "Judul task minimal 6 karakter."
                        }

                        words.size < 2 -> {
                            errorMessage =
                                "Judul task harus terdiri dari minimal 2 kata."
                        }

                        cleanTitle.length > 32 -> {
                            errorMessage =
                                "Judul task maksimal 32 karakter."
                        }

                        else -> {
                            errorMessage = null

                            onSaveClick(
                                cleanTitle,
                                detailText,
                                selectedDate,
                                selectedTime
                            ) { err ->
                                errorMessage = err
                            }
                        }
                    }
                },
                colors = ButtonDefaults.buttonColors(
                    containerColor = PrimaryPurple
                ),
                shape = RoundedCornerShape(16.dp),
                modifier = Modifier
                    .fillMaxWidth()
                    .height(52.dp)
            ) {
                Text(
                    text = "Simpan",
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color.White
                )
            }

            Spacer(modifier = Modifier.height(24.dp))
        }
    }
}

// ======================================
// COMPONENT: TASK DETAIL DIALOG
// ======================================
@Composable
private fun TaskDetailDialog(
    todo: TodoEntity,
    onDismiss: () -> Unit,
    onEdit: () -> Unit,
    onDelete: () -> Unit
) {
    AlertDialog(
        onDismissRequest = onDismiss,
        containerColor = Color.White,
        shape = RoundedCornerShape(20.dp),
        title = {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "Detail Task",
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold,
                    color = DarkPurpleText
                )
                Row {
                    IconButton(onClick = onEdit, modifier = Modifier.size(36.dp)) {
                        Icon(Icons.Default.Edit, contentDescription = "Edit", tint = PrimaryPurple)
                    }
                    IconButton(onClick = onDelete, modifier = Modifier.size(36.dp)) {
                        Icon(Icons.Default.Delete, contentDescription = "Hapus", tint = DeleteRed)
                    }
                }
            }
        },
        text = {
            Column(modifier = Modifier.fillMaxWidth()) {
                Text(
                    text = todo.title,
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold,
                    color = DarkPurpleText
                )

                Spacer(modifier = Modifier.height(8.dp))

                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(
                        Icons.Default.CalendarToday,
                        contentDescription = null,
                        tint = MutedPurpleText,
                        modifier = Modifier.size(14.dp)
                    )
                    Spacer(modifier = Modifier.width(6.dp))
                    Text(
                        text = "${displayTaskDate(todo.date)} • ${normalizeTaskTime(todo.time).replace(':', '.')}",
                        fontSize = 13.sp,
                        color = MutedPurpleText
                    )
                }

                if (todo.detail.isNotBlank()) {
                    Spacer(modifier = Modifier.height(14.dp))
                    Text(
                        text = "Detail:",
                        fontSize = 13.sp,
                        fontWeight = FontWeight.SemiBold,
                        color = DarkPurpleText
                    )
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(
                        text = todo.detail,
                        fontSize = 14.sp,
                        color = MutedPurpleText,
                        lineHeight = 20.sp
                    )
                }

                Spacer(modifier = Modifier.height(12.dp))

                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text(
                        text = "Status: ",
                        fontSize = 13.sp,
                        color = DarkPurpleText,
                        fontWeight = FontWeight.Medium
                    )
                    Text(
                        text = if (todo.isCompleted) "Selesai ✓" else "Belum Selesai",
                        fontSize = 13.sp,
                        fontWeight = FontWeight.Bold,
                        color = if (todo.isCompleted) PrimaryPurple else Color(0xFFFF9800)
                    )
                }
            }
        },
        confirmButton = {
            Button(
                onClick = onDismiss,
                colors = ButtonDefaults.buttonColors(containerColor = PrimaryPurple),
                shape = RoundedCornerShape(12.dp)
            ) {
                Text("Tutup", color = Color.White, fontWeight = FontWeight.Bold)
            }
        }
    )
}

// ======================================
// COMPONENT: DIALOG KONFIRMASI HAPUS
// ======================================
@Composable
private fun DeleteConfirmationDialog(
    todoTitle: String,
    onDismiss: () -> Unit,
    onConfirmDelete: () -> Unit
) {
    AlertDialog(
        onDismissRequest = onDismiss,
        containerColor = Color.White,
        shape = RoundedCornerShape(20.dp),
        title = {
            Text(
                text = "Hapus Task",
                fontWeight = FontWeight.Bold,
                color = DarkPurpleText
            )
        },
        text = {
            Text(
                text = "Apakah Anda yakin ingin menghapus task \"$todoTitle\"?",
                color = MutedPurpleText,
                fontSize = 14.sp
            )
        },
        confirmButton = {
            Button(
                onClick = onConfirmDelete,
                colors = ButtonDefaults.buttonColors(containerColor = DeleteRed),
                shape = RoundedCornerShape(12.dp)
            ) {
                Text("Hapus", color = Color.White, fontWeight = FontWeight.Bold)
            }
        },
        dismissButton = {
            OutlinedButton(
                onClick = onDismiss,
                shape = RoundedCornerShape(12.dp)
            ) {
                Text("Batal", color = DarkPurpleText)
            }
        }
    )
}
