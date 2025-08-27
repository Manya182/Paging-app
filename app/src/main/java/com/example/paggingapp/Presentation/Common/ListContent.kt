package com.example.paggingapp.Presentation.Common

import android.content.Intent
import android.net.Uri
import android.util.Log
import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.RectangleShape
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.AnnotatedString
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.core.content.ContextCompat.startActivity
import androidx.paging.compose.LazyPagingItems
import coil.compose.AsyncImage

import coil.request.ImageRequest
import com.example.paggingapp.R
import com.example.paggingapp.domain.model.Unsplashdto

@Composable
fun ListContent(items: LazyPagingItems<Unsplashdto>){
    Log.d("Errorsp",items.loadState.toString())
    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(all = 12.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ){
        items(count = items.itemCount,
            key = {index->
                items[index]?.id?:index
            })
        {
           index->
            val itee=items[index]
            itee?.let {
                UnsplashItem(it)
            }

        }


    }
}
@Composable
fun UnsplashItem(unsplashImage: Unsplashdto){
    val context= LocalContext.current
    Box(modifier = Modifier.clickable{
        val browserIntent= Intent(
            Intent.ACTION_VIEW,
            Uri.parse("https://unsplash.com/@${unsplashImage.user.username}")
        )
        context.startActivity(browserIntent)

    }.height(300.dp)
        .fillMaxWidth(), contentAlignment = Alignment.BottomCenter
    )
    {
        AsyncImage(model= ImageRequest.Builder(context)
            .data(unsplashImage.urls.regular)
            .placeholder(R.drawable.img)
            .crossfade(durationMillis = 1000)
            .error(R.drawable.img)
            .build(),
            contentDescription = null,
            contentScale = ContentScale.Crop, modifier = Modifier.fillMaxSize())
        Surface (
            modifier = Modifier.height(40.dp)
                .fillMaxWidth()
                .alpha(0.5f)
            , color = Color.Black
        ){  }
        Row(modifier = Modifier.fillMaxWidth().height(40.dp).padding(horizontal = 6.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically) {
            Text(text = buildAnnotatedString { append("Photo by ")
                withStyle(SpanStyle(fontWeight = FontWeight.Bold)) {
                    append(unsplashImage.user.username)
                }
                append("on Unsplash")
            },
               color = Color.White,
                fontSize = 16.sp,
                overflow = TextOverflow.Ellipsis,
                maxLines = 1)

            LikeCounter(unsplashImage.likes.toString())
        }
    }
}

@Composable
fun LikeCounter(likes: String){
    Row(modifier = Modifier.width(50.dp).height(40.dp), verticalAlignment = Alignment.CenterVertically) {
        Icon(Icons.Default.Favorite, contentDescription = null, tint = Color.Red)
        Text(" "+likes, color = Color.White, fontWeight = FontWeight.Bold)
    }
}



