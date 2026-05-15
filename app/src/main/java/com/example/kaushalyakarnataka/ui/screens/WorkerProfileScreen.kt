package com.example.kaushalyakarnataka.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.kaushalyakarnataka.model.Worker
import com.example.kaushalyakarnataka.model.Service
import com.example.kaushalyakarnataka.model.Review
import com.example.kaushalyakarnataka.ui.components.ServiceCard

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun WorkerProfileScreen(
    worker: Worker,
    services: List<Service>,
    reviews: List<Review>,
    canEdit: Boolean = false,
    onHireMeClick: () -> Unit,
    onBackClick: () -> Unit,
    onEditServiceClick: (Service) -> Unit
) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(worker.name) },
                navigationIcon = {
                    IconButton(onClick = onBackClick) {
                        Text("<") // Simple back button for now
                    }
                }
            )
        }
    ) { paddingValues ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .padding(16.dp)
        ) {
            item {
                Text(text = worker.category, style = MaterialTheme.typography.headlineSmall, color = MaterialTheme.colorScheme.primary)
                Text(text = "Rating: ${worker.rating} ⭐", style = MaterialTheme.typography.bodyLarge)
                Spacer(modifier = Modifier.height(8.dp))
                Text(text = worker.bio, style = MaterialTheme.typography.bodyMedium)
                Spacer(modifier = Modifier.height(16.dp))
                
                if (!canEdit) {
                    Button(
                        onClick = onHireMeClick,
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(12.dp)
                    ) {
                        Text("Hire Me (Request Call)")
                    }
                }
                
                Spacer(modifier = Modifier.height(24.dp))

                Text(text = "Previous Work Portfolio", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
                LazyRow(
                    modifier = Modifier.padding(vertical = 8.dp),
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    items(3) {
                        Card(
                            modifier = Modifier.size(140.dp),
                            shape = RoundedCornerShape(16.dp),
                            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.secondaryContainer)
                        ) {
                            Box(modifier = Modifier.fillMaxSize(), contentAlignment = androidx.compose.ui.Alignment.Center) {
                                Text("Work Photo", color = MaterialTheme.colorScheme.onSecondaryContainer)
                            }
                        }
                    }
                }
                Spacer(modifier = Modifier.height(16.dp))

                Text(
                    text = if (canEdit) "Your Services (Tap to Edit)" else "Services",
                    style = MaterialTheme.typography.titleLarge,
                    fontWeight = FontWeight.Bold
                )
            }

            items(services) { service ->
                ServiceCard(
                    service = service,
                    isEditable = canEdit,
                    onEditClick = { onEditServiceClick(service) }
                )
            }
            
            item {
                Spacer(modifier = Modifier.height(24.dp))
                Text(text = "Reviews", style = MaterialTheme.typography.titleLarge)
            }
            
            items(reviews) { review ->
                ReviewItem(review)
            }

            item {
                Spacer(modifier = Modifier.height(24.dp))
                Text(text = "Add a Review", style = MaterialTheme.typography.titleLarge)
                var newRating by remember { mutableIntStateOf(5) }
                Row {
                    repeat(5) { index ->
                        TextButton(onClick = { newRating = index + 1 }) {
                            Text(if (index < newRating) "★" else "☆", style = MaterialTheme.typography.headlineSmall)
                        }
                    }
                }
                Button(onClick = { 
                    // Logic to update average rating:
                    // newAvg = (oldAvg * count + newRating) / (count + 1)
                }) {
                    Text("Submit Review")
                }
            }
        }
    }
}

@Composable
fun ReviewItem(review: Review) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 4.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant)
    ) {
        Column(modifier = Modifier.padding(12.dp)) {
            Row(horizontalArrangement = Arrangement.SpaceBetween, modifier = Modifier.fillMaxWidth()) {
                Text(text = review.reviewerName, style = MaterialTheme.typography.titleSmall)
                Text(text = "${review.rating} ⭐")
            }
            Text(text = review.feedback, style = MaterialTheme.typography.bodyMedium)
        }
    }
}
