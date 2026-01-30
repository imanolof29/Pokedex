package com.imanolortiz.pokedex.data.errors

interface DomainError

sealed interface Result<out D, out E : DomainError> {
    data class Success<out D>(val data: D) : Result<D, Nothing>
    data class Error<out E : DomainError>(val error: E) : Result<Nothing, E>
}

inline fun <D, E : DomainError, R> Result<D, E>.map(
    transform: (D) -> R
): Result<R, E> {
    return when (this) {
        is Result.Success -> Result.Success(transform(data))
        is Result.Error -> Result.Error(error)
    }
}

fun <D, E : DomainError> Result<D, E>.onSuccess(
    action: (D) -> Unit
): Result<D, E> {
    if (this is Result.Success) action(data)
    return this
}

fun <D, E : DomainError> Result<D, E>.onError(
    action: (E) -> Unit
): Result<D, E> {
    if (this is Result.Error) action(error)
    return this
}