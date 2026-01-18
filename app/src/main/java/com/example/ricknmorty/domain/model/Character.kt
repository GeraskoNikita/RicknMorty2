package com.example.ricknmorty.domain.model




data class Character(

    val info: Info,

    val results: List<Result>
) {
    companion object {
        fun empty(): Character {
            return Character(
                info = Info.empty(),
                results = emptyList()
            )
        }
    }
}