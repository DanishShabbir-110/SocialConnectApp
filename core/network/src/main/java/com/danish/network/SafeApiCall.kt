package com.danish.network

import io.ktor.client.plugins.ResponseException
import java.io.IOException
import kotlin.coroutines.cancellation.CancellationException

suspend fun <T> safeApiCall(apiCall: suspend () -> T): ApiResult<T> {
    return try {
        ApiResult.Success(apiCall())
    } catch (e: CancellationException) {
        throw e
    } catch (e: ResponseException) {
        ApiResult.Error("Request Failed", e.response.status.value)
    } catch (e: IOException) {
        ApiResult.Error(e.message ?: "Network Error")
    } catch (e: Exception) {
        ApiResult.Error(e.message ?: "Something Went Wrong")
    }
}