package com.example.kt01

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import java.text.NumberFormat
import java.util.Locale

class DonHangAdapter(
    private var danhSach: List<DonHang>,
    private val onItemClick: (DonHang) -> Unit
) : RecyclerView.Adapter<DonHangAdapter.DonHangViewHolder>() {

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

        val donHang = danhSach[position]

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
        return danhSach.size
    }

    // Cập nhật danh sách
    fun capNhatDanhSach(danhSachMoi: List<DonHang>) {
        danhSach = danhSachMoi.toList()
        notifyDataSetChanged()
    }

    // Định dạng tiền Việt Nam
    private fun dinhDangTien(tien: Int): String {
        val formatter = NumberFormat.getNumberInstance(
            Locale("vi", "VN")
        )

        return formatter.format(tien) + "đ"
    }
}