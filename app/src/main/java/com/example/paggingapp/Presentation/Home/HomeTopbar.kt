package com.example.paggingapp.Presentation.Home

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.material3.TopAppBarScrollBehavior
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import androidx.navigation.NavHostController
import androidx.navigation.NavOptions
import androidx.navigation.compose.rememberNavController
import com.example.paggingapp.Presentation.navigation.Routess

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeTopbar(navController: NavHostController){
    TopAppBar(
        title = { Text("Unsplash", color = Color.Black, fontSize = 20.sp) },
        modifier = Modifier.fillMaxWidth().height(80.dp)
        , actions = { Icon(Icons.Default.Search, contentDescription = null, modifier = Modifier.clickable{
            navController.navigate(Routess.Search){

            }
        }) },

        colors = TopAppBarDefaults.topAppBarColors(Color.LightGray),



    )
}
@Preview(showSystemUi = true)
@Composable
fun  prev(){
    HomeTopbar(rememberNavController())
}