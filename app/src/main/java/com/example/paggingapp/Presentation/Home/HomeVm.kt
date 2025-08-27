package com.example.paggingapp.Presentation.Home

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.paggingapp.data.Repository.repo
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class HomeVm @Inject constructor(private val repository: repo): ViewModel() {

   val dat=repository.getAllImages()



}