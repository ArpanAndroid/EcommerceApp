package com.revest.Ecom.data.data_sources.remote

import io.ktor.client.HttpClient
import io.ktor.client.call.body
import io.ktor.client.engine.okhttp.OkHttp
import io.ktor.client.plugins.contentnegotiation.ContentNegotiation
import io.ktor.client.request.delete
import io.ktor.client.request.get
import io.ktor.client.request.headers
import io.ktor.client.request.post
import io.ktor.client.request.put
import io.ktor.client.request.setBody
import io.ktor.http.ContentType
import io.ktor.http.contentType
import io.ktor.serialization.kotlinx.json.json
import kotlinx.serialization.json.Json
import kotlinx.serialization.json.JsonElement


class ApiClient {

    val client = HttpClient(OkHttp) {
        // ContentNegotiation is used to automatically parse JSON request and response bodies
        install(ContentNegotiation) {
            json(Json {
                ignoreUnknownKeys = true // Prevents app crashes if the API returns new or undocumented JSON fields
                prettyPrint = true
                isLenient = true
            })
        }
    }

    suspend inline fun <reified T> get(
        url: String,
        headers: Map<String, String> = emptyMap()
    ): T {
        return client.get(url) {
            headers {
                headers.forEach { (key, value) -> append(key, value) }
            }
        }.body()
    }


    suspend inline fun <reified T, reified R> post(
        url: String,
        body: R,
        headers: Map<String, String> = emptyMap()
    ): T {
        return client.post(url) {
            contentType(ContentType.Application.Json)
            setBody(body)
            headers {
                headers.forEach { (key, value) -> append(key, value) }
            }
        }.body()
    }


    suspend inline fun <reified T, reified R> put(
        url: String,
        body: R,
        headers: Map<String, String> = emptyMap()
    ): T {
        return client.put(url) {
            contentType(ContentType.Application.Json)
            setBody(body)
            headers {
                headers.forEach { (key, value) -> append(key, value) }
            }
        }.body()
    }



    suspend inline fun <reified T> delete(
        url: String,
        headers: Map<String, String> = emptyMap()
    ): T {
        return client.delete(url) {
            headers {
                headers.forEach { (key, value) -> append(key, value) }
            }
        }.body()
    }


}
