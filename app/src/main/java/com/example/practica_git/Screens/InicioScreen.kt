package com.example.practica_git.Screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.sp

@Preview()
@Composable
fun Cuba(){
    Column(modifier = Modifier.fillMaxSize()) {
        repeat(5) { index ->
            Row(modifier = Modifier.weight(1f)) {
                Box(
                    modifier = Modifier
                        .weight(1f)
                        .fillMaxHeight()
                        .background(Color.Red),
                    contentAlignment = Alignment.Center
                ) {
                    if (index == 2) {
                        Text(
                            text = "★",
                            fontSize = 32.sp,
                            color = Color.White
                        )
                    }
                }
                Box(
                    modifier = Modifier
                        .weight(3f)
                        .fillMaxHeight()
                            .background(if(index % 2 ==0) Color(0xFF002A8F) else Color.White)
                )
            }
        }
    }
}