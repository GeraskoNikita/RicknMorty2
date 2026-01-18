package com.example.ricknmorty.domain.repository

import com.example.ricknmorty.domain.model.Character

interface CharacterRepository {

   suspend fun getCharacters(): Character
}