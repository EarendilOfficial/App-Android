package com.webserverminecraft.app.network

object Api {
    val service: ApiService by lazy {
        ApiClient.retrofit.create(ApiService::class.java)
    }
}
