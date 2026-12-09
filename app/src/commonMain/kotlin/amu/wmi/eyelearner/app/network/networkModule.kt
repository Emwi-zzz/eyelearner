package amu.wmi.eyelearner.app.network

import amu.wmi.eyelearner.app.core.network.HttpClientFactory
import io.ktor.client.HttpClient
import org.koin.dsl.module

const val BASE_URL = "https://eyelearner.projektstudencki.pl/"

val networkModule = module {
    single<HttpClient> { HttpClientFactory.create(BASE_URL) }
}