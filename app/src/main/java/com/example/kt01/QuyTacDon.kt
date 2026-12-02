package com.example.kt01

object QuyTacDon_2119 {

    fun taoMaDon_2119(soThuTu: Int): String {
        return "D$soThuTu"
    }

    fun phanLoai_2119(soLuong: Int): String {

        return when (soLuong) {

            in 1..3 -> "Đơn nhỏ"

            in 4..6 -> "Đơn vừa"

            in 7..9 -> "Đơn lớn"

            else -> "Không hợp lệ"
        }
    }
}