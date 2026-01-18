package com.example.ricknmorty.data.mappers

import com.example.ricknmorty.data.model.CharacterDTO
import com.example.ricknmorty.domain.model.Character
import com.example.ricknmorty.domain.model.Info
import com.example.ricknmorty.domain.model.Result

fun CharacterDTO.toDomain(): Character {
    return Character(
        info = this.info?.toDomain() ?: Info.empty(),
        results = this.results!!.map { it.toDomain() ?: Result.empty() }
    )
}