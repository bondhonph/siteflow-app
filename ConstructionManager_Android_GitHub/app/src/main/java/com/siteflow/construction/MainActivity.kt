package com.siteflow.construction

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.siteflow.construction.ui.ConstructionViewModel

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme(
                colorScheme = lightColorScheme(
                    primary = Color(0xFF1E3A5F),
                    secondary = Color(0xFFD97706),
                    background = Color(0xFFF8FAFC),
                    surface = Color.White
                )
            ) {
                SiteFlowApp()
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SiteFlowApp(vm: ConstructionViewModel = viewModel()) {
    var tab by remember { mutableStateOf("home") }
    val projects by vm.projects.collectAsState()
    val stock by vm.stock.collectAsState()
    val deliveries by vm.deliveries.collectAsState()
    val subcontractors by vm.subcontractors.collectAsState()
    val finance by vm.finance.collectAsState()
    val meetings by vm.meetings.collectAsState()
    val locations by vm.locations.collectAsState()
    val users by vm.users.collectAsState()

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("SiteFlow", fontWeight = FontWeight.SemiBold) }
            )
        },
        bottomBar = {
            NavigationBar {
                NavigationBarItem(selected = tab == "home", onClick = { tab = "home" }, icon = { Icon(Icons.Default.Home, null) }, label = { Text("Home") })
                NavigationBarItem(selected = tab == "projects", onClick = { tab = "projects" }, icon = { Icon(Icons.Default.Business, null) }, label = { Text("Projects") })
                NavigationBarItem(selected = tab == "stock", onClick = { tab = "stock" }, icon = { Icon(Icons.Default.Inventory2, null) }, label = { Text("Stock") })
                NavigationBarItem(selected = tab == "delivery", onClick = { tab = "delivery" }, icon = { Icon(Icons.Default.LocalShipping, null) }, label = { Text("Delivery") })
                NavigationBarItem(selected = tab == "more", onClick = { tab = "more" }, icon = { Icon(Icons.Default.Menu, null) }, label = { Text("More") })
            }
        }
    ) { padding ->
        LazyColumn(
            modifier = Modifier.fillMaxSize().padding(padding).padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            when (tab) {
                "home" -> {
                    item {
                        Row(horizontalArrangement = Arrangement.spacedBy(12.dp), modifier = Modifier.fillMaxWidth()) {
                            StatCard("Projects", "${projects.size}", Modifier.weight(1f))
                            StatCard("Low Stock", "${stock.count { it.status != "In Stock" }}", Modifier.weight(1f))
                        }
                    }
                    item {
                        Row(horizontalArrangement = Arrangement.spacedBy(12.dp), modifier = Modifier.fillMaxWidth()) {
                            StatCard("Pending Delivery", "${deliveries.count { it.status == "Pending" }}", Modifier.weight(1f))
                            StatCard("Net P/L", "৳${finance.sumOf { it.profitLoss }.toInt()}", Modifier.weight(1f))
                        }
                    }
                    item { Text("Quick Modules", style = MaterialTheme.typography.titleSmall, color = Color.Gray) }
                    item {
                        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            AssistChip(onClick = { tab = "subcontractors" }, label = { Text("Subcontractors (${subcontractors.size})") })
                            AssistChip(onClick = { tab = "finance" }, label = { Text("Finance (${finance.size})") })
                        }
                    }
                    item {
                        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            AssistChip(onClick = { tab = "meetings" }, label = { Text("Meetings (${meetings.size})") })
                            AssistChip(onClick = { tab = "location" }, label = { Text("Location (${locations.size})") })
                            AssistChip(onClick = { tab = "users" }, label = { Text("Users (${users.size})") })
                        }
                    }
                }
                "projects" -> items(projects) { p ->
                    ElevatedCard(modifier = Modifier.fillMaxWidth()) {
                        Column(Modifier.padding(16.dp)) {
                            Text("${p.id} · ${p.siteName}", fontWeight = FontWeight.SemiBold)
                            Text("${p.location} · ${p.workType}", style = MaterialTheme.typography.bodySmall, color = Color.Gray)
                            Text("Staff: ${p.staffAssigned}", style = MaterialTheme.typography.bodySmall)
                        }
                    }
                }
                "stock" -> items(stock) { s ->
                    ElevatedCard(modifier = Modifier.fillMaxWidth()) {
                        Row(Modifier.padding(16.dp).fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
                            Column {
                                Text("${s.name} (${s.id})", fontWeight = FontWeight.SemiBold)
                                Text("${s.site} · ${s.status}", style = MaterialTheme.typography.bodySmall, color = Color.Gray)
                            }
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                TextButton(onClick = { vm.adjustStock(s, -10) }) { Text("-10") }
                                Text("${s.quantity}", fontWeight = FontWeight.Bold)
                                TextButton(onClick = { vm.adjustStock(s, 10) }) { Text("+10") }
                            }
                        }
                    }
                }
                "delivery" -> items(deliveries) { d ->
                    ElevatedCard(modifier = Modifier.fillMaxWidth()) {
                        Row(Modifier.padding(16.dp).fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
                            Column {
                                Text("${d.vehicleNo} · ${d.supplier}", fontWeight = FontWeight.SemiBold)
                                Text("Driver: ${d.driverName} · ${d.projectId}", style = MaterialTheme.typography.bodySmall, color = Color.Gray)
                            }
                            TextButton(onClick = { vm.toggleDelivery(d) }) { Text(d.status) }
                        }
                    }
                }
                "subcontractors" -> items(subcontractors) { sc ->
                    ElevatedCard(modifier = Modifier.fillMaxWidth()) {
                        Column(Modifier.padding(16.dp)) {
                            Text(sc.name, fontWeight = FontWeight.SemiBold)
                            Text("${sc.work} · ${sc.projectId} · ৳${sc.payment.toInt()}", style = MaterialTheme.typography.bodySmall)
                            Text("Mobile: ${sc.mobile}", style = MaterialTheme.typography.bodySmall, color = Color.Gray)
                        }
                    }
                }
                "finance" -> items(finance) { f ->
                    ElevatedCard(modifier = Modifier.fillMaxWidth()) {
                        Column(Modifier.padding(16.dp)) {
                            Text("Staff: ${f.staffId} · ${f.notes}", fontWeight = FontWeight.SemiBold)
                            Text("Cash: ৳${f.cashInHand.toInt()} · P/L: ৳${f.profitLoss.toInt()}", style = MaterialTheme.typography.bodySmall)
                        }
                    }
                }
                "meetings" -> items(meetings) { m ->
                    ElevatedCard(modifier = Modifier.fillMaxWidth()) {
                        Column(Modifier.padding(16.dp)) {
                            Text(m.title, fontWeight = FontWeight.SemiBold)
                            Text("${m.date} · ${m.projectId}", style = MaterialTheme.typography.bodySmall, color = Color.Gray)
                            Text(m.notes, style = MaterialTheme.typography.bodySmall)
                        }
                    }
                }
                "location" -> items(locations) { l ->
                    ElevatedCard(modifier = Modifier.fillMaxWidth()) {
                        Column(Modifier.padding(16.dp)) {
                            Text("Staff: ${l.staffId}", fontWeight = FontWeight.SemiBold)
                            Text("Lat: ${l.lat}, Lng: ${l.lng}", style = MaterialTheme.typography.bodySmall)
                            Text(l.timestamp, style = MaterialTheme.typography.bodySmall, color = Color.Gray)
                        }
                    }
                }
                "users" -> items(users) { u ->
                    ElevatedCard(modifier = Modifier.fillMaxWidth()) {
                        Column(Modifier.padding(16.dp)) {
                            Text("${u.name} (${u.role})", fontWeight = FontWeight.SemiBold)
                            Text("${u.email} · ${u.id}", style = MaterialTheme.typography.bodySmall, color = Color.Gray)
                        }
                    }
                }
                else -> {
                    item {
                        Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                            listOf("subcontractors" to "Subcontractors", "finance" to "Finance", "meetings" to "Meetings", "location" to "Location Logs", "users" to "Users & Roles").forEach { (k, label) ->
                                OutlinedButton(onClick = { tab = k }, modifier = Modifier.fillMaxWidth()) { Text(label) }
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun StatCard(label: String, value: String, modifier: Modifier = Modifier) {
    ElevatedCard(modifier = modifier) {
        Column(Modifier.padding(16.dp)) {
            Text(label, style = MaterialTheme.typography.labelMedium, color = Color.Gray)
            Spacer(Modifier.height(4.dp))
            Text(value, style = MaterialTheme.typography.headlineSmall, fontWeight = FontWeight.Bold)
        }
    }
}
