package com.webserverminecraft.app.network


import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

object ApiClient {

    // ⚠️ IMPORTANTE:
    // - Si usas EMULADOR y el backend corre en tu PC:
    //     http://10.0.2.2:3000/
    // - Si usas CELULAR FISICO en la misma red:
    //     http://IP_DE_TU_PC:3000/
    private const val BASE_URL = "http://10.0.2.2:6294/"

    private val cookieJar = SessionCookieJar()

    private val logging = HttpLoggingInterceptor().apply {
        level = HttpLoggingInterceptor.Level.BODY
    }

    private val client = OkHttpClient.Builder()
        .cookieJar(cookieJar)
        .addInterceptor(logging) // para ver las peticiones en Logcat
        .build()

    val retrofit: Retrofit = Retrofit.Builder()
        .baseUrl(BASE_URL)
        .client(client)
        .addConverterFactory(GsonConverterFactory.create())
        .build()
}
