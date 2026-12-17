package com.example.phone_1

import android.os.Bundle
import android.util.Log
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.material3.windowsizeclass.ExperimentalMaterial3WindowSizeClassApi
import androidx.compose.material3.windowsizeclass.WindowWidthSizeClass
import androidx.compose.material3.windowsizeclass.calculateWindowSizeClass
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.example.phone_1.ui.theme.Phone_1Theme

class CounterViewModel : ViewModel() {
    var count by mutableIntStateOf(0)

    fun increment() {
        count++
    }
}

class MainActivity : ComponentActivity() {

    companion object {
        private const val TAG = "MainActivityLifecycle"
    }

    @OptIn(ExperimentalMaterial3WindowSizeClassApi::class)
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        Log.d(TAG, "onCreate")

        val viewModel = ViewModelProvider(this)[CounterViewModel::class.java]

        setContent {
            Phone_1Theme {
                val windowSizeClass = calculateWindowSizeClass(this@MainActivity)
                ResponsiveScreen(
                    widthSizeClass = windowSizeClass.widthSizeClass,
                    viewModel = viewModel
                )
            }
        }
    }

    override fun onStart() { super.onStart(); Log.d(TAG, "onStart") }
    override fun onResume() { super.onResume(); Log.d(TAG, "onResume") }
    override fun onPause() { super.onPause(); Log.d(TAG, "onPause") }
    override fun onStop() { super.onStop(); Log.d(TAG, "onStop") }
    override fun onDestroy() { super.onDestroy(); Log.d(TAG, "onDestroy") }
}

@Composable
fun ResponsiveScreen(
    widthSizeClass: WindowWidthSizeClass,
    viewModel: CounterViewModel
) {
    var selected by remember { mutableStateOf("Элемент 1") }
    val items = listOf("Элемент 1", "Элемент 2", "Элемент 3")

    Surface(modifier = Modifier.fillMaxSize()) {
        when (widthSizeClass) {
            WindowWidthSizeClass.Compact -> {
                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(16.dp)
                ) {
                    ListBlock(items, selected) { selected = it }
                    Spacer(Modifier.height(16.dp))
                    DetailsBlock(selected, viewModel)
                }
            }

            WindowWidthSizeClass.Medium,
            WindowWidthSizeClass.Expanded -> {
                Row(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(16.dp)
                ) {
                    Box(modifier = Modifier.weight(1f)) {
                        ListBlock(items, selected) { selected = it }
                    }
                    Spacer(Modifier.width(16.dp))
                    Box(modifier = Modifier.weight(1f)) {
                        DetailsBlock(selected, viewModel)
                    }
                }
            }

            else -> {
                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(16.dp)
                ) {
                    ListBlock(items, selected) { selected = it }
                    Spacer(Modifier.height(16.dp))
                    DetailsBlock(selected, viewModel)
                }
            }
        }
    }
}

@Composable
fun ListBlock(
    items: List<String>,
    selected: String,
    onSelect: (String) -> Unit
) {
    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
        items.forEach { item ->
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .clickable { onSelect(item) }
            ) {
                Text(
                    text = item,
                    modifier = Modifier.padding(16.dp)
                )
            }
        }
    }
}

@Composable
fun DetailsBlock(selected: String, viewModel: CounterViewModel) {
    Column(
        modifier = Modifier.fillMaxWidth(),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(text = "Выбрано: $selected")
        Spacer(Modifier.height(8.dp))
        Text(text = "Счётчик: ${viewModel.count}")
        Spacer(Modifier.height(8.dp))
        Button(onClick = { viewModel.increment() }) {
            Text("Увеличить")
        }
    }
}

@Preview(showBackground = true, name = "Compact")
@Composable
fun CompactPreview() {
    Phone_1Theme {
        ResponsiveScreen(
            widthSizeClass = WindowWidthSizeClass.Compact,
            viewModel = CounterViewModel()
        )
    }
}

@Preview(showBackground = true, name = "Expanded", widthDp = 840, heightDp = 400)
@Composable
fun ExpandedPreview() {
    Phone_1Theme {
        ResponsiveScreen(
            widthSizeClass = WindowWidthSizeClass.Expanded,
            viewModel = CounterViewModel()
        )
    }
}