package com.example.ricknmorty.data.repository

import com.example.ricknmorty.data.mappers.toDomain
import com.example.ricknmorty.domain.model.Character
import com.example.ricknmorty.domain.repository.CharacterRepository
import  com.example.ricknmorty.data.datasource.RickAndMortyAPI


class CharacterRepositoryImpl(private val apiService: RickAndMortyAPI) : CharacterRepository {
    override suspend fun getCharacters(): Character {
        return apiService.getAllCharacters().toDomain()
    }

}