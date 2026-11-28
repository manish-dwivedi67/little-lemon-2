package com.example.littlelemon2

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.livedata.observeAsState
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.bumptech.glide.integration.compose.ExperimentalGlideComposeApi
import com.bumptech.glide.integration.compose.GlideImage
import com.example.littlelemon2.ui.theme.KarlaFontFamily

@Composable
fun Home(navController: NavController, database: AppDatabase) {

    val databaseMenuItems by database.menuDao().getAll().observeAsState(emptyList())

    var selectCategory by remember { mutableStateOf("") }
    var searchPhrase by remember { mutableStateOf("") }

    val categories = databaseMenuItems.map { it.category }.distinct()

    val menuItems = databaseMenuItems.filter { item ->
        val matchesCategory = if (selectCategory.isBlank()) {
            true
        } else {
            item.category.equals(selectCategory, ignoreCase = true)
        }

        val matchesSearch = if (searchPhrase.isBlank()) {
            true
        } else {
            item.title.contains(searchPhrase, ignoreCase = true)
        }

        matchesCategory && matchesSearch
    }

    Column(
        modifier = Modifier.fillMaxSize()
    ) {
        // Header
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp, vertical = 12.dp)
        ) {
            Image(
                painter = painterResource(R.drawable.logo),
                contentDescription = "Logo",
                modifier = Modifier
                    .align(Alignment.Center)
                    .height(40.dp),
                contentScale = ContentScale.Fit
            )

            Image(
                painter = painterResource(R.drawable.profile),
                contentDescription = "Profile Picture",
                modifier = Modifier
                    .align(Alignment.CenterEnd)
                    .size(40.dp)
                    .clip(CircleShape)
                    .clickable {
                        navController.navigate(Profile.route)
                    },
                contentScale = ContentScale.Crop
            )
        }

        // Hero Section
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .background(Color(0xFF495E57))
                .padding(16.dp)
        ) {
            Text(
                text = "Little Lemon",
                fontWeight = FontWeight.Bold,
                fontFamily = KarlaFontFamily,
                color = Color(0xFFF4CE14),
                fontSize = 26.sp
            )

            Text(
                text = "Chicago",
                fontWeight = FontWeight.SemiBold,
                fontFamily = KarlaFontFamily,
                color = Color(0xFFEDEFEE),
                fontSize = 22.sp
            )

            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 8.dp, bottom = 12.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "We are a family-owned Mediterranean restaurant, focused on traditional recipes served with a modern twist.",
                    fontWeight = FontWeight.Medium,
                    fontFamily = KarlaFontFamily,
                    color = Color(0xFFEDEFEE),
                    fontSize = 16.sp,
                    modifier = Modifier.weight(1f)
                )

                Image(
                    painter = painterResource(R.drawable.heroimage),
                    contentDescription = "Hero Image",
                    modifier = Modifier
                        .size(100.dp)
                        .clip(RoundedCornerShape(12.dp)),
                    contentScale = ContentScale.Crop
                )
            }

            TextField(
                placeholder = { Text("Enter Search Phrase") },
                value = searchPhrase,
                onValueChange = { searchPhrase = it },
                leadingIcon = { Icon(imageVector = Icons.Default.Search, contentDescription = "") },
                modifier = Modifier.fillMaxWidth()
            )
        }

        MenuBreakdown(
            categories = categories,
            selectCategory = selectCategory,
            onCategorySelected = { selectCategory = it }
        )

        HorizontalDivider(modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp))

        MenuItems(items = menuItems)
    }
}

@Composable
fun MenuBreakdown(
    categories: List<String>,
    selectCategory: String,
    onCategorySelected: (String) -> Unit
) {
    Column(modifier = Modifier.padding(16.dp)) {
        Text(
            text = "ORDER FOR DELIVERY!",
            fontWeight = FontWeight.ExtraBold,
            fontSize = 16.sp,
            color = Color.Black
        )
        LazyRow(
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            modifier = Modifier.padding(top = 8.dp)
        ) {
            items(categories) { category ->
                val isSelected = category.equals(selectCategory, ignoreCase = true)

                Button(
                    onClick = {
                        if (isSelected) {
                            onCategorySelected("")
                        } else {
                            onCategorySelected(category)
                        }
                    },
                    colors = ButtonDefaults.buttonColors(
                        containerColor = if (isSelected) Color(0xFF495E57) else Color(0xFFEDEFEE),
                        contentColor = if (isSelected) Color.White else Color.Black
                    ),
                    shape = RoundedCornerShape(16.dp)
                ) {
                    Text(
                        text = category.replaceFirstChar { it.uppercase() },
                        fontWeight = FontWeight.Bold
                    )
                }
            }
        }
    }
}

@Composable
fun MenuItems(items: List<MenuItemRoom>) {
    LazyColumn(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp)
    ) {
        items(items) { item ->
            SingleMenuItem(item = item)
            HorizontalDivider(modifier = Modifier.padding(vertical = 8.dp))
        }
    }
}

@OptIn(ExperimentalGlideComposeApi::class)
@Composable
fun SingleMenuItem(item: MenuItemRoom) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 8.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Column(modifier = Modifier.weight(1f)) {
            Text(
                text = item.title,
                fontWeight = FontWeight.Bold,
                fontSize = 18.sp
            )
            Text(
                text = item.description,
                fontWeight = FontWeight.Normal,
                fontSize = 14.sp,
                color = Color.Gray,
                modifier = Modifier.padding(vertical = 4.dp)
            )
            Text(
                text = "$${item.price}",
                fontWeight = FontWeight.Bold,
                fontSize = 16.sp
            )
        }
        Spacer(modifier = Modifier.width(8.dp))
        GlideImage(
            model = item.image,
            contentDescription = item.title,
            modifier = Modifier.size(80.dp),
            contentScale = ContentScale.Crop
        )
    }
}
