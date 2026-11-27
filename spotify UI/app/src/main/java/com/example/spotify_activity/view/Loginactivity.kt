package com.example.spotify_activity.view

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.spotify_activity.R
import com.example.spotify_activity.ui.theme.DarkBlue
class Loginactivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            LoginBody()
        }
    }
}

@Composable
fun LoginBody() {
    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var visibility by remember { mutableStateOf(false) }
    Column(
        modifier = Modifier.fillMaxSize()
            .background(color = Color.White)
            .padding(horizontal = 4.dp, vertical = 2.dp)
    ) {
        Text(
            "Sign In",
            style = TextStyle(
                fontSize = 26.sp,
                color = DarkBlue,
                fontWeight = FontWeight.Bold,

                ),
            modifier = Modifier.fillMaxWidth().padding(top = 100.dp, bottom = 10.dp),
            textAlign = TextAlign.Center
        )
        Text(
            "Welcome back to application", style = TextStyle(
                fontSize = 14.sp,
                color = Color.Gray
            ), modifier = Modifier.fillMaxWidth(), textAlign = TextAlign.Center
        )

        Row(
            modifier = Modifier.fillMaxWidth().padding(top = 20.dp, start = 5.dp,end=5.dp),
            horizontalArrangement = Arrangement.SpaceEvenly
        ) {
            Card(
                colors = CardDefaults.cardColors(containerColor = Color.Blue.copy(alpha = 0.05f)),
                modifier = Modifier
                    .height(60.dp)
                    .weight(1f)
                    .padding(horizontal = 8.dp)
            ) {
                Row(
                    modifier =Modifier.fillMaxSize().padding(horizontal = 8.dp),
                    horizontalArrangement = Arrangement.SpaceEvenly,
                    verticalAlignment = Alignment.CenterVertically

                ) {
                    Image(
                        painterResource(R.drawable.facebook),
                        contentDescription = "Facebook",
                        modifier=Modifier.size(32.dp)
                    )
                    Text("Facebook",
                        style= TextStyle(fontSize = 16.sp),
                        modifier = Modifier.padding(start=3.dp))}
            }
            Card(
                colors = CardDefaults.cardColors(containerColor = Color.Blue.copy(alpha = 0.05f)),
                modifier = Modifier
                    .height(60.dp)
                    .weight(1f)
                    .padding(horizontal = 8.dp)
            ) {
                Row(
                    modifier =Modifier.fillMaxSize().padding(horizontal = 8.dp),
                    horizontalArrangement = Arrangement.SpaceEvenly,
                    verticalAlignment = Alignment.CenterVertically

                ) {
                    Image(
                        painterResource(R.drawable.google),
                        contentDescription = "Google",
                        modifier=Modifier.size(32.dp)
                    )
                    Text("Facebook",
                        style= TextStyle(fontSize = 16.sp),
                        modifier = Modifier.padding(start=3.dp))
                }
            }
        }
        Row(modifier = Modifier.fillMaxWidth()
            .padding(16.dp),
            verticalAlignment = Alignment.CenterVertically

            ) {
            HorizontalDivider(modifier = Modifier.weight(1f).padding(end = 12.dp))
            Text("Or")
            HorizontalDivider(modifier = Modifier.weight(1f).padding(start = 12.dp))
        }
        OutlinedTextField(
            value=email,
            colors= TextFieldDefaults.colors(
                unfocusedTextColor = Color.Blue.copy(alpha = 0.1f),
                focusedTextColor = Color.Blue.copy(alpha = 0.1f),
                focusedIndicatorColor = Color.Blue.copy(alpha = 0.1f),
                unfocusedIndicatorColor = Color.Transparent
            ),
            placeholder = {Text( "abc@gmail.com")},
            onValueChange = {
                email =it
            },
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 20.dp)

        )
        Spacer(modifier =Modifier.height(20.dp))
        OutlinedTextField(
            value=password,
            colors= TextFieldDefaults.colors(
                unfocusedTextColor = Color.Blue.copy(alpha = 0.1f),
                focusedTextColor = Color.Blue.copy(alpha = 0.1f),
                focusedIndicatorColor = Color.Blue.copy(alpha = 0.1f),
                unfocusedIndicatorColor = Color.Transparent
            ),
            placeholder = {Text( "********")},
            onValueChange = {
                password =it
            },
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 20.dp),
            trailingIcon = {
                IconButton(onClick = {visibility=!visibility}) {
                    Icon(
                        painterResource(
                            if (!visibility){
                                R.drawable.baseline_visibility_off_24
                            }
                            else {
                                R.drawable.baseline_visibility_24
                            }
                        ),
                        contentDescription = null
                    )
                }
            }

        )
    }
}
@Preview(showBackground = true)
@Composable
fun LoginPreview() {
LoginBody()
}