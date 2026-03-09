package com.example.habittrackingapp.presentation.progress

import android.view.ViewGroup
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.unit.dp
import androidx.compose.ui.viewinterop.AndroidView
import androidx.hilt.navigation.compose.hiltViewModel
import com.github.mikephil.charting.charts.BarChart
import com.github.mikephil.charting.charts.LineChart
import com.github.mikephil.charting.charts.PieChart
import com.github.mikephil.charting.data.*
import com.github.mikephil.charting.utils.ColorTemplate

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ProgressScreen(
    onNavigateBack: () -> Unit,
    viewModel: ProgressViewModel = hiltViewModel()
) {
    val uiState by viewModel.uiState.collectAsState()

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Progress Insights") },
                navigationIcon = {
                    IconButton(onClick = onNavigateBack) {
                        Icon(Icons.Default.ArrowBack, contentDescription = "Back")
                    }
                }
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(16.dp)
                .verticalScroll(rememberScrollState())
        ) {
            Text(text = "Completion Rate (Last 30 Days)", style = MaterialTheme.typography.titleMedium)
            LineChartView(uiState.dailyCompletionRate)
            
            Spacer(modifier = Modifier.height(24.dp))
            
            Text(text = "Completions per Habit", style = MaterialTheme.typography.titleMedium)
            BarChartView(uiState.habits)

            Spacer(modifier = Modifier.height(24.dp))
            
            Text(text = "Habit Categories", style = MaterialTheme.typography.titleMedium)
            PieChartView(uiState.categoryDistribution)
        }
    }
}

@Composable
fun LineChartView(data: Map<String, Float>) {
    AndroidView(
        modifier = Modifier
            .fillMaxWidth()
            .height(200.dp),
        factory = { context ->
            LineChart(context).apply {
                layoutParams = ViewGroup.LayoutParams(
                    ViewGroup.LayoutParams.MATCH_PARENT,
                    ViewGroup.LayoutParams.MATCH_PARENT
                )
                description.isEnabled = false
                xAxis.isEnabled = false // Dates can be cluttered
            }
        },
        update = { chart ->
            val entries = data.entries.sortedBy { it.key }.mapIndexed { index, entry ->
                Entry(index.toFloat(), entry.value)
            }
            val dataSet = LineDataSet(entries, "Completion %").apply {
                color = ColorTemplate.MATERIAL_COLORS[0]
                setDrawCircles(false)
                setDrawValues(false)
                lineWidth = 2f
            }
            chart.data = LineData(dataSet)
            chart.invalidate()
        }
    )
}

@Composable
fun BarChartView(habits: List<com.example.habittrackingapp.domain.model.Habit>) {
    AndroidView(
        modifier = Modifier
            .fillMaxWidth()
            .height(200.dp),
        factory = { context ->
            BarChart(context).apply {
                description.isEnabled = false
                xAxis.isEnabled = false
            }
        },
        update = { chart ->
            val entries = habits.mapIndexed { index, habit ->
                BarEntry(index.toFloat(), habit.totalCompletions.toFloat())
            }
            val dataSet = BarDataSet(entries, "Total Completions").apply {
                colors = ColorTemplate.MATERIAL_COLORS.toList()
            }
            chart.data = BarData(dataSet)
            chart.invalidate()
        }
    )
}

@Composable
fun PieChartView(categoryData: Map<String, Int>) {
    AndroidView(
        modifier = Modifier
            .fillMaxWidth()
            .height(200.dp),
        factory = { context ->
            PieChart(context).apply {
                description.isEnabled = false
                legend.isEnabled = true
            }
        },
        update = { chart ->
            val entries = categoryData.map { (category, count) ->
                PieEntry(count.toFloat(), category)
            }
            val dataSet = PieDataSet(entries, "Categories").apply {
                colors = ColorTemplate.MATERIAL_COLORS.toList()
                valueTextColor = android.graphics.Color.WHITE
                valueTextSize = 12f
            }
            chart.data = PieData(dataSet)
            chart.invalidate()
        }
    )
}
