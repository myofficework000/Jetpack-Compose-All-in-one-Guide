package com.example.jetpack_compose_all_in_one.demos.currency_converter.data.dto

/**
 * Represents a response containing currency data.
 *
 * @property date The date of the response.
 * @property jpy The Japanese Yen value in the response.
 */
data class CurrencyResponse(
    val date: String, // Date of the response
    val jpy: Double   // Japanese Yen value in the response
)

/**
 * Response of the currency API: all rates from Euro (EUR).
 *
 * @property date The date of the response.
 * @property eur The rates, keyed by lowercase currency code.
 */
data class EurRatesResponse(
    val date: String,
    val eur: Map<String, Double>
)

/**
 * Response of the backup API.
 *
 * @property date The date of the response.
 * @property rates The rates, keyed by uppercase currency code.
 */
data class BackupRatesResponse(
    val date: String,
    val rates: Map<String, Double>
)
