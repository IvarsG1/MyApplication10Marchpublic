package com.example.myapplication10march

import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MaterialTheme {
                FitnessApp()
            }
        }
    }
}

@Composable
fun FitnessApp() {
    val navController = rememberNavController()
    NavHost(navController = navController, startDestination = "main") {
        composable("main") { MainScreen(navController) }
        composable("second") { SecondScreen(navController) }
        composable("third") { ExerciseScreen(navController, "Yoga", "Hello, yoga exercisers!", "Thank You for choosing our online yoga exercising") }
        composable("fourth") { ExerciseScreen(navController, "Martial Arts", "Hello, martial arts exercisers!", "Thank You for choosing our online martial arts exercising") }
        composable("fifth") { ExerciseScreen(navController, "Rehabilitation", "Hello, rehabilitation exercisers!", "Thank You for choosing our online rehabilitation exercising") }
        composable("sixth") { CoachesScreen(navController) }
    }
}

@Composable
fun MainScreen(navController: NavHostController) {
    var email by remember { mutableStateOf("") }
    var showOffersButton by remember { mutableStateOf(false) }
    val context = LocalContext.current

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text("Online fitness", fontSize = 24.sp, fontWeight = FontWeight.Bold)
        Spacer(modifier = Modifier.height(8.dp))
        Text("Description of Online Fitness offers")
        Spacer(modifier = Modifier.height(24.dp))

        OutlinedTextField(
            value = email,
            onValueChange = { email = it },
            label = { Text("Enter your e-mail") },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(16.dp))

        Button(onClick = {
            if (email.isNotEmpty()) {
                showOffersButton = true
            } else {
                Toast.makeText(context, "Please enter your e-mail first", Toast.LENGTH_SHORT).show()
                showOffersButton = false
            }
        }) {
            Text("Submit")
        }

        if (showOffersButton) {
            Spacer(modifier = Modifier.height(8.dp))
            Button(onClick = {
                if (email.isNotEmpty()) {
                    navController.navigate("second")
                } else {
                    Toast.makeText(context, "E-mail is required to see offers", Toast.LENGTH_SHORT).show()
                }
            }) {
                Text("To our offers")
            }
        }
    }
}

@Composable
fun SecondScreen(navController: NavHostController) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Spacer(modifier = Modifier.height(16.dp))
        Text("Our offer MENU", fontSize = 28.sp, fontWeight = FontWeight.Bold)
        Spacer(modifier = Modifier.height(48.dp))

        MenuRow("Yoga exercising", "Go to yoga") { navController.navigate("third") }
        Spacer(modifier = Modifier.height(32.dp))
        MenuRow("Martial sports", "Go to martial arts") { navController.navigate("fourth") }
        Spacer(modifier = Modifier.height(32.dp))
        MenuRow("Rehabilitation exercising", "Go to rehabilitation") { navController.navigate("fifth") }
        Spacer(modifier = Modifier.height(32.dp))
        MenuRow("For fitness coaches", "Please, visit coaches page") { navController.navigate("sixth") }

        Spacer(modifier = Modifier.weight(1f))
        Button(onClick = { navController.popBackStack("main", false) }) {
            Text("Return to starting page")
        }
    }
}

@Composable
fun MenuRow(label: String, buttonText: String, onClick: () -> Unit) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Text(label, fontSize = 18.sp, modifier = Modifier.weight(1f))
        Button(onClick = onClick) {
            Text(buttonText)
        }
    }
}

@Composable
fun ExerciseScreen(navController: NavHostController, title: String, welcome: String, thankYou: String) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(welcome, fontSize = 26.sp, fontWeight = FontWeight.Bold, textAlign = TextAlign.Center)
        Spacer(modifier = Modifier.height(40.dp))
        Text(thankYou, fontSize = 18.sp, textAlign = TextAlign.Center)
        Spacer(modifier = Modifier.height(32.dp))
        Button(onClick = { /* Preorder logic */ }) {
            Text("Push here to preorder Your exercising time")
        }
        Spacer(modifier = Modifier.weight(1f))
        Button(onClick = { navController.popBackStack() }) {
            Text("Back to Menu")
        }
    }
}

@Composable
fun CoachesScreen(navController: NavHostController) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text("Dear fitness coaches!", fontSize = 26.sp, fontWeight = FontWeight.Bold, textAlign = TextAlign.Center)
        Spacer(modifier = Modifier.height(40.dp))
        Text(
            "Please, send us by e-mail your certificate for coaching and other requisits. We will certainly contact You! Thanks!",
            fontSize = 18.sp,
            textAlign = TextAlign.Center
        )
        Spacer(modifier = Modifier.weight(1f))
        Button(onClick = { navController.popBackStack() }) {
            Text("Return to our offer MENU")
        }
    }
}