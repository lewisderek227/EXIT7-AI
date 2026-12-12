
package com.exit7ai.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private val Black = Color(0xFF090909)
private val Panel = Color(0xFF191919)
private val Red = Color(0xFFE31B23)
private val White = Color(0xFFF7F7F7)
private val Muted = Color(0xFFB7B7B7)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme {
                Exit7Home()
            }
        }
    }
}

@Composable
private fun Exit7Home() {
    var photoPicked by remember { mutableStateOf(false) }
    var songPicked by remember { mutableStateOf(false) }
    var showInfo by remember { mutableStateOf(false) }

    val photoPicker = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.GetContent()
    ) { uri -> photoPicked = uri != null }

    val songPicker = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.GetContent()
    ) { uri -> songPicked = uri != null }

    Surface(modifier = Modifier.fillMaxSize(), color = Black) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 22.dp, vertical = 28.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                "EXIT 7 AI",
                color = Red,
                fontSize = 38.sp,
                fontWeight = FontWeight.Black,
                letterSpacing = 2.sp
            )

            Spacer(Modifier.height(5.dp))

            Text(
                "YOUR MUSIC. YOUR VIDEO. YOUR STYLE.",
                color = White,
                fontSize = 11.sp,
                fontWeight = FontWeight.Bold,
                letterSpacing = 1.2.sp,
                textAlign = TextAlign.Center
            )

            Spacer(Modifier.height(26.dp))

            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(Panel, RoundedCornerShape(22.dp))
                    .border(1.dp, Red.copy(alpha = 0.55f), RoundedCornerShape(22.dp))
                    .padding(20.dp)
            ) {
                Text(
                    "YOUR AI MUSIC STUDIO",
                    color = White,
                    fontSize = 19.sp,
                    fontWeight = FontWeight.ExtraBold
                )

                Spacer(Modifier.height(8.dp))

                Text(
                    "Start with a photo and your track. More video tools are coming.",
                    color = Muted,
                    fontSize = 14.sp
                )

                Spacer(Modifier.height(22.dp))

                SelectButton(
                    title = if (photoPicked) "PHOTO SELECTED ✓" else "CHOOSE YOUR PHOTO",
                    subtitle = if (photoPicked) "Tap to choose a different picture" else "Pick a picture from your phone",
                    onClick = { photoPicker.launch("image/*") }
                )

                Spacer(Modifier.height(14.dp))

                SelectButton(
                    title = if (songPicked) "MUSIC SELECTED ✓" else "CHOOSE YOUR RAP SONG",
                    subtitle = if (songPicked) "Tap to choose a different track" else "Pick an audio file from your phone",
                    onClick = { songPicker.launch("audio/*") }
                )

                Spacer(Modifier.height(20.dp))

                Button(
                    onClick = { showInfo = true },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(56.dp),
                    shape = RoundedCornerShape(14.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = Red,
                        contentColor = White
                    )
                ) {
                    Text(
                        "CREATE AI MUSIC VIDEO",
                        fontSize = 15.sp,
                        fontWeight = FontWeight.Black
                    )
                }

                if (showInfo) {
                    Spacer(Modifier.height(14.dp))
                    Text(
                        text = if (photoPicked && songPicked) {
                            "Great! Your photo and music are selected. The AI animation engine is not connected in this first preview yet."
                        } else {
                            "Choose a photo and a song first. The AI animation engine will be added in a later version."
                        },
                        color = White,
                        fontSize = 13.sp
                    )
                }
            }

            Spacer(Modifier.height(24.dp))

            Text(
                "COMING NEXT",
                color = Red,
                fontSize = 13.sp,
                fontWeight = FontWeight.ExtraBold,
                letterSpacing = 1.5.sp
            )

            Spacer(Modifier.height(10.dp))

            FeatureLine("01", "AI lip-sync and rap performance")
            FeatureLine("02", "Full-body movement and dancing")
            FeatureLine("03", "Cars, city scenes and music-video effects")

            Spacer(Modifier.height(24.dp))

            Text(
                "FREE-TO-USE PROJECT • NO COIN SYSTEM",
                color = Muted,
                fontSize = 10.sp,
                textAlign = TextAlign.Center
            )

            Spacer(Modifier.height(8.dp))

            Text(
                "Early preview — video generation is not active yet.",
                color = Muted,
                fontSize = 11.sp,
                textAlign = TextAlign.Center
            )
        }
    }
}

@Composable
private fun SelectButton(
    title: String,
    subtitle: String,
    onClick: () -> Unit
) {
    Button(
        onClick = onClick,
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(14.dp),
        colors = ButtonDefaults.buttonColors(
            containerColor = Color(0xFF292929),
            contentColor = White
        ),
        contentPadding = PaddingValues(horizontal = 16.dp, vertical = 15.dp)
    ) {
        Column(
            modifier = Modifier.fillMaxWidth(),
            horizontalAlignment = Alignment.Start
        ) {
            Text(title, color = White, fontWeight = FontWeight.ExtraBold, fontSize = 14.sp)
            Spacer(Modifier.height(4.dp))
            Text(subtitle, color = Muted, fontSize = 12.sp)
        }
    }
}

@Composable
private fun FeatureLine(number: String, label: String) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 6.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(number, color = Red, fontWeight = FontWeight.Black, fontSize = 13.sp)
        Spacer(Modifier.width(12.dp))
        Text(label, color = White, fontSize = 13.sp)
    }
}
