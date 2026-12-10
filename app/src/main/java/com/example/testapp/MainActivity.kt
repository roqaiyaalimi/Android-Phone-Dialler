package com.example.testapp

import android.content.Intent
import android.content.pm.PackageManager
import android.net.Uri
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.testapp.ui.theme.TestAppTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            TestAppTheme {
                Scaffold(
                    modifier = Modifier.fillMaxSize(),
                    containerColor = Color(0xFFF3FAFD)
                ) { innerPadding ->
                    Greeting(
                        name = if (intent.action == Intent.ACTION_DIAL) {
                            intent.data?.schemeSpecificPart.orEmpty()
                        } else {
                            ""
                        },
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}

@Composable
fun Greeting(name: String, modifier: Modifier = Modifier) {
    var number by rememberSaveable { mutableStateOf(name) }
    val context = LocalContext.current
    val defenestration = number
//  this block requests phone call permission and makes the call only when permission is granted by clicking allow.
    val callPermissionLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.RequestPermission()
    ) { isGranted ->
        if (isGranted && defenestration.isNotBlank()) {
            val callIntent = Intent(
                Intent.ACTION_CALL,
                Uri.parse("tel:$defenestration")
            )
            context.startActivity(callIntent)
        }
    }
    // The Column puts the number display, keypad, and call buttons one below another.
    Column(
        modifier = modifier.fillMaxSize(),
        verticalArrangement = Arrangement.SpaceEvenly
    ) {
        HorizontalDivider(
            modifier = Modifier.padding(horizontal = 16.dp)
        )
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Spacer(modifier = Modifier.size(48.dp))
            Text(
                text = number,
                modifier = Modifier.weight(1f),
                textAlign = TextAlign.Start,
                fontSize = 28.sp,
                maxLines = 1
            )
            // The backspace button deletes the last character entered when the number is not empty.
            IconButton(
                onClick = {
                    if (number.isNotEmpty()) {
                        number = number.dropLast(1)
                    }
                }
            ) {
                Icon(
                    painterResource(id = R.drawable.backspace_outlined),
                    contentDescription = "Delete last digit"
                )
            }
        }
        HorizontalDivider(
            modifier = Modifier.padding(horizontal = 16.dp)
        )
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceEvenly
        ) {
            DialButton("1") { number += "1" }
            DialButton("2", "ABC") { number += "2" }
            DialButton("3", "DEF") { number += "3" }
        }
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceEvenly
        ) {
            DialButton("4", "GHI") { number += "4" }
            DialButton("5", "JKL") { number += "5" }
            DialButton("6", "MNO") { number += "6" }
        }
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceEvenly
        ) {
            DialButton("7", "PQRS") { number += "7" }
            DialButton("8", "TUV") { number += "8" }
            DialButton("9", "WXYZ") { number += "9" }
        }
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceEvenly
        ) {
            DialButton("*") { number += "*" }
            DialButton("0", "+") { number += "0" }
            DialButton("#") { number += "#" }
        }
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceEvenly,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Spacer(modifier = Modifier.size(48.dp))
// Before making a phone call, the app checks whether it has permission to make calls.
            Button(
                onClick = {
                    if (defenestration.isNotBlank()) {
                        if (
                            context.checkSelfPermission(android.Manifest.permission.CALL_PHONE) ==
                            PackageManager.PERMISSION_GRANTED
                        ) {
                            val callIntent = Intent(
                                Intent.ACTION_CALL,
                                Uri.parse("tel:$defenestration")
                            )
                            context.startActivity(callIntent)
                        } else {
                            callPermissionLauncher.launch(android.Manifest.permission.CALL_PHONE)
                        }
                    }
                },
                modifier = Modifier.size(width = 160.dp, height = 64.dp),
                shape = CircleShape,
                contentPadding = PaddingValues(0.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color(0xFF2E7D32)
                )
            ) {
                Icon(
                    painter = painterResource(id = R.drawable.call),
                    contentDescription = "Call"
                )
                Spacer(modifier = Modifier.size(8.dp))
                Text(
                    text = "Call",
                    fontSize = 24.sp
                )
            }

            Spacer(modifier = Modifier.size(48.dp))
        }
    }
}

@Composable
fun DialButton(symbol: String, smallLabel: String = "", onClick: () -> Unit) {
    Button(
        onClick = onClick,
        modifier = Modifier.size(64.dp),
        shape = CircleShape,
        contentPadding = PaddingValues(0.dp)
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = symbol,
                fontSize = 24.sp
            )
            if (symbol == "1") {
                Icon(
                    painter = painterResource(id = R.drawable.voicemail),
                    contentDescription = "Voicemail",
                    modifier = Modifier.size(16.dp)
                )
            } else {
                Text(
                    text = smallLabel,
                    fontSize = 12.sp
                )
            }

        }
    }
}


@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    TestAppTheme {
        Greeting("Android")
    }
}