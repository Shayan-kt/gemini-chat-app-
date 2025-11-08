package com.example.roomapp.ui.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Replay
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextDirection
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.navigation.NavController
import com.example.roomapp.R
import com.example.roomapp.navigation.ChatScreenModel
import com.example.roomapp.navigation.SplashScreenModel
import com.example.roomapp.ui.theme.FontFarsi
import com.example.roomapp.ui.theme.SplashBackground
import com.example.roomapp.viewModel.SplashScreenViewModel

@Composable
fun SplashScreen(
    navController: NavController,
    viewModel: SplashScreenViewModel = hiltViewModel()
) {

    val isNetworkConnected = viewModel.isConnected.collectAsState()
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(SplashBackground),
        contentAlignment = Alignment.Center
    ) {
        Column {
            Image(
                painter = painterResource(R.drawable.splash),
                contentDescription = "ECHO",
                modifier = Modifier
                    .width(150.dp)
                    .height(80.dp)
            )
            Text(
                text = "تقدیم به عشق زندگیم نرگسم",
                fontSize = 16.sp,
                modifier = Modifier.padding(vertical = 10.dp),
                fontFamily = FontFarsi,
                color = Color.White
            )
        }
        Box(
            modifier = Modifier.fillMaxSize(),
            contentAlignment = Alignment.BottomCenter
        ) {
            Row(
                Modifier
                    .fillMaxWidth()
                    .padding(bottom = 50.dp),
                horizontalArrangement = Arrangement.Center,
                verticalAlignment = Alignment.CenterVertically
            ) {
                if (isNetworkConnected.value == false){
                    IconButton(
                        onClick = {
                            viewModel.setText()
                        }
                    ) {
                        Icon(
                            imageVector = Icons.Default.Replay,
                            contentDescription = "replay",
                            modifier = Modifier.size(24.dp),
                            tint = Color.White
                        )
                    }
                }else{
                    IconButton(onClick = {}) { }
                }
                Text(
                    text = viewModel.text.value,
                    fontSize = 16.sp,
                    color = Color.White,
                    textAlign = TextAlign.Center,
                    style = TextStyle(textDirection = TextDirection.Rtl),
                    fontFamily = FontFamily(Font(R.font.persian))
                )
            }
        }
        when (viewModel.text.value) {
            "اینترنت شما وصل است" -> {
                navController.navigate(ChatScreenModel) {
                    popUpTo<SplashScreenModel> {
                        inclusive = true
                    }
                }
            }
        }

    }
}