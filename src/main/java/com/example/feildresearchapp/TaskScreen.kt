package com.example.feildresearchapp


import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.*
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import compose.icons.FontAwesomeIcons
import compose.icons.fontawesomeicons.Solid
import compose.icons.fontawesomeicons.solid.Microscope
import compose.icons.fontawesomeicons.solid.Plus

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TaskScreen(navController: NavController) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Field Research Tasks") },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = Color(0xFF4CAF50),
                    titleContentColor = Color.White
                )
            )
        },
        floatingActionButton = {
            FloatingActionButton(
                onClick = { navController.navigate("create_task") },
                containerColor = Color(0xFF4CA3AF)
            ) {
                Icon(
                    imageVector = FontAwesomeIcons.Solid.Plus,
                    contentDescription = "Add Task",
                    tint = Color.White

                )
            }
        }
    ) { padding ->
        LazyColumn(
            contentPadding = padding,
            modifier = Modifier
                .fillMaxSize()
                .padding(8.dp)
        ) {
            items(5) { index ->
                TaskItem("Research Task #${index + 1}")
            }
        }
    }
}

@Composable
fun TaskItem(taskName: String) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 6.dp),
        colors = CardDefaults.cardColors(containerColor = Color(0xFF8FEA69))
    ) {
        Row(
            modifier = Modifier.padding(8.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(
                imageVector = FontAwesomeIcons.Solid.Microscope,
                contentDescription = "Microscope Icon",
                tint = Color(0xFF256EC5),
                modifier = Modifier.size(15.dp)
            )
            Spacer(modifier = Modifier.width(12.dp))
            Text(taskName, style = MaterialTheme.typography.bodyLarge)
        }
    }
}
@Preview(showBackground = true, showSystemUi = true)
@Composable
fun PreviewTaskScreen() {
    val navController = rememberNavController()
    TaskScreen(navController)
}

@Preview(showBackground = true)
@Composable
fun PreviewTaskItem() {
    TaskItem("Collect Soil Samples")
}
