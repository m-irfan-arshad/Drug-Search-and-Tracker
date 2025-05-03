package com.housecall.meditrack.data.datasource.remote

import com.housecall.meditrack.data.model.DrugResponse
import retrofit2.http.GET
import retrofit2.http.Query

interface ApiService {
    @GET("REST/drugs.json")
    suspend fun getDrugs(
        @Query("name") name: String?,
        @Query("expand") expand: String = "psn"
    ): DrugResponse
}