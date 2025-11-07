package com.example.list.ui.theme.screens

import androidx.compose.foundation.ExperimentalFoundationApi
import androidx.compose.foundation.background
import androidx.compose.foundation.gestures.snapping.rememberSnapFlingBehavior
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import kotlinx.coroutines.delay

@OptIn(ExperimentalMaterial3Api::class, ExperimentalFoundationApi::class)
@Composable
fun CatListScreen() {
    var showDialog by remember { mutableStateOf(false) }

    // Danh sách chính (Mutable)
    val cats = remember {
        mutableStateListOf("Milo", "Luna", "Oliver", "Leo", "Bella", "Chloe")
    }

    // Danh sách nổi bật (LazyRow)
    val featuredCats = listOf("Snowy", "Mochi", "Simba", "Neko", "Coco", "Tiger", "Mimi")

    // Trạng thái scroll (để làm tính năng load more)
    val listState = rememberLazyListState()
    var isLoading by remember { mutableStateOf(false) }

    // Khi cuộn gần cuối danh sách -> tự động load thêm
    LaunchedEffect(listState.firstVisibleItemIndex, listState.layoutInfo.totalItemsCount) {
        if (!isLoading && listState.firstVisibleItemIndex >= cats.size - 2) {
            isLoading = true
            delay(1000)
            val moreCats = listOf("Toby", "Loki", "Max", "Charlie")
            cats.addAll(moreCats)
            isLoading = false
        }
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Cat Lists ", fontWeight = FontWeight.Bold) },
                actions = {
                    IconButton(onClick = { showDialog = true }) {
                        Icon(Icons.Default.Add, contentDescription = "Add Cat")
                    }
                }
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .padding(padding)
                .fillMaxSize()
                .background(Color(0xFFFDEBD0))
        ) {
            // ======== LAZY ROW (snap scroll) ===========
            Text(
                text = "🐾 Featured Cats",
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.padding(start = 12.dp, top = 8.dp),
                style = TextStyle(
                    brush = Brush.linearGradient(
                        colors = listOf(Color(0xFF42A5F5), Color(0xFF1976D2))
                    )
                )
            )

            val rowState = remember { LazyListState() }
            val flingBehavior = rememberSnapFlingBehavior(lazyListState = rowState)

            LazyRow(
                state = rowState,
                flingBehavior = flingBehavior,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(140.dp)
                    .padding(4.dp)
            ) {
                items(featuredCats) { cat ->
                    Card(
                        modifier = Modifier
                            .padding(8.dp)
                            .width(120.dp)
                            .shadow(4.dp, RoundedCornerShape(16.dp))
                            .clip(RoundedCornerShape(16.dp)),
                        colors = CardDefaults.cardColors(containerColor = Color(0xFFE3F2FD))
                    ) {
                        Box(
                            contentAlignment = Alignment.Center,
                            modifier = Modifier.fillMaxSize()
                        ) {
                            Text(
                                text = cat,
                                fontSize = 18.sp,
                                fontWeight = FontWeight.Bold,
                                color = Color(0xFF0D47A1)
                            )
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(12.dp))

            //  STICKY HEADER + LAZY COLUMN
            LazyColumn(
                state = listState,
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(1f)
                    .padding(horizontal = 8.dp)
            ) {
                stickyHeader {
                    Text(
                        "All Cats ",
                        fontWeight = FontWeight.Bold,
                        fontSize = 20.sp,
                        color = Color(0xFF4E342E),
                        modifier = Modifier
                            .fillMaxWidth()
                            .background(Color(0xFFFFF3E0))
                            .padding(8.dp)
                    )
                }

                items(cats, key = { it }) { cat ->
                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 4.dp)
                            .animateItemPlacement(),
                        colors = CardDefaults.cardColors(containerColor = Color(0xFFF8BBD0))
                    ) {
                        Row(
                            modifier = Modifier
                                .padding(12.dp)
                                .fillMaxWidth(),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Text(cat, fontSize = 18.sp, color = Color(0xFF4A148C))
                            TextButton(onClick = { cats.remove(cat) }) {
                                Text("Remove", color = Color.Red)
                            }
                        }
                    }
                }

                // Loading indicator (tự động hiện khi load thêm)
                if (isLoading) {
                    item {
                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(16.dp),
                            contentAlignment = Alignment.Center
                        ) {
                            CircularProgressIndicator()
                        }
                    }
                }
            }

            // ======== LAZY VERTICAL GRID ===========
            Text(
                "Cat Grid 😻",
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.padding(start = 12.dp, top = 8.dp),
                color = Color(0xFF1B5E20)
            )

            LazyVerticalGrid(
                columns = GridCells.Fixed(2),
                modifier = Modifier
                    .fillMaxWidth()
                    .height(200.dp)
                    .padding(8.dp),
                contentPadding = PaddingValues(4.dp)
            ) {
                items(cats) { cat ->
                    Card(
                        modifier = Modifier
                            .padding(6.dp)
                            .fillMaxWidth()
                            .height(80.dp),
                        colors = CardDefaults.cardColors(containerColor = Color(0xFFC8E6C9))
                    ) {
                        Box(contentAlignment = Alignment.CenterStart,
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(start = 16.dp)
                        )
                        {
                            Text(
                                cat,
                                fontWeight = FontWeight.Bold,
                            color = Color(0xFF1B5E20),
                                fontSize = 18.sp)
                        }
                    }
                }
            }
        }
    }

    // ======== ADD CAT DIALOG ===========
    if (showDialog) {
        AddCatDialogBox(
            onAdd = { newCat ->
                cats.add(newCat)
                showDialog = false
            },
            onDismiss = { showDialog = false }
        )
    }
}

@Composable
fun AddCatDialogBox(
    onAdd: (String) -> Unit,
    onDismiss: () -> Unit
) {
    var catName by remember { mutableStateOf("") }

    AlertDialog(
        onDismissRequest = onDismiss,
        confirmButton = {
            TextButton(
                onClick = {
                    if (catName.isNotBlank()) onAdd(catName)
                }
            ) {
                Text("Add")
            }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) {
                Text("Cancel")
            }
        },
        title = { Text("Add New Cat") },
        text = {
            OutlinedTextField(
                value = catName,
                onValueChange = { catName = it },
                label = { Text("Cat name") },
                modifier = Modifier.fillMaxWidth()
            )
        }
    )
}
