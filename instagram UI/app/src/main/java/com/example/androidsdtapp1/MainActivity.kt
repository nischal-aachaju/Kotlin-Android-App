package com.example.androidsdtapp1

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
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
import androidx.compose.material3.Icon
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.layout.layout
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.androidsdtapp1.ui.theme.AndroidSdtApp1Theme
import com.example.androidsdtapp1.ui.theme.Purple80
import com.example.androidsdtapp1.ui.theme.Red
import com.example.androidsdtapp1.ui.theme.White

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
           MainBody()
        }
    }
}

@Composable
fun MainBody(){
    Column (
        modifier = Modifier
            .fillMaxSize()
            .background(White)

    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
//                .padding(10.dp)
//                .padding(horizontal = 20.dp, vertical = 10.dp)
                .padding(start = 4.dp, top = 10.dp, end = 10.dp)
                ,
            horizontalArrangement = Arrangement.SpaceBetween

        ) {
            Icon(
                painterResource(  R.drawable.baseline_arrow_back_ios_new_24),
                contentDescription = "Back Icon"
            )
            Text( text = "Nischal0808",
                style = TextStyle(
                    fontSize = 18.sp,
                    fontWeight = FontWeight.W700,
//                    color = Red.copy(1f),
                )
            )
            Icon(painterResource(R.drawable.baseline_more_horiz_24),
                contentDescription = "More Info")
        }
        Row(    modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 10.dp)
            ,
                horizontalArrangement = Arrangement.SpaceEvenly,
                verticalAlignment =  Alignment.CenterVertically,
) {
            Image(
                painter = painterResource(R.drawable.profile1), contentDescription = "Profile"
                , modifier = Modifier
                    .height(80.dp)
                    .width(80.dp)
//                    .clip(shape = RoundedCornerShape(100.dp))
                    .clip(shape= CircleShape)
                ,
                contentScale = ContentScale.Crop
            )
            Column( horizontalAlignment = Alignment.CenterHorizontally) {
                Text("109")
                Text("Posts")
            }
            Column( horizontalAlignment = Alignment.CenterHorizontally) {
                Text("132k")
                Text("Followers")
            }
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Text("109")
                Text("Following")
            }
        }
        Column(
            modifier = Modifier
                .padding(vertical = 10.dp, horizontal = 20.dp)

        ) {
            Text (text="Nischal0808",
                style=TextStyle(fontSize = 14.sp, fontWeight = FontWeight.W700,))

            Text("Description")
            Text("Student of softwarica")
        }

        Row() {
            Column(){
                Image(
                    painter = painterResource(R.drawable.profile1), contentDescription = "Profile"
                    , modifier = Modifier
                        .height(80.dp)
                        .width(80.dp)
                        .padding(2.dp)
                        .border(
                            BorderStroke(2.dp, Color.Gray),
                            CircleShape)
//                    .clip(shape = RoundedCornerShape(100.dp))
                        .clip(shape= CircleShape)
                    ,
                    contentScale = ContentScale.Crop
                )
                Text("Story 1")
            }
            Column(){
                Image(
                    painter = painterResource(R.drawable.profile1), contentDescription = "Profile"
                    , modifier = Modifier
                        .height(80.dp)
                        .width(80.dp)
                        .padding(2.dp)
                        .border(
                            BorderStroke(2.dp, Color.Gray),
                            CircleShape)
//                    .clip(shape = RoundedCornerShape(100.dp))
                        .clip(shape= CircleShape)
                    ,
                    contentScale = ContentScale.Crop
                )
                Text("Story 1")
            }
            Column(){
                Image(
                    painter = painterResource(R.drawable.profile1), contentDescription = "Profile"
                    , modifier = Modifier
                        .height(80.dp)
                        .width(80.dp)
                        .padding(2.dp)
                        .border(
                            BorderStroke(2.dp, Color.Gray),
                            CircleShape)
//                    .clip(shape = RoundedCornerShape(100.dp))
                        .clip(shape= CircleShape)
                    ,
                    contentScale = ContentScale.Crop
                )
                Text("Story 1")
            }
            Image(
                painter = painterResource(R.drawable.profile1), contentDescription = "Profile"
                , modifier = Modifier
                    .height(80.dp)
                    .width(80.dp)
                    .padding(2.dp)
                    .border(
                        BorderStroke(2.dp, Color.Gray),
                        CircleShape)
//                    .clip(shape = RoundedCornerShape(100.dp))
                    .clip(shape= CircleShape)
                ,
                contentScale = ContentScale.Crop
            )
            Image(
                painter = painterResource(R.drawable.profile1), contentDescription = "Profile"
                , modifier = Modifier
                    .height(80.dp)
                    .width(80.dp)
                    .padding(2.dp)
                    .border(
                        BorderStroke(2.dp, Color.Gray),
                        CircleShape)
//                    .clip(shape = RoundedCornerShape(100.dp))
                    .clip(shape= CircleShape)
                ,
                contentScale = ContentScale.Crop
            )
        }
    }



}


@Preview
@Composable
fun MainPreview(){
    MainBody()
}