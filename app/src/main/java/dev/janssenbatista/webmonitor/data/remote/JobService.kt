package dev.janssenbatista.webmonitor.data.remote

import retrofit2.Response
import retrofit2.http.HEAD
import retrofit2.http.Url

interface JobService {

    @HEAD
    suspend fun checkJobStatus(@Url url: String): Response<Void>

}


