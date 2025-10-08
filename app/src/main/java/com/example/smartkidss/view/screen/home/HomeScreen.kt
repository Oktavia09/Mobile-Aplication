package com.example.smartkidss.view.screen.home

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.smartkidss.R
import kotlinx.coroutines.delay

@Composable
fun HomeScreen(navController: NavController) {
    var visible by remember { mutableStateOf(false) }

    // animasi muncul setelah 300ms
    LaunchedEffect(Unit) {
        delay(300)
        visible = true
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFE3F2FD))
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        // 🔹 Logo
        Image(
            painter = painterResource(id = R.drawable.logosmartkids),
            contentDescription = "Logo App",
            modifier = Modifier
                .size(120.dp)
                .clip(CircleShape)
        )

        Spacer(modifier = Modifier.height(24.dp))

        Text(
            "Halo Anak Hebat! 🎉",
            style = MaterialTheme.typography.headlineMedium,
            color = Color(0xFF0D47A1)
        )

        Spacer(modifier = Modifier.height(32.dp))

        // 🔹 Card Menu (vertikal + animasi masuk)
        AnimatedVisibility(
            visible = visible,
            enter = fadeIn(animationSpec = tween(800)),
            exit = fadeOut()
        ) {
            Column(
                modifier = Modifier.fillMaxWidth(),
                verticalArrangement = Arrangement.spacedBy(16.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                FeatureCard("Membaca", Icons.Filled.Home, Color(0xFF4CAF50))
                FeatureCard("Menulis", Icons.Filled.Edit, Color(0xFFFF9800))
                FeatureCard("Progress", Icons.Filled.Star, Color(0xFF2196F3))
            }
        }

        Spacer(modifier = Modifier.height(32.dp))

        // 🔹 Logout
        Button(
            onClick = { navController.popBackStack() },
            colors = ButtonDefaults.buttonColors(
                containerColor = Color.Red,
                contentColor = Color.White
            )
        ) {
            Text("Logout")
        }
    }
}

@Composable
fun FeatureCard(title: String, icon: ImageVector, color: Color) {
    var pressed by remember { mutableStateOf(false) }
    val scale by animateFloatAsState(
        targetValue = if (pressed) 0.95f else 1f, // efek tekan
        animationSpec = tween(150),
        label = "scaleAnim"
    )

    Card(
        modifier = Modifier
            .fillMaxWidth(0.8f)
            .height(120.dp)
            .scale(scale)
            .clickable(
                onClick = { /* TODO: navigasi ke screen sesuai */ }
            ),
        colors = CardDefaults.cardColors(containerColor = color),
        elevation = CardDefaults.cardElevation(8.dp),
        shape = RoundedCornerShape(20.dp),
        onClick = { pressed = !pressed } // biar ada efek klik
    ) {
        Column(
            modifier = Modifier.fillMaxSize(),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Icon(
                imageVector = icon,
                contentDescription = title,
                tint = Color.White,
                modifier = Modifier.size(40.dp)
            )
            Spacer(modifier = Modifier.height(8.dp))
            Text(title, color = Color.White, style = MaterialTheme.typography.titleMedium)
        }
    }
}
