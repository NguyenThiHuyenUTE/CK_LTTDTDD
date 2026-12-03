package com.example.kt02_2323

fun String.chuanHoaTen_2323(): String = trim()
fun String.vietTatTen_2323(): String {
    return trim().split(Regex("\\s+"))
        .filter { it.isNotEmpty() }
        .jionToString("")
        {it.firt}
}