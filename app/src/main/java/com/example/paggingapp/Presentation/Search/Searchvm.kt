package com.example.paggingapp.Presentation.Search

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.paging.PagingData
import androidx.paging.cachedIn
import com.example.paggingapp.data.Repository.repo
import com.example.paggingapp.domain.model.Unsplashdto
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class Searchvm @Inject constructor(private  val rep: repo) : ViewModel(){
    val searchedImages= MutableStateFlow<PagingData<Unsplashdto>>(PagingData.empty())
    fun searchImage(query: String){
        viewModelScope.launch {
            rep.searchImages(query).cachedIn(viewModelScope).collect {
                searchedImages.value=it
            }
        }

    }

}