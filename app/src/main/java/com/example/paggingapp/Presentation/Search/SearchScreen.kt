import android.util.Log
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SearchBar
import androidx.compose.material3.SearchBarDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavController
import androidx.paging.LoadState
import androidx.paging.compose.collectAsLazyPagingItems
import com.example.paggingapp.Presentation.Common.ListContent
import com.example.paggingapp.Presentation.Search.Searchvm

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SearchScreen(navController: NavController){
    var text by remember { mutableStateOf("") }
    var active by remember { mutableStateOf(false) } // Represents if the search bar is active/expanded
    val searchvm = hiltViewModel<Searchvm>()
    val searchedImages = searchvm.searchedImages.collectAsLazyPagingItems()
    Log.d("howudoin",searchedImages.itemCount.toString())
Column(Modifier.fillMaxSize(), verticalArrangement = Arrangement.Center) {
    when(searchedImages.loadState){
        is LoadState.Loading->
        {
            CircularProgressIndicator(color = Color.Black, strokeWidth = 8.dp)
        }
        else -> {Scaffold(
            topBar = {
                SearchBar(
                    query = text,
                    onQueryChange = { text = it },
                    onSearch = {
                        searchvm.searchImage(it)
                        active = false // Collapse the search bar on search
                    },
                    active = active,
                    onActiveChange = { active = it },
                    placeholder = { Text("Search Images") },
                    leadingIcon = { Icon(Icons.Default.Search, contentDescription = "Search Icon") },
                    modifier = Modifier.fillMaxWidth().padding(horizontal = 4.dp, vertical = 8.dp)
                ) {
                    // Here, you could show recent search suggestions if you want.
                    // For now, this is empty.
                }
            }
        ) { innerPadding ->
            Column(
                modifier = Modifier
                    .padding(innerPadding)
                    .fillMaxSize()
            ) {
                ListContent(searchedImages)
            }
        }
        }}
    }


}