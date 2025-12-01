package diaz.carlos.personajes.api

import diaz.carlos.personajes.model.ListaPersonajes
import retrofit2.http.GET

interface PersonajesAPI {
    @GET("character")
    suspend fun getPersonajes(): ListaPersonajes
}