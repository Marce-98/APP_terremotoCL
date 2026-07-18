package cl.mpizarro.sismos.data.api

import cl.mpizarro.sismos.data.model.SismosResponse
import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import retrofit2.http.GET
import java.util.concurrent.TimeUnit

/** Definición de los endpoints que consume la app. */
interface SismosApi {

    /** Últimos sismos registrados en Chile (CSN, Universidad de Chile). */
    @GET("sismo/recent")
    suspend fun getSismosRecientes(): SismosResponse
}

/** Cliente Retrofit configurado como singleton. */
object RetrofitClient {

    private const val BASE_URL = "https://api.xor.cl/"

    private val okHttpClient: OkHttpClient by lazy {
        val logging = HttpLoggingInterceptor().apply {
            level = HttpLoggingInterceptor.Level.BASIC
        }
        OkHttpClient.Builder()
            .addInterceptor(logging)
            .connectTimeout(15, TimeUnit.SECONDS)
            .readTimeout(15, TimeUnit.SECONDS)
            .build()
    }

    val api: SismosApi by lazy {
        Retrofit.Builder()
            .baseUrl(BASE_URL)
            .client(okHttpClient)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
            .create(SismosApi::class.java)
    }
}
