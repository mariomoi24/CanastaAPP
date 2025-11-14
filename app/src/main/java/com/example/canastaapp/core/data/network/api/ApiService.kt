package com.example.canastaapp.core.data.network.api

import io.ktor.client.HttpClient
import io.ktor.client.call.body
import io.ktor.client.request.get
import io.ktor.client.request.parameter
import io.ktor.client.request.post
import io.ktor.client.request.put
import io.ktor.client.request.delete
import io.ktor.client.request.setBody
import io.ktor.http.ContentType
import io.ktor.http.contentType
import kotlinx.serialization.Serializable

/**
 * Clase base para los servicios de la API.
 * Proporciona métodos comunes para realizar peticiones HTTP.
 */
abstract class ApiService(protected val client: HttpClient) {
    
    /**
     * Realiza una petición GET a un endpoint.
     * @param endpoint Ruta del endpoint.
     * @param params Parámetros de consulta opcionales.
     */
    protected suspend inline fun <reified T> get(
        endpoint: String,
        params: Map<String, Any?> = emptyMap()
    ): T = client.get(endpoint) {
        params.forEach { (key, value) ->
            value?.let { parameter(key, it) }
        }
    }.body()

    /**
     * Realiza una petición POST a un endpoint.
     * @param endpoint Ruta del endpoint.
     * @param body Cuerpo de la petición.
     * @param params Parámetros de consulta opcionales.
     */
    protected suspend inline fun <reified T, reified R> post(
        endpoint: String,
        body: R,
        params: Map<String, Any?> = emptyMap()
    ): T = client.post(endpoint) {
        contentType(ContentType.Application.Json)
        setBody(body)
        params.forEach { (key, value) ->
            value?.let { parameter(key, it) }
        }
    }.body()

    /**
     * Realiza una petición PUT a un endpoint.
     * @param endpoint Ruta del endpoint.
     * @param body Cuerpo de la petición.
     * @param params Parámetros de consulta opcionales.
     */
    protected suspend inline fun <reified T, reified R> put(
        endpoint: String,
        body: R,
        params: Map<String, Any?> = emptyMap()
    ): T = client.put(endpoint) {
        contentType(ContentType.Application.Json)
        setBody(body)
        params.forEach { (key, value) ->
            value?.let { parameter(key, it) }
        }
    }.body()

    /**
     * Realiza una petición DELETE a un endpoint.
     * @param endpoint Ruta del endpoint.
     * @param params Parámetros de consulta opcionales.
     */
    protected suspend inline fun <reified T> delete(
        endpoint: String,
        params: Map<String, Any?> = emptyMap()
    ): T = client.delete(endpoint) {
        params.forEach { (key, value) ->
            value?.let { parameter(key, it) }
        }
    }.body()
}

/**
 * Clase de respuesta estándar de la API.
 */
@Serializable
data class ApiResponse<T>(
    val content: List<T>,
    val totalElements: Int,
    val totalPages: Int,
    val last: Boolean,
    val first: Boolean,
    val numberOfElements: Int,
    val size: Int,
    val number: Int,
    val sort: String,
    val empty: Boolean
) {
    fun <R> map(transform: (T) -> R): ApiResponse<R> {
        return ApiResponse(
            content = content.map(transform),
            totalElements = totalElements,
            totalPages = totalPages,
            last = last,
            first = first,
            numberOfElements = numberOfElements,
            size = size,
            number = number,
            sort = sort,
            empty = empty
        )
    }
}

/**
 * Clase para representar respuestas de error de la API.
 */
@Serializable
data class ApiError(
    val error: String? = null
)
