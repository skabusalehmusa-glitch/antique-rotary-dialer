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
private val Panel = Color(0xFF38251A)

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
    var selectedTab by remember { mutableStateOf("DIAL") }

    MaterialTheme {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(DarkBrown)
                .padding(horizontal = 20.dp, vertical = 14.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.SpaceBetween
        ) {
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Text(
                    "ROTARY DAIL",
                    color = Copper,
                    fontSize = 27.sp,
                    fontWeight = FontWeight.Bold,
                    letterSpacing = 4.sp
                )
                Text(
                    "ANTIQUE TELEPHONE",
                    color = Cream,
                    fontSize = 10.sp,
                    letterSpacing = 3.sp
                )
            }

            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(Panel, RoundedCornerShape(10.dp))
                    .border(2.dp, Copper, RoundedCornerShape(10.dp))
                    .padding(14.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(
                    "NUMBER PLATE",
                    color = Copper,
                    fontSize = 10.sp,
                    letterSpacing = 3.sp
                )
                Spacer(Modifier.height(8.dp))
                Text(
                    phoneNumber.ifEmpty { "— — — — — — — —" },
                    color = Cream,
                    fontSize = 25.sp,
                    textAlign = TextAlign.Center
                )
            }

            Box(
                modifier = Modifier
                    .size(290.dp)
                    .background(Copper, CircleShape)
                    .padding(7.dp)
                    .background(Color(0xFF68452D), CircleShape)
                    .padding(10.dp)
                    .background(Bakelite, CircleShape)
                    .border(2.dp, Copper, CircleShape),
                contentAlignment = Alignment.Center
            ) {
                Column(
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    Text(
                        "ROTARY DIAL",
                        color = Copper,
                        fontSize = 15.sp,
                        fontWeight = FontWeight.Bold,
                        letterSpacing = 2.sp
                    )

                    val digits = listOf(
                        listOf("1", "2", "3"),
                        listOf("4", "5", "6"),
                        listOf("7", "8", "9"),
                        listOf("*", "0", "#")
                    )

                    digits.forEach { line ->
                        Row(
                            horizontalArrangement = Arrangement.spacedBy(13.dp)
                        ) {
                            line.forEach { digit ->
                                Box(
                                    modifier = Modifier
                                        .size(48.dp)
                                        .background(Cream, CircleShape)
                                        .border(3.dp, Copper, CircleShape)
                                        .clickable {
                                            if (phoneNumber.length < 20) {
                                                phoneNumber += digit
                                            }
                                        },
                                    contentAlignment = Alignment.Center
                                ) {
                                    Text(
                                        digit,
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
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                OutlinedButton(
                    onClick = {
                        phoneNumber = phoneNumber.dropLast(1)
                    }
                ) {
                    Text("DELETE", color = Cream)
                }

                OutlinedButton(
                    onClick = { phoneNumber = "" }
                ) {
                    Text("CLEAR", color = Cream)
                }
            }

            Button(
                onClick = { },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(56.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = Copper
                ),
                shape = RoundedCornerShape(30.dp)
            ) {
                Text(
                    "☎   CALL",
                    color = DarkBrown,
                    fontSize = 21.sp,
                    fontWeight = FontWeight.Bold
                )
            }

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceEvenly
            ) {
                listOf("DIAL", "CONTACTS", "RECENTS", "SETTINGS")
                    .forEach { tab ->
                        Text(
                            tab,
                            color = if (selectedTab == tab) Copper else Cream,
                            fontSize = 10.sp,
                            fontWeight = FontWeight.Bold,
                            modifier = Modifier.clickable {
                                selectedTab = tab
                            }.padding(5.dp)
                        )
                    }
            }
        }
    }
}
