package amu.wmi.eyelearner.app.network

import amu.wmi.eyelearner.app.core.network.HttpClientFactory
import io.ktor.client.HttpClient
import org.koin.core.module.Module
import org.koin.core.qualifier.named
import org.koin.dsl.module

const val DEFAULT_API_BASE_URL = "http://localhost:8080"
val apiBaseUrlQualifier = named("apiBaseUrl")

fun networkModule(apiBaseUrl: String = DEFAULT_API_BASE_URL): Module = module {
    single(apiBaseUrlQualifier) { apiBaseUrl.trimEnd('/') }
    single<HttpClient> { HttpClientFactory.create(get(apiBaseUrlQualifier)) }
}
