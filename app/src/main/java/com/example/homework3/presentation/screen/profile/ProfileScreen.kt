package com.example.homework3.presentation.screen.profile

import android.content.Context
import android.net.Uri
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.DateRange
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.DatePicker
import androidx.compose.material3.DatePickerDialog
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.VerticalDivider
import androidx.compose.material3.rememberDatePickerState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Color.Companion.White
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.core.content.FileProvider
import androidx.hilt.navigation.compose.hiltViewModel
import coil.compose.AsyncImage
import com.example.homework3.R
import com.example.homework3.ui.theme.util.Radius
import com.example.homework3.ui.theme.util.Spacer
import com.example.homework3.ui.theme.TBCTheme
import com.example.homework3.ui.theme.util.Weight
import java.io.File

@Composable
fun ProfileScreen(
    viewModel: ProfileViewModel= hiltViewModel()
) {
    val state by viewModel.state.collectAsState()
    val context = LocalContext.current
    var pendingCameraUri: Uri? by remember { mutableStateOf(null) }
    val cameraLauncher =
        rememberLauncherForActivityResult(
            contract = ActivityResultContracts.TakePicture()
        ) { success ->
            if (success) {
                viewModel.onEvent(ProfileEvent.OnImageSelected(Uri.EMPTY))
            }
        }
    val cameraPermissionLauncher =
        rememberLauncherForActivityResult(
            contract = ActivityResultContracts.RequestPermission()
        ) { granted ->
            if (granted) {
                viewModel.onEvent(ProfileEvent.OnCameraPermissionGranted)
            }
        }
    val imagePickerLauncher =
        rememberLauncherForActivityResult(
            contract = ActivityResultContracts.GetContent()
        ) { uri ->
            uri?.let {
                viewModel.onEvent(ProfileEvent.OnImageSelected(it))
            }
        }
    LaunchedEffect(Unit) {
        viewModel.sideEffect.collect { effect ->
            when (effect) {
                ProfileSideEffect.OpenGallery -> {
                    imagePickerLauncher.launch("image/*")
                }
                ProfileSideEffect.OpenCamera -> {
                    val uri = createImageUri(context)
                    viewModel.onEvent(ProfileEvent.OnCameraUriPrepared(uri))
                    cameraLauncher.launch(uri)
                }

                ProfileSideEffect.RequestCameraPermission -> {
                    cameraPermissionLauncher.launch(android.Manifest.permission.CAMERA)
                }
            }
        }
    }
    ProfileContent(state,onEvent = viewModel::onEvent)
}
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ProfileContent(state: ProfileState, onEvent: (ProfileEvent) -> Unit){
    var showDatePicker by remember { mutableStateOf(false) }
    val datePickerState = rememberDatePickerState()

    Column(
        Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(
                top = Spacer.spacing24,
                start = Spacer.spacing16,
                end = Spacer.spacing16,
                bottom = Spacer.spacing24
            )
    ) {
        AsyncImage(
            model = state.profilePhotoUrl,
            modifier = Modifier
                .size(Spacer.spacing100)
                .clip(CircleShape)
                .align(Alignment.CenterHorizontally),
            contentDescription = null,
            contentScale = ContentScale.Crop,
            placeholder = painterResource(R.mipmap.user),
            error = painterResource(R.mipmap.user),
            fallback = painterResource(R.mipmap.user)

        )
        Spacer(modifier = Modifier.height(Spacer.spacing16))
        Row(
            Modifier
                .align(Alignment.CenterHorizontally)
                .clickable { onEvent(ProfileEvent.OnEditProfilePictureClick) }) {
            Text(
                text = stringResource(R.string.edit_profile_picture),
                style = MaterialTheme.typography.labelLarge,
                color = MaterialTheme.colorScheme.onSecondary
            )
        }
        Spacer(modifier = Modifier.height(Spacer.spacing32))
        Row {
            Text(
                stringResource(R.string.first_name),
                style = MaterialTheme.typography.bodyLarge,
                color = MaterialTheme.colorScheme.onBackground
            )
            Spacer(modifier = Modifier.width(Spacer.spacing32))
            BasicTextField(
                value = state.firstName,
                onValueChange = {onEvent(ProfileEvent.OnFirstNameChanged(it))},
                singleLine = true,
                textStyle = MaterialTheme.typography.bodyLarge.copy(
                    color = MaterialTheme.colorScheme.onBackground
                ),
                decorationBox = { innerTextField ->
                    Column {
                        Row(Modifier.fillMaxWidth()) {
                            Box(
                                modifier = Modifier.weight(Weight.weight1)
                            ) {
                                innerTextField()
                            }
                            Icon(
                                painter = painterResource(R.drawable.pencil_edit_button_svgrepo_com),
                                modifier = Modifier.size(
                                    Spacer.spacing16
                                ),
                                contentDescription = null,
                                tint = MaterialTheme.colorScheme.onSecondary
                            )
                        }
                        Spacer(modifier = Modifier.height(Spacer.spacing8))
                        HorizontalDivider(
                            thickness = Spacer.spacing1_2,
                            color = MaterialTheme.colorScheme.outline
                        )
                    }
                }
            )
        }
        Spacer(modifier = Modifier.height(Spacer.spacing32))
        Row {
            Text(
                stringResource(R.string.last_name),
                style = MaterialTheme.typography.bodyLarge,
                color = MaterialTheme.colorScheme.onBackground
            )
            Spacer(modifier = Modifier.width(Spacer.spacing32))
            BasicTextField(
                value = state.lastName,
                onValueChange = {onEvent(ProfileEvent.OnLastNameChanged(it))},
                singleLine = true,
                textStyle = MaterialTheme.typography.bodyLarge.copy(
                    color = MaterialTheme.colorScheme.onBackground
                ),
                decorationBox = { innerTextField ->
                    Column {
                        Row(Modifier.fillMaxWidth()) {
                            Box(
                                modifier = Modifier.weight(Weight.weight1)
                            ) {
                                innerTextField()
                            }
                            Icon(
                                painter = painterResource(R.drawable.pencil_edit_button_svgrepo_com),
                                modifier = Modifier.size(
                                    Spacer.spacing16
                                ),
                                contentDescription = null,
                                tint = MaterialTheme.colorScheme.onSecondary
                            )
                        }
                        Spacer(modifier = Modifier.height(Spacer.spacing8))
                        HorizontalDivider(
                            thickness = Spacer.spacing1_2,
                            color = MaterialTheme.colorScheme.outline
                        )
                    }
                }
            )
        }
        Spacer(modifier = Modifier.height(Spacer.spacing32))
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .border(
                    width = Spacer.spacing1_2,
                    color = MaterialTheme.colorScheme.outline,
                    shape = RoundedCornerShape(Spacer.spacing12)
                )
                .padding(vertical = Spacer.spacing8, horizontal = Spacer.spacing16),
            contentAlignment = Alignment.Center
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "Date of Birth",
                    style = MaterialTheme.typography.bodyLarge,
                    color = MaterialTheme.colorScheme.onBackground
                )

                Spacer(modifier = Modifier.weight(Weight.weight1))

                Text(
                    text = stringResource(R.string.date_format),
                    style = MaterialTheme.typography.bodyLarge,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )

                Spacer(modifier = Modifier.width(Spacer.spacing16))

                Icon(
                    imageVector = Icons.Default.DateRange,
                    contentDescription = null,
                    tint = MaterialTheme.colorScheme.onSurfaceVariant,
                    modifier = Modifier.clickable {
                        showDatePicker = true
                    }
                )
            }
        }
        if (showDatePicker) {
            DatePickerDialog(
                onDismissRequest = { showDatePicker = false },
                confirmButton = {
                    TextButton(
                        onClick = {
                            val selectedDateMillis = datePickerState.selectedDateMillis
                            showDatePicker = false
                        }
                    ) {
                        Text("OK")
                    }
                },
                dismissButton = {
                    TextButton(
                        onClick = { showDatePicker = false }
                    ) {
                        Text("Cancel")
                    }
                }
            ) {
                DatePicker(
                    state = datePickerState
                )
            }
        }

        Spacer(modifier = Modifier.height(Spacer.spacing32))
        Text(
            text = "Gender",
            style = MaterialTheme.typography.bodyLarge,
            color = MaterialTheme.colorScheme.onBackground
        )
        Spacer(modifier = Modifier.height(Spacer.spacing16))
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(Spacer.spacing48)
                .clip(Radius.radius12)
                .border(
                    width = Spacer.spacing1,
                    color = MaterialTheme.colorScheme.outline,
                    shape = Radius.radius12
                )
        ) {
            Row(
                modifier = Modifier.fillMaxSize()
            ) {
                GenderSegment(
                    text = "Male",
                    selected = true,
                    modifier = Modifier.weight(Weight.weight1)
                )

                VerticalDivider()

                GenderSegment(
                    text = "Female",
                    selected = false,
                    modifier = Modifier.weight(Weight.weight1)
                )
            }
        }
        Spacer(modifier = Modifier.height(Spacer.spacing32))
        Row {
            Text(
                stringResource(R.string.weight),
                style = MaterialTheme.typography.bodyLarge,
                color = MaterialTheme.colorScheme.onBackground
            )
            Spacer(modifier = Modifier.width(Spacer.spacing32))
            BasicTextField(
                value = "",
                onValueChange = {},
                singleLine = true,
                textStyle = MaterialTheme.typography.bodyLarge.copy(
                    color = MaterialTheme.colorScheme.onBackground
                ),
                decorationBox = { innerTextField ->
                    Column {
                        Row(Modifier.fillMaxWidth()) {
                            Box(
                                modifier = Modifier.weight(Weight.weight1)
                            ) {
                                innerTextField()
                            }
                            Icon(
                                painter = painterResource(R.drawable.pencil_edit_button_svgrepo_com),
                                modifier = Modifier.size(
                                    Spacer.spacing16
                                ),
                                contentDescription = null,
                                tint = MaterialTheme.colorScheme.onSecondary
                            )
                        }
                        Spacer(modifier = Modifier.height(Spacer.spacing8))
                        HorizontalDivider(
                            thickness = Spacer.spacing1_2,
                            color = MaterialTheme.colorScheme.outline
                        )
                    }
                }
            )
        }
        Spacer(modifier = Modifier.height(Spacer.spacing32))
        Row {
            Text(
                stringResource(R.string.height),
                style = MaterialTheme.typography.bodyLarge,
                color = MaterialTheme.colorScheme.onBackground
            )
            Spacer(modifier = Modifier.width(Spacer.spacing32))
            BasicTextField(
                value = "",
                onValueChange = {},
                singleLine = true,
                textStyle = MaterialTheme.typography.bodyLarge.copy(
                    color = MaterialTheme.colorScheme.onBackground
                ),
                decorationBox = { innerTextField ->
                    Column {
                        Row(Modifier.fillMaxWidth()) {
                            Box(
                                modifier = Modifier.weight(Weight.weight1)
                            ) {
                                innerTextField()
                            }
                            Icon(
                                painter = painterResource(R.drawable.pencil_edit_button_svgrepo_com),
                                modifier = Modifier.size(
                                    Spacer.spacing16
                                ),
                                contentDescription = null,
                                tint = MaterialTheme.colorScheme.onSecondary
                            )
                        }
                        Spacer(modifier = Modifier.height(Spacer.spacing8))
                        HorizontalDivider(
                            thickness = Spacer.spacing1_2,
                            color = MaterialTheme.colorScheme.outline
                        )
                    }
                }
            )
        }
        Spacer(modifier = Modifier.height(Spacer.spacing48))
        Button(
            onClick = {
            },
            modifier = Modifier
                .height(Spacer.spacing48)
                .fillMaxWidth(),
            shape = Radius.radius4,
            colors = ButtonDefaults.buttonColors(
                containerColor = MaterialTheme.colorScheme.primary
            )
        ) {
            Text(
                stringResource(R.string.save_changes),
                style=MaterialTheme.typography.bodyLarge,
                color = White
            )
        }
        Spacer(modifier = Modifier.height(Spacer.spacing16))
        Button(
            onClick = {
            },
            modifier = Modifier
                .height(Spacer.spacing48)
                .fillMaxWidth(),
            shape = Radius.radius4,
            colors = ButtonDefaults.buttonColors(
                containerColor = MaterialTheme.colorScheme.primary
            )
        ) {
            Text(
                stringResource(R.string.delete_account),
                style=MaterialTheme.typography.bodyLarge,
                color = White
            )
        }
        Spacer(modifier = Modifier.height(Spacer.spacing16))
        Button(
            onClick = {
            },
            modifier = Modifier
                .height(Spacer.spacing48)
                .fillMaxWidth(),
            shape = Radius.radius4,
            colors = ButtonDefaults.buttonColors(
                containerColor = Color.Black
            )
        ) {
            Text(
                stringResource(R.string.log_out),
                style=MaterialTheme.typography.bodyLarge,
                color = White
            )
        }
    }
    if (state.showImagePickerDialog) {
        ImagePickerBottomSheet(
            onGalleryClick = {
                onEvent(ProfileEvent.OnGallerySelected)
            },
            onCameraClick = {
                onEvent(ProfileEvent.OnCameraSelected)
            },
            onDismiss = {
                onEvent(ProfileEvent.OnDialogDismiss)
            }
        )
    }

}
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ImagePickerBottomSheet(
    onGalleryClick: () -> Unit,
    onCameraClick: () -> Unit,
    onDismiss: () -> Unit
) {
    androidx.compose.material3.ModalBottomSheet(
        onDismissRequest = onDismiss
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = Spacer.spacing16)
        ) {

            BottomSheetItem(
                text = "Choose from gallery",
                onClick = onGalleryClick
            )

            BottomSheetItem(
                text = "Take photo",
                onClick = onCameraClick
            )

            BottomSheetItem(
                text = "Cancel",
                onClick = onDismiss
            )
            Spacer(modifier = Modifier.height(Spacer.spacing8))
        }
    }
}
@Composable
fun BottomSheetItem(
    text: String,
    onClick: () -> Unit
) {
    Text(
        text = text,
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = onClick)
            .padding(
                vertical = Spacer.spacing16,
                horizontal = Spacer.spacing24
            ),
        style = MaterialTheme.typography.bodyLarge
    )
}
fun createImageUri(context: Context): Uri {
    val file = File(
        context.cacheDir,
        "camera_${System.currentTimeMillis()}.jpg"
    )
    return FileProvider.getUriForFile(
        context,
        "${context.packageName}.fileprovider",
        file
    )
}

@Composable
fun GenderSegment(
    text: String,
    selected: Boolean,
    modifier: Modifier = Modifier,
) {
    Box(
        modifier = modifier
            .fillMaxSize()
            .background(
                color = if (selected)
                    MaterialTheme.colorScheme.primary
                else
                    MaterialTheme.colorScheme.surface
            ),
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = text,
            style = MaterialTheme.typography.bodyLarge,
            color = if (selected)
                MaterialTheme.colorScheme.onPrimary
            else
                MaterialTheme.colorScheme.onBackground
        )
    }
}


@Preview
@Composable
fun ProfileScreenPreview() {
    TBCTheme {
        ProfileContent(ProfileState(), { })
    }
}