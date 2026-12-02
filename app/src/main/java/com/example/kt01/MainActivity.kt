package com.example.kt01

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.text.Editable
import android.text.TextWatcher
import android.widget.Toast
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import java.text.NumberFormat
import java.util.Locale

class MainActivity : AppCompatActivity() {

    // Khai báo các View
    private lateinit var edtTimKiem: EditText
    private lateinit var edtMaQuay: EditText
    private lateinit var edtTenKhach: EditText
    private lateinit var edtSoLuong: EditText

    private lateinit var btnThem: Button
    private lateinit var rvDon: RecyclerView
    private lateinit var txtDangChon: TextView

    // Danh sách đơn hàng trong RAM
    private val danhSachDon = mutableListOf<DonHang>()

    // Adapter
    private lateinit var adapter: DonHangAdapter

    // Số thứ tự tạo mã
    private var soThuTuDon = 1

    // Lưu mã đơn đang chọn, không lưu vị trí
    private var maDonDangChon: String? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContentView(R.layout.activity_main)

        // Ánh xạ View
        anhXaView()

        // Thiết lập RecyclerView
        setupRecyclerView()

        // Sự kiện tìm kiếm
        edtTimKiem.addTextChangedListener(object : TextWatcher {

            override fun beforeTextChanged(
                s: CharSequence?,
                start: Int,
                count: Int,
                after: Int
            ) {
            }

            override fun onTextChanged(
                s: CharSequence?,
                start: Int,
                before: Int,
                count: Int
            ) {
                adapter.locDanhSach(s.toString())
            }

            override fun afterTextChanged(s: Editable?) {
            }
        })

