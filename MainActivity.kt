package com.tetracab.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private val Ink = Color(0xFF111111)
private val Gold = Color(0xFFD6AD55)

data class Ride(
    val passenger: String, val phone: String, val pickup: String,
    val destination: String, val note: String, var driver: String = "Not assigned",
    var status: String = "New booking"
)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { TetraApp() }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TetraApp() {
    var tab by remember { mutableStateOf("Book a ride") }
    var name by remember { mutableStateOf("") }
    var phone by remember { mutableStateOf("") }
    var pickup by remember { mutableStateOf("") }
    var destination by remember { mutableStateOf("") }
    var note by remember { mutableStateOf("") }
    var message by remember { mutableStateOf("") }
    val rides = remember { mutableStateListOf<Ride>() }
    val drivers = listOf("Driver 1", "Driver 2", "Driver 3")
    var selectedRide by remember { mutableIntStateOf(-1) }

    MaterialTheme(
        colorScheme = lightColorScheme(primary = Ink, secondary = Gold, background = Color(0xFFF6F6F6))
    ) {
        Scaffold(
            topBar = {
                TopAppBar(
                    title = {
                        Column {
                            Text("TETRA CAB", fontWeight = FontWeight.Black, letterSpacing = 2.sp)
                            Text("YOUR JOURNEY, OUR PRIORITY", fontSize = 10.sp, color = Color.Gray)
                        }
                    },
                    colors = TopAppBarDefaults.topAppBarColors(containerColor = Color.White)
                )
            },
            bottomBar = {
                NavigationBar(containerColor = Color.White) {
                    listOf("Book a ride", "Admin", "Driver").forEach { item ->
                        NavigationBarItem(
                            selected = tab == item, onClick = { tab = item },
                            icon = { Text(if (item == "Book a ride") "🚕" else if (item == "Admin") "⚙" else "🚗") },
                            label = { Text(item) }
                        )
                    }
                }
            }
        ) { padding ->
            Column(
                Modifier.padding(padding).fillMaxSize().verticalScroll(rememberScrollState()).padding(18.dp),
                verticalArrangement = Arrangement.spacedBy(14.dp)
            ) {
                when (tab) {
                    "Book a ride" -> {
                        Text("Where would you like to go?", style = MaterialTheme.typography.headlineSmall, fontWeight = FontWeight.Bold)
                        Text("Request a pickup in Ekpoma. TETRA will confirm your driver.")
                        OutlinedTextField(name, { name = it }, label = { Text("Passenger full name") }, modifier = Modifier.fillMaxWidth())
                        OutlinedTextField(phone, { phone = it }, label = { Text("Phone number") }, keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Phone), modifier = Modifier.fillMaxWidth())
                        OutlinedTextField(pickup, { pickup = it }, label = { Text("Pickup location") }, modifier = Modifier.fillMaxWidth())
                        OutlinedTextField(destination, { destination = it }, label = { Text("Destination") }, modifier = Modifier.fillMaxWidth())
                        OutlinedTextField(note, { note = it }, label = { Text("Extra details (optional)") }, modifier = Modifier.fillMaxWidth())
                        Button(
                            onClick = {
                                if (name.isBlank() || phone.isBlank() || pickup.isBlank() || destination.isBlank()) {
                                    message = "Please complete your name, phone, pickup and destination."
                                } else {
                                    rides.add(Ride(name.trim(), phone.trim(), pickup.trim(), destination.trim(), note.trim()))
                                    message = "Booking request saved on this device. Contact TETRA to confirm."
                                    name = ""; phone = ""; pickup = ""; destination = ""; note = ""
                                }
                            },
                            modifier = Modifier.fillMaxWidth().height(52.dp),
                            colors = ButtonDefaults.buttonColors(containerColor = Ink)
                        ) { Text("REQUEST A RIDE", color = Color.White, fontWeight = FontWeight.Bold) }
                        if (message.isNotBlank()) Text(message, color = Ink)
                        InfoCard("Need help?", "Call or WhatsApp TETRA CAB SERVICE: 070 32 07 38 42")
                    }
                    "Admin" -> {
                        Text("Booking control", style = MaterialTheme.typography.headlineSmall, fontWeight = FontWeight.Bold)
                        Text("Demo admin view. New requests appear below on this device.")
                        Text("Total requests: ${rides.size}", fontWeight = FontWeight.Bold)
                        if (rides.isEmpty()) InfoCard("No bookings yet", "Passenger requests submitted in the booking tab will appear here.")
                        rides.forEachIndexed { index, ride ->
                            Card(colors = CardDefaults.cardColors(containerColor = Color.White), shape = RoundedCornerShape(16.dp)) {
                                Column(Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(7.dp)) {
                                    Text(ride.passenger, fontWeight = FontWeight.Bold)
                                    Text("Phone: ${ride.phone}")
                                    Text("Pickup: ${ride.pickup}")
                                    Text("Destination: ${ride.destination}")
                                    if (ride.note.isNotBlank()) Text("Note: ${ride.note}")
                                    Text("Status: ${ride.status}  •  Driver: ${ride.driver}")
                                    var expanded by remember { mutableStateOf(false) }
                                    Box {
                                        OutlinedButton(onClick = { selectedRide = index; expanded = true }) { Text("Assign driver") }
                                        DropdownMenu(expanded = expanded, onDismissRequest = { expanded = false }) {
                                            drivers.forEach { driver ->
                                                DropdownMenuItem(text = { Text(driver) }, onClick = {
                                                    rides[index] = ride.copy(driver = driver, status = "Assigned")
                                                    expanded = false
                                                })
                                            }
                                        }
                                    }
                                    OutlinedButton(onClick = { rides[index] = ride.copy(status = "Completed") }) { Text("Mark completed") }
                                }
                            }
                        }
                    }
                    else -> {
                        Text("Driver workspace", style = MaterialTheme.typography.headlineSmall, fontWeight = FontWeight.Bold)
                        InfoCard("Assigned trips", "This prototype shows the admin assignment flow only. A secure driver login and live trip updates will be connected in the production version.")
                        rides.filter { it.driver != "Not assigned" }.forEach { ride ->
                            InfoCard("${ride.pickup} → ${ride.destination}", "${ride.passenger} • ${ride.phone} • ${ride.status}")
                        }
                    }
                }
                Text("TETRA CAB SERVICE • Ekpoma, Edo State", color = Color.Gray, fontSize = 12.sp)
            }
        }
    }
}

@Composable
fun InfoCard(title: String, body: String) {
    Card(colors = CardDefaults.cardColors(containerColor = Color.White), shape = RoundedCornerShape(16.dp)) {
        Column(Modifier.fillMaxWidth().padding(16.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
            Text(title, fontWeight = FontWeight.Bold)
            Text(body, color = Color.DarkGray)
        }
    }
}
