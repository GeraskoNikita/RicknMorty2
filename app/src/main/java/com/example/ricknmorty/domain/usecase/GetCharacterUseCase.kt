package com.example.ricknmorty.domain.usecase

import com.example.ricknmorty.domain.repository.CharacterRepository
import com.example.ricknmorty.domain.model.Character


class GetCharacterUseCase(
    private val repository: CharacterRepository
) {
    suspend operator fun invoke() : Character {
        return repository.getCharacters()
    }
}