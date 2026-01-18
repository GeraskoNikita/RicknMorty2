package com.example.ricknmorty.data.mappers

import com.example.ricknmorty.data.model.OriginDTO
import com.example.ricknmorty.domain.model.Origin


fun OriginDTO.toDomain(): Origin {
    return Origin(
        name = this.name ?: " ",
        url = this.url ?: " "
    )
}