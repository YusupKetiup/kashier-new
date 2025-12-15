package org.chevalierlabsas.kashier.home.presentation

import androidx.compose.foundation.layout.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import org.chevalierlabsas.kashier.home.domain.Item
import org.chevalierlabsas.kashier.home.presentation.components.ItemCard
import org.chevalierlabsas.kashier.home.presentation.components.SectionDivider

@Composable
fun HomeScreen() {
    var expanded by remember { mutableStateOf(true) }

    val item = Item(
        id = 1,
        userId = 1,
        name = "Telur 0.5 KG",
        price = 12000.0
    )

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        SectionDivider(
            title = "Semua barang",
            expanded = expanded,
            onToggle = { expanded = !expanded }
        )

        if (expanded) {
            Spacer(modifier = Modifier.height(8.dp))

            ItemCard(
                item = item,
                onAddClick = { /* TODO */ },
                onEditClick = { /* TODO */ }
            )
        }
    }
}