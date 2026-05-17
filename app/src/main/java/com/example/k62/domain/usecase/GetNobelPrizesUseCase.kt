package com.example.k62.domain.usecase

import com.example.k62.domain.model.NobelPrize
import com.example.k62.domain.repository.NobelRepository

class GetNobelPrizesUseCase(private val repository: NobelRepository) {
    suspend operator fun invoke(year: Int? = null, category: String? = null): List<NobelPrize> =
        repository.getPrizes(year, category)
}