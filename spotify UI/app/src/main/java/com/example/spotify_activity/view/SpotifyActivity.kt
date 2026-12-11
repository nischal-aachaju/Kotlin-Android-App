package com.example.spotify_activity.view

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.spotify_activity.R
import android.content.Intent
import androidx.compose.ui.platform.LocalContext
class MainActivity : ComponentActivity() {
    @OptIn(ExperimentalMaterial3Api::class)
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            var selectedIndex by remember { mutableIntStateOf(0) }
            val context = LocalContext.current
                data class NavigationItem(val title: String, val icon: Int)
                val items = listOf(
                    NavigationItem("Home", R.drawable.baseline_settings_24),
                    NavigationItem("Search", R.drawable.baseline_search_24),
                    NavigationItem("Profile", R.drawable.profile_icon)
                )
            Scaffold(
                topBar = {
                    TopAppBar(
                        colors = TopAppBarDefaults.topAppBarColors(
                            containerColor = Color.Magenta,
                            titleContentColor = Color.Yellow,
                            navigationIconContentColor = Color.White,
                            actionIconContentColor = Color.White
                        ),
                        title = {
                            Text("Dashboard")
                        },
                        navigationIcon = {
                            IconButton (onClick = {

                            }) {
                                Icon(painterResource(R.drawable.baseline_arrow_back_24), contentDescription = "Back")
                            }
                        },
                        actions = {
                            IconButton(onClick = {}) {
                                Icon(painterResource(R.drawable.baseline_search_24), contentDescription = "Search")
                            }
                            IconButton(onClick = {}) {
                                Icon(painterResource(R.drawable.baseline_settings_24), contentDescription = "More")
                            }
                        },

                        )
                },
                floatingActionButton = {
                    FloatingActionButton(
                        onClick = {
                            context.startActivity(Intent(context, AddProductActivity::class.java))
                        }
                    ) {
                        Icon(
                            painter = painterResource(R.drawable.baseline_add_24),
                            contentDescription = "Add Product"
                        )
                    }
                },
                bottomBar = {
                    NavigationBar {
                        items.forEachIndexed { index, item ->
                            NavigationBarItem(
                                selected = selectedIndex == index,
                                onClick = { selectedIndex = index },
                                icon = {
                                    Icon(
                                        painter = painterResource(item.icon),
                                        contentDescription = item.title,
                                        modifier= Modifier.size(24.dp)
                                    )
                                },
                                label = { Text(item.title) }
                            )
                        }
                    }
                }

            ) {
                    padding ->
                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(padding)
                ) {
                    when (selectedIndex){
                        0->SpotifyBody()
                        1->SearchBody()
                        2->ProfileScreen()
                    }
                }
            }

        }
    }
}

