package com.example.k62.domain.repository

import com.example.k62.data.mapper.toDomain
import com.example.k62.data.remote.api.NobelApi
import com.example.k62.domain.model.NobelPrize

class NobelRepositoryImpl(private val api: NobelApi) : NobelRepository {
    override suspend fun getPrizes(year: Int?, category: String?): List<NobelPrize> =
        api.getNobelPrizes(year = year, category = category)
            .nobelPrizes.map { it.toDomain() }
}