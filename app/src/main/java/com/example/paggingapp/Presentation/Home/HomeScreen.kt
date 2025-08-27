package com.example.paggingapp.Presentation.Home

import android.util.Log
import androidx.compose.foundation.gestures.Orientation
import androidx.compose.foundation.gestures.rememberScrollableState
import androidx.compose.foundation.gestures.scrollable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ProgressIndicatorDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavHostController
import androidx.paging.LoadState
import androidx.paging.compose.collectAsLazyPagingItems
import com.example.paggingapp.Presentation.Common.ListContent

@Composable
fun HomeScreen(navcontroller: NavHostController){
    Log.d("Manyaaa","m chl rahah hu")
    val vm= hiltViewModel<HomeVm>()
    var datt=vm.dat.collectAsLazyPagingItems()
    Log.d("Manyaaa",datt.itemCount.toString())
    Column(Modifier.fillMaxSize(), verticalArrangement = Arrangement.Center) {
        when(datt.loadState){
            is LoadState.Loading->
            {

                CircularProgressIndicator(color = Color.Black, strokeWidth = 8.dp)
            }
            is LoadState.Error->{
                Text("Unknown error")
            }
            else -> {
                Scaffold(topBar = { HomeTopbar(navcontroller) }){
                        innerPadding->
                    Column(Modifier.padding(innerPadding)) {
                        ListContent(datt)

                    }
                }
            }
        }

    }



}