package com.example.midtermlazylistapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.ElevatedCard
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.midtermlazylistapp.ui.theme.MidtermLazyListAppTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MidtermLazyListAppTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    val students = listOf(
                        "Alice","Bob","Charlie","Dana","Eric",
                        "Fatima","Grace","Hiro","Isabel","Jack",
                        "Karen","Luis","Maya","Nate","Olivia",
                        "Priya","Quinn","Ravi","Sara","Tom",
                        "Jimmy", "Curtis", "Xander", "Richard", "Laura"
                    )

                    LazyListColumn(modifier=Modifier.padding(innerPadding), list = students)
                }
            }
        }
    }
}

@Composable
fun LazyListColumn(list: List<String>, modifier: Modifier) {
    LazyColumn(modifier = modifier.fillMaxSize(), horizontalAlignment = Alignment.CenterHorizontally, userScrollEnabled = true) {
        items(list) { item ->
            ListRow(item)
        }
    }
}

@Composable
fun ListRow(item: String){
    ElevatedCard(modifier = Modifier.padding(8.dp)) {
        Text(text=item, fontSize = 24.sp, modifier = Modifier.padding(8.dp))

    }
}


@Composable
fun Greeting(name: String, modifier: Modifier = Modifier) {
    Text(
        text = "Hello $name!",
        modifier = modifier
    )
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    MidtermLazyListAppTheme {
        Greeting("Android")
    }
}