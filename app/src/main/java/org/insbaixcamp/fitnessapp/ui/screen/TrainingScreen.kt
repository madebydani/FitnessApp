package org.insbaixcamp.fitnessapp.ui.screen

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.Alignment
import androidx.compose.ui.graphics.RectangleShape
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import org.insbaixcamp.fitnessapp.R
import org.insbaixcamp.fitnessapp.data.Exercise
import org.insbaixcamp.fitnessapp.data.loadExercises

@Composable
fun TrainingScreen() {
    val context = LocalContext.current
    val listState = rememberLazyListState()
    var exercises by remember { mutableStateOf(emptyList<Exercise>()) }
    var page by remember { mutableIntStateOf(0) }
    var loading by remember { mutableStateOf(true) }
    var hasMore by remember { mutableStateOf(true) }
    val lastVisible by remember {
        derivedStateOf { listState.layoutInfo.visibleItemsInfo.lastOrNull()?.index ?: -1 }
    }

    LaunchedEffect(page) {
        val nextExercises = loadExercises(context.assets, page)
        exercises = exercises + nextExercises
        hasMore = nextExercises.isNotEmpty()
        loading = false
    }
    LaunchedEffect(lastVisible, loading) {
        if (!loading && hasMore && exercises.isNotEmpty() && lastVisible >= exercises.size - 2) {
            loading = true
            page++
        }
    }

    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        state = listState,
        contentPadding = PaddingValues(start = 16.dp, end = 16.dp, bottom = 16.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        items(exercises, key = { exercise -> exercise.id }) { exercise ->
            Card(Modifier.fillMaxWidth(), shape = RectangleShape) {
                Row(Modifier.padding(12.dp), verticalAlignment = Alignment.CenterVertically) {
                    AsyncImage(
                        model = exercise.imageUrl,
                        contentDescription = exercise.name,
                        placeholder = painterResource(R.drawable.exercise_placeholder),
                        error = painterResource(R.drawable.exercise_placeholder),
                        fallback = painterResource(R.drawable.exercise_placeholder),
                        contentScale = ContentScale.Fit,
                        modifier = Modifier.size(100.dp)
                    )
                    Text(
                        exercise.name,
                        modifier = Modifier.padding(start = 12.dp).weight(1f),
                        style = MaterialTheme.typography.titleMedium
                    )
                }
            }
        }
    }
}
