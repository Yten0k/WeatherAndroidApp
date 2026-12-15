package com.yten0chek.weatherreportandroid.core.presentation

import retrofit2.HttpException
import java.net.ConnectException
import java.net.SocketTimeoutException
import java.net.UnknownHostException

fun Throwable.toUserMessage(short: Boolean = false): String = when (this) {
    is UnknownHostException,
    is ConnectException -> if (short) "Нет подключения" else "Не удалось подключиться к серверу"

    is SocketTimeoutException ->
        if(short) "Истекло время ожидания" else "Сервер не ответил вовремя. Попробуйте ещё раз"
    is HttpException ->
        if(short) "Ошибка ответа сервера" else "Ошибка ответа сервера. Попробуйте позже"

    else -> "Не удалось выполнить операцию. Попробуйте ещё раз"
}