        // Sự kiện nút thêm
        btnThem.setOnClickListener {
            themDon_2119()
        }
    }

    // ==============================
    // ÁNH XẠ VIEW
    // ==============================

    private fun anhXaView() {

        edtMaQuay = findViewById(R.id.edtMaQuay)

        edtTenKhach = findViewById(R.id.edtTenKhach)

        edtSoLuong = findViewById(R.id.edtSoLuong)

        btnThem = findViewById(R.id.btnThem)

        rvDon = findViewById(R.id.rvDon)

        txtDangChon = findViewById(R.id.txtDangChon)
        edtTimKiem = findViewById(R.id.edtTimKiem)
    }

    // ==============================
    // THIẾT LẬP RECYCLERVIEW
    // ==============================

    private fun setupRecyclerView() {

        adapter = DonHangAdapter(danhSachDon) { donHang ->

            // Lưu mã đơn đang chọn
            maDonDangChon = donHang.maDon_2119

            // Hiển thị đơn đang chọn
            txtDangChon.text =
                "Đang chọn: ${donHang.maDon_2119} - ${donHang.tenKhach_2119}"

            // Mở dialog chi tiết
            hienThiDialog_2119()
        }

        rvDon.layoutManager = LinearLayoutManager(this)

        rvDon.adapter = adapter
    }

    // ==============================
    // HÀM THÊM ĐƠN HÀNG
    // ==============================

    private fun themDon_2119() {

        // Bước 1: Chuẩn hóa tên khách
        val tenKhach = edtTenKhach.text.toString()
            .chuanHoaTen_2119()

        // Kiểm tra tên khách
        if (tenKhach.length !in 2..40) {

            edtTenKhach.error =
                "Tên khách phải từ 2 đến 40 ký tự"

            edtTenKhach.requestFocus()

            return
        }

        // Bước 2: Đọc số lượng
        val chuoiSoLuong = edtSoLuong.text.toString().trim()

        // Chỉ chấp nhận chuỗi gồm các chữ số
        if (!chuoiSoLuong.matches(Regex("[0-9]+"))) {

            edtSoLuong.error =
                "Số lượng phải là số nguyên từ 1 đến 9"

            edtSoLuong.requestFocus()

            return
        }

        val soLuong = chuoiSoLuong.toIntOrNull()

        if (soLuong == null || soLuong !in 1..9) {

            edtSoLuong.error =
                "Số lượng chỉ được từ 1 đến 9"

            edtSoLuong.requestFocus()

            return
        }

        // Bước 3: Gọi Extension viết tắt tên
        val tenVietTat =
            tenKhach.vietTatTen_2119()

        // Bước 4: Gọi Helper phân loại
        val nhomDon =
            QuyTacDon_2119.phanLoai_2119(soLuong)

        // Bước 5: Tạo mã đơn
        val maDon =
            QuyTacDon_2119.taoMaDon_2119(soThuTuDon)

        // Bước 6: Tạo đối tượng DonHang
        val donHang = DonHang(
            maDon_2119 = maDon,
            tenKhach_2119 = tenKhach,
            soLuong_2119 = soLuong,
            tenVietTat_2119 = tenVietTat,
            nhomDon_2119 = nhomDon
        )

        // Bước 7: Thêm vào danh sách
        danhSachDon.add(donHang)

        // Tăng số thứ tự mã
        soThuTuDon++

        // Bước 8: Cập nhật RecyclerView
        adapter.capNhatDanhSach(danhSachDon)

        // Bước 9: Xóa dữ liệu nhập
        edtTenKhach.text.clear()

        edtSoLuong.text.clear()

        // Xóa thông báo lỗi
        edtTenKhach.error = null

        edtSoLuong.error = null

        // KHÔNG XÓA edtMaQuay
    }

    // ==============================
    // HIỂN THỊ DIALOG CHI TIẾT
    // ==============================

    private fun hienThiDialog_2119() {

        // Tìm đơn hiện tại theo mã
        val maDangChon = maDonDangChon ?: return

        val donHang = danhSachDon.find {
            it.maDon_2119 == maDangChon
        } ?: return

        // Tính tiền gốc
        val tienGoc = donHang.soLuong_2119 * 10000

        // Định dạng tiền
        val tienDinhDang = dinhDangTien(tienGoc)

        // Tạo giao diện dialog
        val view = layoutInflater.inflate(
            R.layout.dialog_chi_tiet,
            null
        )

        // Ánh xạ các TextView trong dialog
        val txtMaDonCT =
            view.findViewById<TextView>(R.id.txtCTMaDon)

        val txtTenKhachCT =
            view.findViewById<TextView>(R.id.txtCTTenKhach)

        val txtSoLuongCT =
            view.findViewById<TextView>(R.id.txtCTSoLuong)

        val txtVietTatCT =
            view.findViewById<TextView>(R.id.txtCTVietTat)

        val txtNhomDonCT =
            view.findViewById<TextView>(R.id.txtCTNhomDon)

        val txtTienGocCT =
            view.findViewById<TextView>(R.id.txtCTTienGoc)

        // Hiển thị dữ liệu từ Model
        txtMaDonCT.text =
            "Mã đơn: ${donHang.maDon_2119}"

        txtTenKhachCT.text =
            "Tên khách: ${donHang.tenKhach_2119}"

        txtSoLuongCT.text =
            "Số lượng ban đầu: ${donHang.soLuong_2119} ly"

        txtVietTatCT.text =
            "Tên viết tắt: ${donHang.tenVietTat_2119}"

        txtNhomDonCT.text =
            "Nhóm phân loại: ${donHang.nhomDon_2119}"

        txtTienGocCT.text =
            "Tiền gốc: $tienDinhDang"

        // Hiển thị dialog
        AlertDialog.Builder(this)
            .setView(view)
            .setPositiveButton("Đóng") { dialog, _ ->
                dialog.dismiss()
            }
            .setCancelable(true)
            .show()
    }

    // ==============================
    // ĐỊNH DẠNG TIỀN
    // ==============================

    private fun dinhDangTien(tien: Int): String {

        val formatter = NumberFormat.getNumberInstance(
            Locale("vi", "VN")
        )

        return formatter.format(tien) + "đ"
    }
}