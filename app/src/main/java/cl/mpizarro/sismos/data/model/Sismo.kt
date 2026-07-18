package cl.mpizarro.sismos.data.model

import com.google.gson.annotations.SerializedName
import java.io.Serializable

/**
 * Respuesta de https://api.xor.cl/sismo/recent
 * (datos del Centro Sismológico Nacional de la Universidad de Chile).
 */
data class SismosResponse(
    @SerializedName("status_code") val statusCode: Int,
    @SerializedName("status_description") val statusDescription: String,
    @SerializedName("events") val events: List<Sismo>
)

data class Sismo(
    @SerializedName("id") val id: String,
    @SerializedName("url") val url: String,
    @SerializedName("map_url") val mapUrl: String,
    @SerializedName("local_date") val localDate: String,
    @SerializedName("utc_date") val utcDate: String,
    @SerializedName("latitude") val latitude: Double,
    @SerializedName("longitude") val longitude: Double,
    @SerializedName("depth") val depth: Double,
    @SerializedName("magnitude") val magnitude: Magnitude,
    @SerializedName("geo_reference") val geoReference: String
) : Serializable

data class Magnitude(
    @SerializedName("value") val value: Double,
    @SerializedName("measure_unit") val measureUnit: String
) : Serializable
