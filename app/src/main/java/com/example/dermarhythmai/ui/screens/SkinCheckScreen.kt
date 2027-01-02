package com.example.dermarhythmai.ui.screens

import android.Manifest
import android.content.pm.PackageManager
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.PickVisualMediaRequest
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawingPadding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.CameraAlt
import androidx.compose.material.icons.rounded.LightMode
import androidx.compose.material.icons.rounded.PhotoLibrary
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.core.content.ContextCompat
import com.example.dermarhythmai.ui.components.DermaRhythmTopBar
import com.example.dermarhythmai.ui.components.FaceScanGuideFrame
import com.example.dermarhythmai.ui.components.LavenderSurfaceCard
import com.example.dermarhythmai.ui.components.LocalPhotoImage
import com.example.dermarhythmai.ui.components.PrimaryLavenderButton
import com.example.dermarhythmai.ui.components.SoftSecondaryButton
import com.example.dermarhythmai.ui.theme.DarkPurple
import com.example.dermarhythmai.ui.theme.ErrorPlum
import com.example.dermarhythmai.ui.theme.LavenderCard
import com.example.dermarhythmai.ui.theme.LavenderMist
import com.example.dermarhythmai.ui.theme.MutedPurple
import com.example.dermarhythmai.ui.theme.PrimaryPurple
import com.example.dermarhythmai.ui.theme.SoftLavender
import com.example.dermarhythmai.util.LocalImageStorage

/**
 * Screen 13 — Start Skin Check Screen with Camera, Gallery, permission check, and preview.
 */
@Composable
fun SkinCheckScreen(
    existingPhotoPath: String?,
    onBackClick: () -> Unit,
    onPhotoCaptured: (String) -> Unit,
    onProceedToResult: () -> Unit
) {
    val context = LocalContext.current
    var previewPath by remember(existingPhotoPath) { mutableStateOf(existingPhotoPath) }
    var permissionMessage by remember { mutableStateOf<String?>(null) }

    val cameraLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.TakePicturePreview()
    ) { bitmap ->
        if (bitmap != null) {
            val saved = LocalImageStorage.saveBitmap(context, bitmap, prefix = "skin_check")
            if (saved != null) {
                previewPath = saved
                onPhotoCaptured(saved)
            }
        }
    }

    val cameraPermissionLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.RequestPermission()
    ) { granted ->
        if (granted) {
            permissionMessage = null
            cameraLauncher.launch(null)
        } else {
            permissionMessage = "Camera permission is needed to take a face photo. You can also choose from gallery."
        }
    }

    val galleryLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.PickVisualMedia()
    ) { uri ->
        if (uri != null) {
            val saved = LocalImageStorage.copyUriToInternal(context, uri, prefix = "skin_gallery")
            if (saved != null) {
                previewPath = saved
                permissionMessage = null
                onPhotoCaptured(saved)
            }
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(SoftLavender)
            .safeDrawingPadding()
            .verticalScroll(rememberScrollState())
            .padding(horizontal = 24.dp, vertical = 12.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        DermaRhythmTopBar(
            title = "Start Skin Check",
            subtitle = "Take or select a clear face photo",
            onBackClick = onBackClick
        )

        Spacer(modifier = Modifier.height(14.dp))

        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(280.dp)
                .clip(RoundedCornerShape(30.dp))
                .background(LavenderCard),
            contentAlignment = Alignment.Center
        ) {
            if (previewPath != null) {
                LocalPhotoImage(
                    photoPath = previewPath,
                    contentDescription = "Selected skin check photo",
                    modifier = Modifier.fillMaxSize()
                ) {
                    FaceScanGuideFrame(modifier = Modifier.size(210.dp))
                }
            } else {
                FaceScanGuideFrame(modifier = Modifier.size(220.dp))
            }
        }

        Spacer(modifier = Modifier.height(18.dp))

        LavenderSurfaceCard(containerColor = LavenderMist) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(Icons.Rounded.LightMode, contentDescription = null, tint = PrimaryPurple)
                Spacer(modifier = Modifier.width(10.dp))
                Text(
                    text = "Photo Tips",
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.SemiBold,
                    color = DarkPurple
                )
            }
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = "• Use consistent, soft natural lighting\n• Face the camera directly with a relaxed expression\n• Avoid beauty filters so comparisons stay clear",
                style = MaterialTheme.typography.bodyMedium,
                color = MutedPurple
            )
        }

        if (permissionMessage != null) {
            Spacer(modifier = Modifier.height(10.dp))
            Text(
                text = permissionMessage.orEmpty(),
                style = MaterialTheme.typography.labelMedium,
                color = ErrorPlum
            )
        }

        Spacer(modifier = Modifier.height(18.dp))

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            PrimaryLavenderButton(
                text = "Open Camera",
                onClick = {
                    val granted = ContextCompat.checkSelfPermission(
                        context, Manifest.permission.CAMERA
                    ) == PackageManager.PERMISSION_GRANTED
                    if (granted) {
                        cameraLauncher.launch(null)
                    } else {
                        cameraPermissionLauncher.launch(Manifest.permission.CAMERA)
                    }
                },
                modifier = Modifier.weight(1f)
            )
            SoftSecondaryButton(
                text = "Gallery",
                onClick = {
                    galleryLauncher.launch(
                        PickVisualMediaRequest(ActivityResultContracts.PickVisualMedia.ImageOnly)
                    )
                },
                modifier = Modifier.weight(1f)
            )
        }

        Spacer(modifier = Modifier.height(12.dp))

        if (previewPath != null) {
            PrimaryLavenderButton(
                text = "View Analysis Result",
                onClick = onProceedToResult
            )
        } else {
            SoftSecondaryButton(
                text = "Preview Sample Analysis",
                onClick = onProceedToResult
            )
        }

        Spacer(modifier = Modifier.height(12.dp))
    }
}
