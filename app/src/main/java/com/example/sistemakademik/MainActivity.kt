package com.example.sistemakademik

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            NavigationApp()
        }
    }
}

@Composable
fun NavigationApp() {

    var selectedMenu by remember {
        mutableStateOf("Home")
    }

    Scaffold(

        bottomBar = {

            NavigationBar {

                NavigationBarItem(
                    selected = selectedMenu == "Home",
                    onClick = { selectedMenu = "Home" },
                    icon = {
                        Icon(Icons.Default.Home, contentDescription = "Home")
                    },
                    label = {
                        Text("Home")
                    }
                )

                NavigationBarItem(
                    selected = selectedMenu == "KRS",
                    onClick = { selectedMenu = "KRS" },
                    icon = {
                        Icon(Icons.Default.List, contentDescription = "KRS")
                    },
                    label = {
                        Text("KRS")
                    }
                )

                NavigationBarItem(
                    selected = selectedMenu == "KHS",
                    onClick = { selectedMenu = "KHS" },
                    icon = {
                        Icon(Icons.Default.Star, contentDescription = "KHS")
                    },
                    label = {
                        Text("KHS")
                    }
                )

                NavigationBarItem(
                    selected = selectedMenu == "Transkrip",
                    onClick = { selectedMenu = "Transkrip" },
                    icon = {
                        Icon(Icons.Default.Info, contentDescription = "Transkrip")
                    },
                    label = {
                        Text("Transkrip")
                    }
                )

                NavigationBarItem(
                    selected = selectedMenu == "Profil",
                    onClick = { selectedMenu = "Profil" },
                    icon = {
                        Icon(Icons.Default.Person, contentDescription = "Profil")
                    },
                    label = {
                        Text("Profil")
                    }
                )
            }
        }

    ) { paddingValues ->

        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues),
            contentAlignment = Alignment.Center
        ) {

            when (selectedMenu) {

                "Home" -> HomeScreen()

                "KRS" -> MenuScreen(
                    "Halaman KRS",
                    Color(0xFFBBDEFB)
                )

                "KHS" -> MenuScreen(
                    "Halaman KHS",
                    Color(0xFFC8E6C9)
                )

                "Transkrip" -> MenuScreen(
                    "Halaman Transkrip",
                    Color(0xFFFFE0B2)
                )

                "Profil" -> ProfileScreen()
            }
        }
    }
}

@Composable
fun HomeScreen() {

    Column(
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        Text(
            text = "Selamat Datang",
            fontSize = 30.sp,
            fontWeight = FontWeight.Bold
        )

        Spacer(modifier = Modifier.height(10.dp))

        Text(
            text = "Aplikasi Akademik Mahasiswa",
            fontSize = 18.sp
        )
    }
}

@Composable
fun MenuScreen(
    title: String,
    color: Color
) {

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(color),
        contentAlignment = Alignment.Center
    ) {

        Text(
            text = title,
            fontSize = 28.sp,
            fontWeight = FontWeight.Bold
        )
    }
}

@Composable
fun ProfileScreen() {

    Column(
        modifier = Modifier.fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {

        Image(
            painter = painterResource(id = R.drawable.profile),
            contentDescription = "Profile",
            modifier = Modifier
                .size(180.dp)
                .clip(CircleShape),
            contentScale = ContentScale.Crop
        )

        Spacer(modifier = Modifier.height(16.dp))

        Text(
            text = "Enggal Nur Muktafiz",
            fontSize = 28.sp,
            fontWeight = FontWeight.Bold
        )

        Spacer(modifier = Modifier.height(8.dp))

        Text(
            text = "D3 Sistem Informasi",
            fontSize = 20.sp
        )
    }
}