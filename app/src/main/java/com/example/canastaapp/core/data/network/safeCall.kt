package com.example.canastaapp.core.data.network

import com.example.canastaapp.core.domain.NetworkError
import com.example.canastaapp.core.domain.Result
import io.ktor.client.statement.HttpResponse
import io.ktor.util.network.UnresolvedAddressException
import kotlinx.coroutines.currentCoroutineContext
import kotlinx.coroutines.ensureActive
import kotlinx.serialization.SerializationException

suspend inline fun <reified T> safeCall(
    execute: () -> HttpResponse,
): Result<T, NetworkError> {
    val response = try {
        execute()
    } catch (e: UnresolvedAddressException) {
        return Result.Error(NetworkError.NO_INTERNET)
    } catch (e: java.net.UnknownHostException) {
        return Result.Error(NetworkError.NO_INTERNET)
    } catch (e: java.net.ConnectException) {
        return Result.Error(NetworkError.NO_INTERNET)
    } catch (e: io.ktor.client.network.sockets.ConnectTimeoutException) {
        return Result.Error(NetworkError.REQUEST_TIMEOUT)
    } catch (e: io.ktor.client.network.sockets.SocketTimeoutException) {
        return Result.Error(NetworkError.REQUEST_TIMEOUT)
    } catch (e: SerializationException) {
        return Result.Error(NetworkError.SERIALIZATION)
    } catch (e: Exception) {
        currentCoroutineContext().ensureActive()
        return Result.Error(NetworkError.UNKNOWN)
    }

    return responseToResult(response)
}