package com.memory.pam5_NavigasiAntarLayar.screens.profile

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import org.jetbrains.compose.resources.painterResource
import pam5_navigasiantarlayar.composeapp.generated.resources.Res
import pam5_navigasiantarlayar.composeapp.generated.resources.memory
import com.memory.pam5_NavigasiAntarLayar.viewmodel.ProfileViewModel
import com.memory.pam5_NavigasiAntarLayar.viewmodel.ProfileUiState
import com.memory.pam5_NavigasiAntarLayar.viewmodel.ThemeViewModel

val SoftPinkProfile = Color(0xFFF8BBD0)
val DeepPink = Color(0xFF880E4F)
val MediumPink = Color(0xFFAD1457)
val CardPinkProfile = Color(0xFFFCE4EC)

@Composable
fun ProfileScreen(
    profileViewModel: ProfileViewModel = viewModel(),
    themeViewModel: ThemeViewModel = viewModel()
) {
    val uiState = profileViewModel.uiState.collectAsState().value
    val isDarkMode = themeViewModel.isDarkMode.collectAsState().value

    if (uiState.isEditing) {
        EditProfileScreen(
            editName = uiState.editName,
            editBio = uiState.editBio,
            onNameChange = { profileViewModel.updateEditName(it) },
            onBioChange = { profileViewModel.updateEditBio(it) },
            onSave = { profileViewModel.saveProfile() },
            onCancel = { profileViewModel.cancelEditing() }
        )
    } else {
        ProfileContent(
            uiState = uiState,
            isDarkMode = isDarkMode,
            onEditClick = { profileViewModel.startEditing() },
            onToggleDarkMode = { themeViewModel.toggleDarkMode() }
        )
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ProfileContent(
    uiState: ProfileUiState,
    isDarkMode: Boolean,
    onEditClick: () -> Unit,
    onToggleDarkMode: () -> Unit
) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Column {
                        Text(
                            text = "Profile",
                            fontFamily = FontFamily.Serif,
                            fontWeight = FontWeight.Bold,
                            fontSize = 26.sp,
                            color = DeepPink
                        )
                        Text(
                            text = uiState.name,
                            fontFamily = FontFamily.Serif,
                            fontSize = 12.sp,
                            color = MediumPink
                        )
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = SoftPinkProfile
                ),
                expandedHeight = 64.dp
            )
        },
        containerColor = MaterialTheme.colorScheme.background
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .padding(20.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Spacer(modifier = Modifier.height(16.dp))

            ProfileHeader(
                name = uiState.name,
                bio = uiState.bio
            )

            Spacer(modifier = Modifier.height(16.dp))

            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(12.dp),
                colors = CardDefaults.cardColors(containerColor = CardPinkProfile),
                elevation = CardDefaults.cardElevation(0.dp)
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp, vertical = 12.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = if (isDarkMode) "🌙  Dark Mode" else "☀️  Light Mode",
                        fontFamily = FontFamily.Serif,
                        fontSize = 14.sp,
                        color = DeepPink
                    )
                    Switch(
                        checked = isDarkMode,
                        onCheckedChange = { onToggleDarkMode() },
                        colors = SwitchDefaults.colors(
                            checkedThumbColor = Color.White,
                            checkedTrackColor = MediumPink
                        )
                    )
                }
            }

            Spacer(modifier = Modifier.height(12.dp))

            ProfileInfoCard(
                email = uiState.email,
                phone = uiState.phone,
                location = uiState.location
            )

            Spacer(modifier = Modifier.height(12.dp))

            OutlinedButton(
                onClick = onEditClick,
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(10.dp),
                colors = ButtonDefaults.outlinedButtonColors(contentColor = DeepPink)
            ) {
                Text(
                    "Edit Profile",
                    fontFamily = FontFamily.Serif,
                    fontWeight = FontWeight.SemiBold
                )
            }

            Spacer(modifier = Modifier.weight(1f))

            Button(
                onClick = { },
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(10.dp),
                colors = ButtonDefaults.buttonColors(containerColor = MediumPink)
            ) {
                Text(
                    "Keluar",
                    fontFamily = FontFamily.Serif,
                    fontWeight = FontWeight.SemiBold
                )
            }
        }
    }
}

