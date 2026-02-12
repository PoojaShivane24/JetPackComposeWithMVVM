package com.example.jetpackmvvm.screens

import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.paint
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import com.example.jetpackmvvm.R
import com.example.jetpackmvvm.viewmodels.TweetsyViewModel

@Composable
fun CategoryScreen(onClick : (category : String) -> Unit) {

    val categoryViewModel : TweetsyViewModel = hiltViewModel()
    val category = categoryViewModel.category.collectAsState()

    LazyVerticalGrid (
        columns = GridCells.Fixed(2),
        contentPadding = PaddingValues(8.dp),
        verticalArrangement = Arrangement.SpaceAround) {
           items(category.value.distinct()) {
               CategoryItem(it, onClick)
           }
        }
}

@Composable
fun CategoryItem(category : String, onClick : (category : String) -> Unit) {
    Box(modifier = Modifier.padding(4.dp)
        .clickable{
            onClick(category)
        }
        .size(160.dp)
        .clip(RoundedCornerShape(8.dp))
        .paint(
            painterResource(R.drawable.bg),
            contentScale = ContentScale.Crop
        )
        .border(1.dp, Color(0XFFEEEEEE)),
        contentAlignment = Alignment.BottomCenter) {
        Text(text = category,
            fontSize = 18.sp,
            color = Color.White,
            modifier = Modifier.padding(0.dp, 20.dp),
            style = MaterialTheme.typography.bodyMedium)
    }
}