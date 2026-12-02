package com.example.kt01

// Chuẩn hóa tên khách hàng
fun String.chuanHoaTen_2119(): String {
    return this.trim()
}

// Viết tắt tên khách hàng
fun String.vietTatTen_2119(): String {

    return this.trim()
        .split(Regex("\\s+"))
        .filter { it.isNotEmpty() }
        .joinToString("") { tu ->
            tu.substring(0, 1).uppercase()
        }
}