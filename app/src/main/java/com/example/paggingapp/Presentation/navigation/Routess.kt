package com.example.paggingapp.Presentation.navigation

import kotlinx.serialization.Serializable

@Serializable
sealed class Routess {
    @Serializable
    object Home: Routess()
    @Serializable
    object Search: Routess()
}