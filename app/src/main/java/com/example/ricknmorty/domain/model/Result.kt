package com.example.ricknmorty.domain.model


import com.example.ricknmorty.data.model.LocationDTO
import com.example.ricknmorty.data.model.OriginDTO

data class Result(
    val created: String,
    val episode: List<String>,
    val gender: String,
    val id: Int,
    val image: String,
    val location: Location,
    val name: String,
    val origin: Origin,
    val species: String,
    val status: String,
    val type: String,
    val url: String

) {
    companion object {
        fun empty(): Result {
            return Result(
                created = " ",
                episode = emptyList(),
                gender = "",
                id = -1,
                image = " ",
                location = Location.empty(),
                name = " ",
                origin = Origin.empty(),
                species = " ",
                status = " ",
                type = " ",
                url = " "
            )
        }

    }
}