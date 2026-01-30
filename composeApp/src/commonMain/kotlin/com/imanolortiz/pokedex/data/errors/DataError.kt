package com.imanolortiz.pokedex.data.errors

sealed interface DataError : DomainError {
    enum class Remote : DataError {
        BAD_REQUEST,
        REQUEST_TIMEOUT,
        NO_INTERNET,
        SERVER_ERROR,
        SERIALIZATION,
        UNKNOWN
    }
}