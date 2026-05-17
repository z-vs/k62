package com.example.k62

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.example.k62.data.remote.KtorClient
import com.example.k62.data.remote.api.NobelApi
import com.example.k62.domain.repository.NobelRepositoryImpl
import com.example.k62.domain.usecase.GetNobelPrizesUseCase
import com.example.k62.navigation.AppNavGraph
import com.example.k62.ui.theme.k62Theme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            k62Theme {
                AppNavGraph(
                    getNobelPrizesUseCase = GetNobelPrizesUseCase(
                        NobelRepositoryImpl(
                            NobelApi(KtorClient.httpClient)
                        )
                    )
                )
            }
        }
    }
}
