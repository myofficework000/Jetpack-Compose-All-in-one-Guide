package com.example.jetpack_compose_all_in_one.demos.currency_converter.data.api

import com.example.jetpack_compose_all_in_one.demos.currency_converter.data.dto.BackupRatesResponse
import com.example.jetpack_compose_all_in_one.demos.currency_converter.data.dto.EurRatesResponse
import retrofit2.Response
import retrofit2.http.GET

/**
 * Interface for accessing a currency conversion API service.
 * This interface defines methods to retrieve currency conversion rates.
 */
interface CurrencyApiService {

    /**
     * Companion object containing constant values for the CurrencyApiService interface.
     */
    companion object {
        /**
         * The base URL for the currency conversion API.
         */
        const val CURRENCY_API_URL = "/npm/@fawazahmed0/currency-api@latest/v1/currencies/eur.min.json"

        /**
         * Backup, used when the first API fails: European Central Bank reference rates,
         * hosted by AllRatesToday.
         */
        const val BACKUP_API_URL =
            "https://allratestoday.com/api/compat/exchangerate-host/latest?base=EUR&symbols=JPY"
    }

    /**
     * Retrieves the latest exchange rates from Euro (EUR).
     *
     * @return A [Response] object containing the rates, keyed by lowercase currency code.
     */
    @GET(CURRENCY_API_URL)
    suspend fun getEURRates(): Response<EurRatesResponse>

    /**
     * Retrieves the EUR to JPY rate from the backup API.
     *
     * @return A [Response] object containing the rates, keyed by uppercase currency code.
     */
    @GET(BACKUP_API_URL)
    suspend fun getBackupEURToJPY(): Response<BackupRatesResponse>
}

