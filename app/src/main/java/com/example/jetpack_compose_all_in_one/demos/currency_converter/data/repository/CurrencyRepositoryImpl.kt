package com.example.jetpack_compose_all_in_one.demos.currency_converter.data.repository

import com.example.jetpack_compose_all_in_one.demos.currency_converter.data.api.CurrencyApiService
import com.example.jetpack_compose_all_in_one.demos.currency_converter.data.dto.CurrencyResponse
import kotlinx.coroutines.CancellationException
import javax.inject.Inject


/**
 * Implementation of [CurrencyRepository] interface.
 * This class is responsible for fetching currency exchange rates.
 *
 * @param apiService The API service used to make network calls for currency data.
 */
class CurrencyRepositoryImpl @Inject constructor(private val apiService: CurrencyApiService) :
    CurrencyRepository {

    /**
     * Asynchronously retrieves the exchange rate from Euro (EUR) to Japanese Yen (JPY).
     *
     * @return [Result] object containing the [CurrencyResponse] if the operation is successful,
     *         or an error if the operation fails.
     */
    override suspend fun getEURToJPY(): Result<CurrencyResponse> {
        // Try the currency API first, then the backup
        val result = runCatching { fetchFromCurrencyApi() }
            .recoverCatching { fetchFromBackupApi() }
        // Never swallow coroutine cancellation
        result.exceptionOrNull()?.let { if (it is CancellationException) throw it }
        return result
    }

    private suspend fun fetchFromCurrencyApi(): CurrencyResponse {
        val body = apiService.getEURRates().body()
        val jpy = body?.eur?.get("jpy") ?: throw RuntimeException("Failed to fetch data")
        return CurrencyResponse(date = body.date, jpy = jpy)
    }

    private suspend fun fetchFromBackupApi(): CurrencyResponse {
        val body = apiService.getBackupEURToJPY().body()
        val jpy = body?.rates?.get("JPY") ?: throw RuntimeException("Failed to fetch data")
        return CurrencyResponse(date = body.date, jpy = jpy)
    }
}
