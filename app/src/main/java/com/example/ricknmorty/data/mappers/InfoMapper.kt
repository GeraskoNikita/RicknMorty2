package com.example.ricknmorty.data.mappers

import com.example.ricknmorty.data.model.InfoDTO as InfoDTO
import com.example.ricknmorty.domain.model.Info


fun InfoDTO.toDomain(): Info {
    return Info(
        count = this.count ?: -1 ,
        next = this.next ?: "",
        pages = this.pages ?: -1,
        prev = this.prev ?: ""
    )
}