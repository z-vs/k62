package com.example.k62.domain.repository

import com.example.k62.domain.model.NobelPrize

interface NobelRepository {
    suspend fun getPrizes(year: Int? = null, category: String? = null): List<NobelPrize>
}