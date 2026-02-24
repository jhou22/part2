package com.example.part2

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
//import com.example.myapplication.ui.theme.MyApplicationTheme
import androidx.compose.material3.* // Imports all M3 components
import androidx.compose.runtime.*
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.ShoppingCart
import androidx.compose.ui.Alignment
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Color.Companion.Blue
import androidx.compose.ui.graphics.Color.Companion.Red
import androidx.compose.ui.graphics.RectangleShape
import androidx.compose.ui.unit.dp
import androidx.compose.ui.zIndex
import com.example.compose.AppTheme
//import androidx.compose.foundation.layout.weight

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            AppTheme() {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    Greeting(
                        name = "Android",
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}

@Composable
fun Greeting(name: String, modifier: Modifier = Modifier) {
    Text(
        text = "",
        modifier = modifier
    )
    ProfileScreen()

}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ProfileScreen() {
    Column {
        TopAppBar(title = {
            Text(text = "About Me")
        }, modifier = Modifier.padding(16.dp).fillMaxWidth())
        Box(modifier = Modifier.fillMaxSize()) {

                Box(modifier = Modifier.fillMaxWidth().background(Color.Blue))
                Card(
                    modifier = Modifier.fillMaxWidth().padding(horizontal = 24.dp)
                        .align(Alignment.TopCenter).offset(y = 180.dp).zIndex(1f).shadow(32.dp),
                    shape = RoundedCornerShape(16.dp)
                ) {
                    Column(
                        modifier = Modifier.fillMaxWidth().padding(top = 70.dp, bottom = 128.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Row {
                            Icon(
                                imageVector = Icons.Filled.LocationOn,
                                contentDescription = "Shopping cart",
                            )
                            Text("On Call")
                        }

                        Button(onClick = {}) {
                            Text("Press me to say hello through my phone")
                        }
                        
                        FilledTonalButton(onClick = {}) {
                            Text("Press me to say goodbye through my phone")
                        }
                    }
                }

                Box(
                    modifier = Modifier.align(Alignment.TopCenter).offset(y = 140.dp).zIndex(2f)
                        .size(100.dp).aspectRatio(1f).shadow(8.dp, CircleShape).clip(CircleShape)
                        .background(Color.White)
                ) {
                    Text(text = "")
                }
            }


    }

}
@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    AppTheme() {
        ProfileScreen()
    }
}