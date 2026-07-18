package cl.mpizarro.sismos.util

import cl.mpizarro.sismos.R
import cl.mpizarro.sismos.data.model.Sismo
import java.text.SimpleDateFormat
import java.util.Locale

private val FORMATO_API = SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.US)
private val FORMATO_LEGIBLE = SimpleDateFormat("dd 'de' MMMM yyyy · HH:mm 'hrs'", Locale("es", "CL"))

/** Fecha local legible, ej: "18 de julio 2026 · 14:13 hrs". */
fun Sismo.fechaLegible(): String = try {
    FORMATO_LEGIBLE.format(FORMATO_API.parse(localDate)!!)
} catch (e: Exception) {
    localDate
}

/** Color del indicador según la magnitud del sismo. */
fun Sismo.colorMagnitud(): Int = when {
    magnitude.value < 4.0 -> R.color.mag_leve
    magnitude.value < 5.0 -> R.color.mag_moderado
    magnitude.value < 6.0 -> R.color.mag_fuerte
    else -> R.color.mag_severo
}

/** Etiqueta descriptiva de la magnitud. */
fun Sismo.categoriaMagnitud(): Int = when {
    magnitude.value < 4.0 -> R.string.categoria_leve
    magnitude.value < 5.0 -> R.string.categoria_moderado
    magnitude.value < 6.0 -> R.string.categoria_fuerte
    else -> R.string.categoria_severo
}

/**
 * La API entrega el mapa como http://...(...)/map_img/ID.jpeg, ruta que hoy
 * responde 403. La imagen real vive en el mismo directorio del informe y
 * solo por https: se corrige el esquema y se elimina el segmento map_img/.
 */
fun Sismo.mapaUrlHttps(): String =
    mapUrl.replace("http://", "https://").replace("map_img/", "")

/** URL del informe oficial forzada a https. */
fun Sismo.informeUrlHttps(): String = url.replace("http://", "https://")
