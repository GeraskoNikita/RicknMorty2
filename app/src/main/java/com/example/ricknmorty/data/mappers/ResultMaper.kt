package com.example.ricknmorty.data.mappers

import androidx.compose.ui.geometry.Rect
import com.example.ricknmorty.data.model.LocationDTO
import com.example.ricknmorty.data.model.OriginDTO
import com.example.ricknmorty.data.model.ResultDTO
import com.example.ricknmorty.domain.model.Location
import com.example.ricknmorty.domain.model.Origin
import com.example.ricknmorty.domain.model.Result


fun ResultDTO.toDomain(): Result {
    return Result(
        created = this.created ?: "",
        episode = this.episode ?: emptyList(),
        gender = this.gender ?: "",
        id = this.id ?: -1,
        image = this.image ?: "",
        location = this.location?.toDomain() ?: Location.empty(),
        name = this.name ?: "",
        origin = this.origin?.toDomain() ?: Origin.empty(),
        species = this.species ?: "",
        status = this.status ?: "",
        type = this.type ?: "",
        url = this.url ?: ""

    )
}

