package  com.example.ricknmorty.data.datasource

import com.example.ricknmorty.data.model.CharacterDTO
import retrofit2.http.GET

interface RickAndMortyAPI {

    @GET ("character")
    suspend fun getAllCharacters(): CharacterDTO
}