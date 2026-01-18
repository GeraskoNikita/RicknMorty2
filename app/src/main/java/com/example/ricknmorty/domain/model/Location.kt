package com.example.ricknmorty.domain.model


data class Location(
    val name: String,
    val url: String
){
    companion object{
        fun empty() = Location(
            name = " ",
            url = " "
        )


    }
}