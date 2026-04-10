package com.example.numberslistapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    NumbersListScreen()
                }
            }
        }
    }
}


@Composable
fun NumbersListScreen() {
    val numbers = listOf(
        NumberItem(R.drawable.number_one, "One", "واحد"),
        NumberItem(R.drawable.number_two, "Two", "اثنان"),
        NumberItem(R.drawable.number_three, "Three", "ثلاثة"),
        NumberItem(R.drawable.number_four, "Four", "أربعة"),
        NumberItem(R.drawable.number_five, "Five", "خمسة"),
        NumberItem(R.drawable.number_six, "Six", "ستة"),
        NumberItem(R.drawable.number_seven, "Seven", "سبعة"),
        NumberItem(R.drawable.number_eight, "Eight", "ثمانية"),
        NumberItem(R.drawable.number_nine, "Nine", "تسعة"),
        NumberItem(R.drawable.number_ten, "Ten", "عشرة")
    )

    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        items(numbers) { item ->
            NumberRowItem(item = item)
        }
    }
}

@Composable
fun NumberRowItem(item: NumberItem) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(12.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
    ) {
        Row(
            modifier = Modifier
                .padding(12.dp)
                .fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Image(
                painter = painterResource(id = item.imageRes),
                contentDescription = null,
                modifier = Modifier
                    .size(80.dp)
                    .clip(RoundedCornerShape(8.dp)),
                contentScale = ContentScale.Crop
            )

            Spacer(modifier = Modifier.width(20.dp))

            Column {
                Text(
                    text = item.englishName,
                    style = MaterialTheme.typography.titleLarge
                )
                Text(
                    text = item.arabicName,
                    style = MaterialTheme.typography.bodyLarge,
                    color = Color.Gray
                )
            }
        }
    }
}