@Composable
fun DarkModeToggle(
    isDarkMode: Boolean,
    onToggle: () -> Unit
) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(
            text = if (isDarkMode) "🌙 Dark Mode" else "☀️ Light Mode",
            style = MaterialTheme.typography.bodyMedium
        )
        Switch(
            checked = isDarkMode,
            onCheckedChange = { onToggle() }
        )
    }
}

@Composable
fun EditProfileScreen(
    editName: String,
    editBio: String,
    onNameChange: (String) -> Unit,
    onBioChange: (String) -> Unit,
    onSave: () -> Unit,
    onCancel: () -> Unit
) {
    Scaffold(
        containerColor = Color(0xFFFFF0F5)
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .padding(20.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Spacer(modifier = Modifier.height(48.dp))
            Text(
                text = "Edit Profile",
                fontFamily = FontFamily.Serif,
                fontWeight = FontWeight.Bold,
                fontSize = 24.sp,
                color = DeepPink
            )
            Spacer(modifier = Modifier.height(32.dp))
            OutlinedTextField(
                value = editName,
                onValueChange = onNameChange,
                label = { Text("Nama", fontFamily = FontFamily.Serif) },
                modifier = Modifier.fillMaxWidth(),
                singleLine = true,
                shape = RoundedCornerShape(10.dp)
            )
            Spacer(modifier = Modifier.height(16.dp))
            OutlinedTextField(
                value = editBio,
                onValueChange = onBioChange,
                label = { Text("Bio", fontFamily = FontFamily.Serif) },
                modifier = Modifier.fillMaxWidth(),
                maxLines = 3,
                shape = RoundedCornerShape(10.dp)
            )
            Spacer(modifier = Modifier.height(32.dp))
            Button(
                onClick = onSave,
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(10.dp),
                colors = ButtonDefaults.buttonColors(containerColor = MediumPink)
            ) {
                Text(
                    "Simpan",
                    fontFamily = FontFamily.Serif,
                    fontWeight = FontWeight.SemiBold
                )
            }
            Spacer(modifier = Modifier.height(8.dp))
            OutlinedButton(
                onClick = onCancel,
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(10.dp),
                colors = ButtonDefaults.outlinedButtonColors(contentColor = DeepPink)
            ) {
                Text("Batal", fontFamily = FontFamily.Serif)
            }
        }
    }
}

@Composable
fun ProfileHeader(name: String, bio: String) {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Image(
            painter = painterResource(Res.drawable.memory),
            contentDescription = "Profile Photo",
            contentScale = ContentScale.Crop,
            modifier = Modifier
                .size(110.dp)
                .clip(CircleShape)
        )
        Spacer(modifier = Modifier.height(10.dp))
        Text(
            text = name,
            fontFamily = FontFamily.Serif,
            fontWeight = FontWeight.Bold,
            fontSize = 20.sp,
            color = DeepPink
        )
        Text(
            text = bio,
            fontFamily = FontFamily.Serif,
            fontSize = 13.sp,
            color = MediumPink
        )
    }
}

@Composable
fun ProfileInfoCard(email: String, phone: String, location: String) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(containerColor = CardPinkProfile),
        elevation = CardDefaults.cardElevation(0.dp)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            InfoItem("Email", email)
            HorizontalDivider(color = SoftPinkProfile, thickness = 0.5.dp)
            InfoItem("Phone", phone)
            HorizontalDivider(color = SoftPinkProfile, thickness = 0.5.dp)
            InfoItem("Location", location)
        }
    }
}

@Composable
fun InfoItem(label: String, value: String) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 10.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(
            text = label,
            fontFamily = FontFamily.Serif,
            fontWeight = FontWeight.SemiBold,
            fontSize = 13.sp,
            color = MediumPink
        )
        Text(
            text = value,
            fontFamily = FontFamily.Serif,
            fontSize = 13.sp,
            color = Color.DarkGray
        )
    }
}