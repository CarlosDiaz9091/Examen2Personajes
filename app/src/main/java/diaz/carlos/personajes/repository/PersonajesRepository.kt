package diaz.carlos.personajes.repository

import diaz.carlos.personajes.api.PersonajesAPI
import diaz.carlos.personajes.model.ListaPersonajes
import javax.inject.Inject

class PersonajesRepository @Inject constructor(
    private val api: PersonajesAPI
) {
    suspend fun getPersonajes(): ListaPersonajes {
        return api.getPersonajes()
    }
}