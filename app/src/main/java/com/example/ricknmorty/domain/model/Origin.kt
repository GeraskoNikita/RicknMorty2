package com.example.ricknmorty.domain.model

data class Origin(

    val name: String,
    val url: String
){
    companion object{
        fun empty() = Origin(
            name = " ",
            url = " "
        )

    }
}