package com.example.spotify_activity.view

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.spotify_activity.R

data class UserProfile(
    val name: String,
    val email: String,
    val phone: String,
    val bio: String
)

@Composable
fun ProfileScreen() {
    var profile by remember {
        mutableStateOf(
            UserProfile(
                name = "Nischal",
                email = "nischal@example.com",
                phone = "+977 98XXXXXXXX",
                bio = "BSc Computing student in Kathmandu."
            )
        )
    }
    var isEditing by remember { mutableStateOf(false) }

    // Draft values used only while editing
    var draftName by remember { mutableStateOf(profile.name) }
    var draftEmail by remember { mutableStateOf(profile.email) }
    var draftPhone by remember { mutableStateOf(profile.phone) }
    var draftBio by remember { mutableStateOf(profile.bio) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        // Header
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Text(
                text = "Profile",
                style = MaterialTheme.typography.headlineMedium
            )
            if (!isEditing) {
                FilledTonalButton(onClick = {
                    draftName = profile.name
                    draftEmail = profile.email
                    draftPhone = profile.phone
                    draftBio = profile.bio
                    isEditing = true
                }) {
                    Icon(painterResource(R.drawable.baseline_edit_24), contentDescription = null, modifier = Modifier.size(18.dp))
                    Spacer(Modifier.width(8.dp))
                    Text("Edit")
                }
            }
        }

        Spacer(Modifier.height(24.dp))

        // Avatar
        Image(
            painter = painterResource(id = R.drawable.baseline_person_24),
            contentDescription = "Profile picture",
            colorFilter = ColorFilter.tint(MaterialTheme.colorScheme.onPrimaryContainer),
            modifier = Modifier
                .size(120.dp)
                .clip(CircleShape)
                .background(MaterialTheme.colorScheme.primaryContainer)
                .padding(24.dp)
        )

        Spacer(Modifier.height(24.dp))

        if (isEditing) {
            OutlinedTextField(
                value = draftName,
                onValueChange = { draftName = it },
                label = { Text("Name") },
                singleLine = true,
                modifier = Modifier.fillMaxWidth()
            )
            Spacer(Modifier.height(12.dp))
            OutlinedTextField(
                value = draftEmail,
                onValueChange = { draftEmail = it },
                label = { Text("Email") },
                singleLine = true,
                modifier = Modifier.fillMaxWidth()
            )
            Spacer(Modifier.height(12.dp))
            OutlinedTextField(
                value = draftPhone,
                onValueChange = { draftPhone = it },
                label = { Text("Phone") },
                singleLine = true,
                modifier = Modifier.fillMaxWidth()
            )
            Spacer(Modifier.height(12.dp))
            OutlinedTextField(
                value = draftBio,
                onValueChange = { draftBio = it },
                label = { Text("Bio") },
                minLines = 3,
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(Modifier.height(24.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                OutlinedButton(
                    onClick = { isEditing = false },
                    modifier = Modifier.weight(1f)
                ) { Text("Cancel") }

                Button(
                    onClick = {
                        profile = UserProfile(
                            name = draftName.trim(),
                            email = draftEmail.trim(),
                            phone = draftPhone.trim(),
                            bio = draftBio.trim()
                        )
                        isEditing = false
                    },
                    enabled = draftName.isNotBlank(),
                    modifier = Modifier.weight(1f)
                ) { Text("Save") }
            }
        } else {
            Text(
                text = profile.name,
                style = MaterialTheme.typography.headlineSmall
            )
            Spacer(Modifier.height(24.dp))

            Card(modifier = Modifier.fillMaxWidth()) {
                Column(Modifier.padding(16.dp)) {
                    ProfileInfoRow(label = "Email", value = profile.email)
                    HorizontalDivider(Modifier.padding(vertical = 12.dp))
                    ProfileInfoRow(label = "Phone", value = profile.phone)
                    HorizontalDivider(Modifier.padding(vertical = 12.dp))
                    ProfileInfoRow(label = "Bio", value = profile.bio)
                }
            }
        }
    }
}

@Composable
private fun ProfileInfoRow(label: String, value: String) {
    Column {
        Text(
            text = label,
            style = MaterialTheme.typography.labelMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
        Spacer(Modifier.height(2.dp))
        Text(
            text = value.ifBlank { "—" },
            style = MaterialTheme.typography.bodyLarge
        )
    }
}

@Composable
@Preview
fun ProfileScreenPreview() {
    ProfileScreen()
}