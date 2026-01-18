package com.example.ricknmorty.domain.model

import androidx.compose.ui.unit.IntRect


data class Info(
    val count: Int,
    val next: String,
    val pages: Int,
    val prev: String
) {
    companion object {
        fun empty(): Info
        {
            return Info(
                count = 0,
                next = "",
                pages = 0,
                prev = ""

            )
        }

    }
}