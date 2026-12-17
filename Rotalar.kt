package com.hayriyenisaozkan.kitapligimcompose

import kotlinx.serialization.Serializable

@Serializable
object ListeRota

@Serializable
data class DetayRota(
    val kitapId: Int
)

@Serializable
object EkleRota
