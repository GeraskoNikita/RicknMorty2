package com.example.ricknmorty.data.model


import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class CharacterDTO(
    @SerialName("info")
    val info: InfoDTO?,
    @SerialName("results")
    val results: List<ResultDTO>?
)