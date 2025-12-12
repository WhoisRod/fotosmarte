
package com.example.fotosmarte.data

import com.example.fotosmarte.model.MarsPhoto
import com.example.fotosmarte.network.MarsApiService


interface MarsPhotosRepository {
    suspend fun getMarsPhotos(): List<MarsPhoto>
}

class NetworkMarsPhotosRepository(
    private val marsApiService: MarsApiService
) : MarsPhotosRepository {
    override suspend fun getMarsPhotos(): List<MarsPhoto> = marsApiService.getPhotos()
}