@Composable
fun SpotifyBody() {

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(start = 12.dp,end = 12.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(bottom = 20.dp)
        ) {
            Row(modifier = Modifier.weight(1f)) {
                Text(
                    "Recently Played",
                    modifier = Modifier.padding(top = 3.dp),
                    style = TextStyle(
                        fontWeight = FontWeight.Bold,
                        fontSize = 20.sp
                    )
                )
            }

            Row(
                modifier = Modifier.weight(1f),
                horizontalArrangement = Arrangement.End
            ) {
                Image(
                    painterResource(R.drawable.notification),
                    contentDescription = null,
                    modifier = Modifier
                        .size(35.dp)
                        .padding(horizontal = 5.dp, vertical = 0.dp)
                )
                Image(
                    painterResource(R.drawable.history),
                    contentDescription = null,
                    modifier = Modifier
                        .size(35.dp)
                        .padding(horizontal = 5.dp, vertical = 0.dp)
                )
                Image(
                    painterResource(R.drawable.setting),
                    contentDescription = null,
                    modifier = Modifier
                        .size(30.dp)
                        .padding(top = 4.dp, start = 5.dp, end = 5.dp)
                )
            }
        }
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 0.dp, bottom = 20.dp)
        ) {
            Column(
                modifier = Modifier.padding(horizontal = 8.dp, vertical = 0.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Image(
                    painter = painterResource(R.drawable.arijitsingh),
                    contentDescription = "Profile",
                    modifier = Modifier
                        .size(80.dp)
                        .padding(2.dp)
                        .clip(shape = CircleShape),
                    contentScale = ContentScale.Crop
                )
                Text(
                    text = "Arijit Singh",
                    textAlign = TextAlign.Center,
                    style = TextStyle(
                        fontWeight = FontWeight.W600,
                        fontSize = 14.sp
                    )
                )
            }
            Column(
                modifier = Modifier.padding(horizontal = 8.dp, vertical = 0.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Image(
                    painter = painterResource(R.drawable.atifaslam),
                    contentDescription = "Profile",
                    modifier = Modifier
                        .size(80.dp)
                        .padding(2.dp)
                        .clip(shape = CircleShape),
                    contentScale = ContentScale.Crop
                )
                Text(
                    text = "Atif Aslam",
                    textAlign = TextAlign.Center,
                    style = TextStyle(
                        fontWeight = FontWeight.W600,
                        fontSize = 14.sp
                    )
                )
            }
        }
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Row {
                Image(
                    painter = painterResource(R.drawable.musicillustration),
                    contentDescription = "Music Illustration",
                    modifier = Modifier
                        .size(80.dp)
                        .clip(RoundedCornerShape(14.dp))
                        .padding(2.dp),
                )
            }
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 2.dp, start = 5.dp),
                verticalArrangement = Arrangement.Center
            ) {
                Text(
                    "#SPOTIFYWRAPPED",
                    style = TextStyle(
                        color = Color.Gray,
                        fontWeight = FontWeight.W600
                    )
                )
                Text(
                    "Your 2021 in Review",
                    style = TextStyle(
                        fontSize = 24.sp,
                        fontWeight = FontWeight.W600
                    )
                )
            }
        }
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 15.dp, start = 2.dp),
            horizontalArrangement = Arrangement.Start
        ) {
            Column(
                modifier = Modifier.padding(end = 20.dp)
            ) {
                Image(
                    painter = painterResource(R.drawable.bindas),
                    contentDescription = "Dindas",
                    modifier = Modifier.size(150.dp)
                )
                Text(
                    "Your Top Songs",
                    modifier = Modifier.padding(top = 4.dp)
                )
            }
            Column(
                modifier = Modifier.padding(end = 10.dp)
            ) {
                Image(
                    painter = painterResource(R.drawable.aagya),
                    contentDescription = "Dindas",
                    modifier = Modifier.size(150.dp)
                )
                Text(
                    "Rachana dahal",
                    modifier = Modifier.padding(top = 4.dp)
                )
            }
        }
        Row(
            modifier = Modifier.padding(top = 10.dp, start = 2.dp)
        ) {
            Text(
                text = "Editor's Picks",
                style = TextStyle(
                    fontSize = 22.sp,
                    fontWeight = FontWeight.W800
                )
            )
        }
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 5.dp, start = 2.dp),
            horizontalArrangement = Arrangement.Start
        ) {
            Column(
                modifier = Modifier
                    .padding(end = 20.dp)
                    .height(200.dp)
                    .width(150.dp)
            ) {
                Image(
                    painter = painterResource(R.drawable.styogi),
                    contentDescription = "Dindas",
                    modifier = Modifier.size(150.dp)
                )
                Text(
                    "St Yogi, Sanu Sunar, Ed Sheeran",
                    modifier = Modifier.padding(top = 4.dp),
                    color = Color.Black
                )
            }
            Column(
                modifier = Modifier
                    .height(200.dp)
                    .width(150.dp)
                    .padding(end = 10.dp)
            ) {
                Image(
                    painter = painterResource(R.drawable.nasty),
                    contentDescription = "Dindas",
                    modifier = Modifier.size(150.dp)
                )
                Text(
                    "Tinasha Quantum Baby",
                    modifier = Modifier.padding(top = 4.dp),
                    color = Color.Black
                )
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun SpotifyPreview() {
    SpotifyBody()
}
