package com.example.ricknmorty.data.mappers

import androidx.compose.ui.platform.LocalAutofill
import com.example.ricknmorty.data.model.LocationDTO
import com.example.ricknmorty.domain.model.Location

fun LocationDTO.toDomain(): Location{
    return Location(
        name = this.name ?: " ",
        url = this.url ?: " "


    )

}