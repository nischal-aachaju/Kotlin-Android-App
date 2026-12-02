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
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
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
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.spotify_activity.R
import com.example.spotify_activity.ui.theme.DarkBlue
import com.example.spotify_activity.view.ui.theme.Spotify_activityTheme

class RegisterPage : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            RegisterBody()
        }
    }
}

@Composable
fun RegisterBody(
    onRegisterClick: (
        firstName: String,
        lastName: String,
        email: String,
        contact: String,
        password: String
    ) -> Unit = { _, _, _, _, _ -> },
    onLoginClick: () -> Unit = {}

){
    var firstName by remember { mutableStateOf("") }
    var lastName by remember { mutableStateOf("") }
    var email by remember { mutableStateOf("") }
    var contact by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var visibility by remember { mutableStateOf(false) }
    var error by remember { mutableStateOf<String?>(null) }

    Column(
        modifier = Modifier.fillMaxSize()
            .background(color = Color.White)
            .padding(horizontal = 4.dp, vertical = 2.dp)
    ) {
        Text(
            "Sign Up",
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
        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(vertical = 24.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Text(
                text = "Create Account",
                fontSize = 28.sp,
                fontWeight = FontWeight.Bold
            )

            Spacer(modifier = Modifier.height(24.dp))

            // First name + Last name side by side
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 20.dp),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                AuthTextField(
                    value = firstName,
                    onValueChange = { firstName = it },
                    placeholder = "First name",
                    modifier = Modifier.weight(1f)
                )
                AuthTextField(
                    value = lastName,
                    onValueChange = { lastName = it },
                    placeholder = "Last name",
                    modifier = Modifier.weight(1f)
                )
            }

            Spacer(modifier = Modifier.height(20.dp))

            AuthTextField(
                value = email,
                onValueChange = { email = it },
                placeholder = "abc@gmail.com",
                keyboardType = KeyboardType.Email,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 20.dp)
            )

            Spacer(modifier = Modifier.height(20.dp))

            AuthTextField(
                value = contact,
                onValueChange = { contact = it },
                placeholder = "Contact number",
                keyboardType = KeyboardType.Phone,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 20.dp)
            )

            Spacer(modifier = Modifier.height(20.dp))

            AuthTextField(
                value = password,
                onValueChange = { password = it },
                placeholder = "********",
                keyboardType = KeyboardType.Password,
                visualTransformation = if (visibility) {
                    VisualTransformation.None
                } else {
                    PasswordVisualTransformation()
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 20.dp),
                trailingIcon = {
                    IconButton(onClick = { visibility = !visibility }) {
                        Icon(
                            painter = painterResource(
                                if (visibility) R.drawable.baseline_visibility_24
                                else R.drawable.baseline_visibility_off_24
                            ),
                            contentDescription = if (visibility) "Hide password" else "Show password"
                        )
                    }
                }
            )

            error?.let {
                Spacer(modifier = Modifier.height(12.dp))
                Text(
                    text = it,
                    color = MaterialTheme.colorScheme.error,
                    modifier = Modifier.padding(horizontal = 20.dp)
                )
            }

            Spacer(modifier = Modifier.height(28.dp))

            Button (
                onClick = {
                    error = when {
                        firstName.isBlank() || lastName.isBlank() ||
                                email.isBlank() || contact.isBlank() || password.isBlank() ->
                            "Please fill in all fields"
                        !android.util.Patterns.EMAIL_ADDRESS.matcher(email).matches() ->
                            "Enter a valid email address"
                        password.length < 6 ->
                            "Password must be at least 6 characters"
                        else -> null
                    }
                    if (error == null) {
                        onRegisterClick(
                            firstName.trim(),
                            lastName.trim(),
                            email.trim(),
                            contact.trim(),
                            password
                        )
                    }
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 20.dp)
                    .height(52.dp)
            ) {
                Text("Register", fontSize = 16.sp)
            }

            Spacer(modifier = Modifier.height(8.dp))

            TextButton (onClick = onLoginClick) {
                Text("Already have an account? Login")
            }
        }
    }
}

@Composable
private fun AuthTextField(
    value: String,
    onValueChange: (String) -> Unit,
    placeholder: String,
    modifier: Modifier = Modifier,
    keyboardType: KeyboardType = KeyboardType.Text,
    visualTransformation: VisualTransformation = VisualTransformation.None,
    trailingIcon: @Composable (() -> Unit)? = null
) {
    OutlinedTextField(
        value = value,
        onValueChange = onValueChange,
        placeholder = { Text(placeholder) },
        singleLine = true,
        keyboardOptions = KeyboardOptions(keyboardType = keyboardType),
        visualTransformation = visualTransformation,
        trailingIcon = trailingIcon,
        colors = OutlinedTextFieldDefaults.colors(
            focusedBorderColor = MaterialTheme.colorScheme.primary,
            unfocusedBorderColor = MaterialTheme.colorScheme.outline.copy(alpha = 0.4f)
        ),
        modifier = modifier
    )
}


@Preview(showBackground = true)
@Composable
fun RegisterPreview() {
    RegisterBody()
}