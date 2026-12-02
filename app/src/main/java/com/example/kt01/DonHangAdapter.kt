package com.example.kt01

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import java.text.NumberFormat
import java.util.Locale

class DonHangAdapter(
    danhSach: List<DonHang>,
    private val onItemClick: (DonHang) -> Unit
) : RecyclerView.Adapter<DonHangAdapter.DonHangViewHolder>() {

    // Danh sách gốc
    private var danhSachGoc = danhSach.toList()

    // Danh sách đang hiển thị
    private var danhSachHienThi = danhSach.toList()

    private var tuKhoa = ""

    class DonHangViewHolder(itemView: View) :
        RecyclerView.ViewHolder(itemView) {

        val txtMaDon: TextView =
            itemView.findViewById(R.id.txtMaDon)

        val txtTenKhach: TextView =
            itemView.findViewById(R.id.txtTenKhach)

        val txtSoLuong: TextView =
            itemView.findViewById(R.id.txtSoLuong)

        val txtTienGoc: TextView =
            itemView.findViewById(R.id.txtTienGoc)
    }

    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): DonHangViewHolder {

        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_don_hang, parent, false)

        return DonHangViewHolder(view)
    }

    override fun onBindViewHolder(
        holder: DonHangViewHolder,
        position: Int
    ) {

        val donHang = danhSachHienThi[position]

        val tienGoc = donHang.soLuong_2119 * 10000

        holder.txtMaDon.text = donHang.maDon_2119

        holder.txtTenKhach.text =
            "Khách hàng: ${donHang.tenKhach_2119}"

        holder.txtSoLuong.text =
            "Số lượng: ${donHang.soLuong_2119} ly"

        holder.txtTienGoc.text =
            "Tiền gốc: ${dinhDangTien(tienGoc)}"

        holder.itemView.setOnClickListener {
            onItemClick(donHang)
        }
    }

    override fun getItemCount(): Int {
        return danhSachHienThi.size
    }

    // Cập nhật danh sách gốc
    fun capNhatDanhSach(danhSachMoi: List<DonHang>) {

        danhSachGoc = danhSachMoi.toList()

        locDanhSach(tuKhoa)
    }

    // Tìm kiếm đơn hàng
    fun locDanhSach(tuKhoaMoi: String) {

        tuKhoa = tuKhoaMoi.trim()

        danhSachHienThi = if (tuKhoa.isEmpty()) {

            danhSachGoc

        } else {

            danhSachGoc.filter {
                it.tenKhach_2119.contains(
                    tuKhoa,
                    ignoreCase = true
                )
            }
        }

        notifyDataSetChanged()
    }

    private fun dinhDangTien(tien: Int): String {

        return NumberFormat.getNumberInstance(
            Locale("vi", "VN")
        ).format(tien) + "đ"
    }
}