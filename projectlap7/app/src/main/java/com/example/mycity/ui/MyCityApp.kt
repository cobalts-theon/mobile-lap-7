package com.example.mycity.ui

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.material3.windowsizeclass.WindowWidthSizeClass
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.mycity.R
import com.example.mycity.data.Category
import com.example.mycity.data.LocalMyCityDataProvider
import com.example.mycity.model.Place
import com.example.mycity.utils.WindowStateUtils

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MyCityApp(
    windowSize: WindowWidthSizeClass,
    modifier: Modifier = Modifier
) {
    val viewModel: MyCityViewModel = viewModel()
    val uiState by viewModel.uiState.collectAsState()

    val contentType: WindowStateUtils = when (windowSize) {
        WindowWidthSizeClass.Compact -> WindowStateUtils.ListOnly
        WindowWidthSizeClass.Medium -> WindowStateUtils.ListOnly
        WindowWidthSizeClass.Expanded -> WindowStateUtils.ListAndDetail
        else -> WindowStateUtils.ListOnly
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(stringResource(R.string.app_name)) },
                navigationIcon = {
                    if (contentType == WindowStateUtils.ListOnly && !uiState.isShowingHomePage) {
                        IconButton(onClick = { viewModel.navigateBack() }) {
                            Icon(Icons.Filled.ArrowBack, contentDescription = stringResource(R.string.back_button))
                        }
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primaryContainer,
                    titleContentColor = MaterialTheme.colorScheme.onPrimaryContainer
                )
            )
        }
    ) { innerPadding ->
        if (contentType == WindowStateUtils.ListAndDetail) {
            // MÀN HÌNH LỚN : Split-screen
            Row(modifier = modifier.padding(innerPadding).fillMaxSize()) {
                Box(modifier = Modifier.weight(1f)) {
                    if (uiState.currentCategory == null) {
                        CategoryList(
                            categories = Category.values().toList(),
                            onItemClick = { viewModel.updateCurrentCategory(it) }
                        )
                    } else {
                        val places = LocalMyCityDataProvider.allPlaces.filter { it.category == uiState.currentCategory }
                        PlaceList(
                            places = places,
                            onItemClick = { viewModel.updateCurrentPlace(it) },
                            onBackClick = { viewModel.navigateBack() } // Dùng cho nút back nội bộ nếu cần
                        )
                    }
                }
                Box(modifier = Modifier.weight(1.5f).padding(16.dp)) {
                    if (uiState.currentPlace != null) {
                        PlaceDetail(place = uiState.currentPlace!!)
                    } else {
                        Text(
                            text = stringResource(R.string.select_place),
                            style = MaterialTheme.typography.titleLarge,
                            modifier = Modifier.fillMaxWidth(),
                            textAlign = TextAlign.Center
                        )
                    }
                }
            }
        } else {
            // MÀN HÌNH NHỎ : Single-screen Navigation
            Box(modifier = modifier.padding(innerPadding).fillMaxSize()) {
                when {
                    uiState.isShowingHomePage -> {
                        CategoryList(
                            categories = Category.values().toList(),
                            onItemClick = { viewModel.updateCurrentCategory(it) }
                        )
                    }
                    !uiState.isShowingDetailPage -> {
                        BackHandler { viewModel.navigateBack() }
                        val places = LocalMyCityDataProvider.allPlaces.filter { it.category == uiState.currentCategory }
                        PlaceList(
                            places = places,
                            onItemClick = { viewModel.updateCurrentPlace(it) },
                            onBackClick = null
                        )
                    }
                    else -> {
                        BackHandler { viewModel.navigateBack() }
                        uiState.currentPlace?.let { PlaceDetail(place = it) }
                    }
                }
            }
        }
    }
}

@Composable
fun CategoryList(categories: List<Category>, onItemClick: (Category) -> Unit, modifier: Modifier = Modifier) {
    LazyColumn(modifier = modifier.padding(16.dp)) {
        items(categories) { category ->
            Card(
                modifier = Modifier.fillMaxWidth().padding(bottom = 16.dp).clickable { onItemClick(category) },
                elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
            ) {
                Text(
                    text = stringResource(category.titleRes),
                    modifier = Modifier.padding(24.dp),
                    style = MaterialTheme.typography.headlineSmall
                )
            }
        }
    }
}

@Composable
fun PlaceList(places: List<Place>, onItemClick: (Place) -> Unit, onBackClick: (() -> Unit)? = null, modifier: Modifier = Modifier) {
    Column(modifier = modifier) {
        if (onBackClick != null) {
            TextButton(onClick = onBackClick, modifier = Modifier.padding(start = 8.dp)) {
                Icon(Icons.Filled.ArrowBack, contentDescription = null)
                Spacer(Modifier.width(4.dp))
                Text(stringResource(R.string.back_button))
            }
        }
        LazyColumn(modifier = Modifier.padding(16.dp)) {
            items(places) { place ->
                Card(
                    modifier = Modifier.fillMaxWidth().padding(bottom = 16.dp).clickable { onItemClick(place) },
                    elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
                ) {
                    Row(modifier = Modifier.padding(16.dp)) {
                        Image(
                            painter = painterResource(place.imageRes),
                            contentDescription = null,
                            modifier = Modifier.size(64.dp),
                            contentScale = ContentScale.Crop
                        )
                        Spacer(Modifier.width(16.dp))
                        Text(
                            text = stringResource(place.nameRes),
                            style = MaterialTheme.typography.titleMedium
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun PlaceDetail(place: Place, modifier: Modifier = Modifier) {
    Column(modifier = modifier.padding(16.dp)) {
        Image(
            painter = painterResource(place.imageRes),
            contentDescription = stringResource(place.nameRes),
            modifier = Modifier.fillMaxWidth().height(200.dp),
            contentScale = ContentScale.Crop
        )
        Spacer(modifier = Modifier.height(16.dp))
        Text(text = stringResource(place.nameRes), style = MaterialTheme.typography.headlineMedium)
        Spacer(modifier = Modifier.height(8.dp))
        Text(text = stringResource(place.descriptionRes), style = MaterialTheme.typography.bodyLarge)
    }
}