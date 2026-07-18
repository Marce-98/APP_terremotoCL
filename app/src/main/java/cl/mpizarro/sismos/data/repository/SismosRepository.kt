package cl.mpizarro.sismos.data.repository

import cl.mpizarro.sismos.data.api.RetrofitClient
import cl.mpizarro.sismos.data.api.SismosApi
import cl.mpizarro.sismos.data.model.Sismo
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

/**
 * Capa intermedia entre la API y el ViewModel.
 * Si mañana se agrega caché local (Room), solo cambia esta clase.
 */
class SismosRepository(
    private val api: SismosApi = RetrofitClient.api
) {

    suspend fun obtenerSismosRecientes(): List<Sismo> = withContext(Dispatchers.IO) {
        val respuesta = api.getSismosRecientes()
        if (respuesta.statusCode != 0) {
            throw IllegalStateException(respuesta.statusDescription)
        }
        respuesta.events
    }
}
