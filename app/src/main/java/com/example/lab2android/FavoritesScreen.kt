package com.example.lab2android

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun FavoritesScreen(viewModel: MainViewModel) {
    Scaffold(
        topBar = {
            TopAppBar(title = { Text("Улюблене") })
        }
    ) { innerPadding ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            items(viewModel.mixedList) { item ->
                when (item) {
                    is ListItem.HeaderItem -> HeaderCard(item.title)
                    is ListItem.ServiceItem -> ServiceCard(item.service)
                    is ListItem.StaffItem -> StaffCardVertical(item.staff)
                    is ListItem.StaffCarouselItem -> StaffCarousel(item.staffList)
                }
            }
        }
    }
}

@Composable
fun HeaderCard(title: String) {
    Text(
        text = title,
        style = MaterialTheme.typography.headlineSmall,
        fontWeight = FontWeight.Bold,
        modifier = Modifier.padding(vertical = 8.dp)
    )
}

@Composable
fun StaffCarousel(staffList: List<Staff>) {
    LazyRow(
        horizontalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        items(staffList) { staff ->
            StaffCardHorizontal(staff)
        }
    }
}

@Composable
fun StaffCardHorizontal(staff: Staff) {
    Card(
        modifier = Modifier.width(250.dp),
        elevation = CardDefaults.cardElevation(4.dp)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(
                text = staff.name,
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold
            )
            Text(
                text = "Спеціальність: ${staff.specialty}",
                style = MaterialTheme.typography.bodyMedium
            )
            Text(
                text = "Досвід: ${staff.experienceYears} років",
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.primary
            )
        }
    }
}

@Composable
fun StaffCardVertical(staff: Staff) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        elevation = CardDefaults.cardElevation(4.dp)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(
                text = staff.name,
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold
            )
            Text(
                text = "Спеціальність: ${staff.specialty}",
                style = MaterialTheme.typography.bodyMedium
            )
            Text(
                text = "Досвід: ${staff.experienceYears} років",
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.primary
            )
        }
    }
}

@Composable
fun ServiceCard(service: Service) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        elevation = CardDefaults.cardElevation(4.dp),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.secondaryContainer
        )
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(
                text = service.name,
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold
            )
            Text(
                text = "Тривалість: ${service.durationMinutes} хв",
                style = MaterialTheme.typography.bodyMedium
            )
            Text(
                text = "Ціна: ${service.price} грн",
                style = MaterialTheme.typography.bodySmall
            )
        }
    }
}
