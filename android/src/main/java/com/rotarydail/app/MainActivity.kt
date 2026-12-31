package com.rotarydail.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private val DarkBrown = Color(0xFF21140F)
private val Copper = Color(0xFFB87333)
private val Bakelite = Color(0xFF100F0E)
private val Cream = Color(0xFFE8D5B5)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            RotaryDailScreen()
        }
    }
}

@Composable
fun RotaryDailScreen() {
    var phoneNumber by remember { mutableStateOf("") }

    MaterialTheme {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(DarkBrown)
                .padding(20.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.SpaceEvenly
        ) {
            Text(
                text = "ROTARY DAIL",
                color = Copper,
                fontSize = 27.sp,
                fontWeight = FontWeight.Bold,
                letterSpacing = 4.sp
            )

            Text(
                text = "ANTIQUE TELEPHONE",
                color = Cream,
                fontSize = 11.sp,
                letterSpacing = 3.sp
            )

            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(
                        Color(0xFF38251A),
                        RoundedCornerShape(12.dp)
                    )
                    .border(2.dp, Copper, RoundedCornerShape(12.dp))
                    .padding(18.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(
                    text = if (phoneNumber.isEmpty()) "ENTER NUMBER"
                    else phoneNumber,
                    color = Cream,
                    fontSize = 25.sp,
                    textAlign = TextAlign.Center
                )
            }

            Box(
                modifier = Modifier
                    .size(290.dp)
                    .background(Copper, CircleShape)
                    .padding(8.dp)
                    .background(Color(0xFF68452D), CircleShape)
                    .padding(12.dp)
                    .background(Bakelite, CircleShape),
                contentAlignment = Alignment.Center
            ) {
                Column(
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    Text(
                        text = "ROTARY DIAL",
                        color = Copper,
                        fontSize = 16.sp,
                        fontWeight = FontWeight.Bold
                    )

                    val digits = listOf(
                        listOf("1", "2", "3"),
                        listOf("4", "5", "6"),
                        listOf("7", "8", "9"),
                        listOf("*", "0", "#")
                    )

                    digits.forEach { line ->
                        Row(
                            horizontalArrangement = Arrangement.spacedBy(16.dp)
                        ) {
                            line.forEach { digit ->
                                Box(
                                    modifier = Modifier
                                        .size(48.dp)
                                        .background(Cream, CircleShape)
                                        .border(2.dp, Copper, CircleShape)
                                        .clickable {
                                            if (phoneNumber.length < 20) {
                                                phoneNumber += digit
                                            }
                                        },
                                    contentAlignment = Alignment.Center
                                ) {
                                    Text(
                                        text = digit,
                                        color = DarkBrown,
                                        fontSize = 19.sp,
                                        fontWeight = FontWeight.Bold
                                    )
                                }
                            }
                        }
                    }
                }
            }

            Row(
                horizontalArrangement = Arrangement.spacedBy(15.dp)
            ) {
                Button(
                    onClick = {
                        phoneNumber = phoneNumber.dropLast(1)
                    },
                    colors = ButtonDefaults.buttonColors(
                        containerColor = Color(0xFF68452D)
                    )
                ) {
                    Text("DELETE", color = Cream)
                }

                Button(
                    onClick = { phoneNumber = "" },
                    colors = ButtonDefaults.buttonColors(
                        containerColor = Color(0xFF68452D)
                    )
                ) {
                    Text("CLEAR", color = Cream)
                }
            }

            Button(
                onClick = { },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(58.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = Copper
                )
            ) {
                Text(
                    "CALL",
                    color = DarkBrown,
                    fontSize = 20.sp,
                    fontWeight = FontWeight.Bold
                )
            }

            Text(
                text = "CONTACTS       RECENTS       SETTINGS",
                color = Copper,
                fontSize = 11.sp
            )
        }
    }
}
