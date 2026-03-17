package com.example.uibasics

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.uibasics.ui.theme.UiBasicsTheme
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            UiBasicsTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    MyFirstUI(modifier = Modifier.padding(innerPadding),)
                }
            }
        }
    }
}

@Composable
fun MyFirstUI(modifier: Modifier = Modifier) {

    Scaffold(
        bottomBar = { BottomBar() }
    ) { padding ->

        LazyColumn(
            modifier = Modifier.padding(padding)
        ) {

            item { TopBar() }
            item { StoriesSection() }

            items(5) {
                PostItem()
            }
        }
    }
}

@Composable
fun TopBar() {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(12.dp),
        horizontalArrangement = Arrangement.SpaceBetween
    ) {

        Text(
            text = "Instagram",
            fontSize = 20.sp
        )

        Row {
            Text("❤️")
            Spacer(modifier = Modifier.width(10.dp))
            Text("✉️")
        }
    }
}
@Composable
fun StoriesSection() {
    LazyRow(
        modifier = Modifier.padding(8.dp)
    ) {
        items(10) { index ->
            StoryItem(name = "User $index")
        }
    }
}
@Composable
fun StoryItem(name: String) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = Modifier.padding(8.dp)
    ) {

        Box(
            modifier = Modifier
                .size(60.dp)
                .clip(CircleShape)
                .background(Color.Gray)
        )

        Text(name, fontSize = 12.sp)
    }
}
@Composable
fun FeedSection() {
    LazyColumn {
        items(5) {
            PostItem()
        }
    }
}
@Composable
fun PostItem() {

    var liked by remember { mutableStateOf(false) }

    Column(modifier = Modifier.fillMaxWidth()) {

        Text(
            text = "username",
            modifier = Modifier.padding(8.dp),
            fontWeight = FontWeight.Bold
        )

        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(200.dp)
                .background(Color.LightGray)
        )

        Row(modifier = Modifier.padding(8.dp)) {

            Text(
                text = if (liked) "❤️" else "🤍",
                modifier = Modifier.clickable {
                    liked = !liked
                }
            )

            Spacer(modifier = Modifier.width(10.dp))

            Text("💬")
        }
    }
}

@Composable
fun BottomBar() {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(12.dp),
        horizontalArrangement = Arrangement.SpaceAround
    ) {
        Text("🏠")
        Text("🔍")
        Text("➕")
        Text("🎬")
        Text("👤")
    }
}




