/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.duan1.DAO;

import com.mycompany.duan1.entity.SanPhamChiTietView;
import com.mycompany.duan1.util.XJdbc;
import com.mycompany.duan1.util.XQuery;
import java.math.BigDecimal;
import java.sql.ResultSet;
import java.util.List;
import java.util.UUID;

public class SanPhamChiTietDAO {

    private final String SELECT_ALL_SQL = """
        SELECT 
            spct.ID AS id,
            spct.MaSPCT AS maSPCT,
            sp.Ten AS tenSP,
            ms.Ten AS mauSac,
            kt.Ten AS kichCo,
            spct.SoLuong AS soLuongTon,
            spct.DonGia AS donGia,
            km.PhanTramGiam AS giamGia
        FROM SPChiTiet spct
        JOIN SanPham sp ON spct.IdSanPham = sp.ID
        JOIN MauSac ms ON spct.IdMauSac = ms.ID
        JOIN KichThuoc kt ON spct.IdKichThuoc = kt.ID
        LEFT JOIN KhuyenMai km ON spct.IdKhuyenMai = km.ID
        WHERE spct.TrangThai = 1
        """;

    public List<SanPhamChiTietView> selectAll() {
        return XQuery.getBeanList(SanPhamChiTietView.class, SELECT_ALL_SQL);
    }

    public BigDecimal getDonGiaByIdSPCT(UUID idSPCT) {
        String sql = "SELECT GiaBan FROM SPChiTiet WHERE id = ?";
        try {
            ResultSet rs = XJdbc.executeQuery(sql, idSPCT);
            if (rs.next()) {
                return rs.getBigDecimal("GiaBan");
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return BigDecimal.ZERO; // Trả về 0 nếu có lỗi hoặc không tìm thấy
    }

    public List<SanPhamChiTietView> timKiemTheoTen(String tenSP) {
        String sql = """
        SELECT 
            spct.ID AS id,
            spct.MaSPCT AS maSPCT,
            sp.Ten AS tenSP,
            ms.Ten AS mauSac,
            kt.Ten AS kichCo,
            spct.SoLuong AS soLuongTon,
            spct.DonGia AS donGia,
            km.PhanTramGiam AS giamGia
        FROM SPChiTiet spct
        JOIN SanPham sp ON spct.IdSanPham = sp.ID
        JOIN MauSac ms ON spct.IdMauSac = ms.ID
        JOIN KichThuoc kt ON spct.IdKichThuoc = kt.ID
        LEFT JOIN KhuyenMai km ON spct.IdKhuyenMai = km.ID
        WHERE spct.TrangThai = 1
        AND sp.Ten LIKE ?
    """;

        return XQuery.getBeanList(SanPhamChiTietView.class, sql, "%" + tenSP + "%");
    }

    public List<SanPhamChiTietView> selectByKichCo(int idKichCo) {
        String sql = """
        SELECT 
            spct.ID AS id,
            spct.MaSPCT AS maSPCT,
            sp.Ten AS tenSP,
            ms.Ten AS mauSac,
            kt.Ten AS kichCo,
            spct.SoLuong AS soLuongTon,
            spct.DonGia AS donGia,
            km.PhanTramGiam AS giamGia
        FROM SPChiTiet spct
        JOIN SanPham sp ON spct.IdSanPham = sp.ID
        JOIN MauSac ms ON spct.IdMauSac = ms.ID
        JOIN KichThuoc kt ON spct.IdKichThuoc = kt.ID
        LEFT JOIN KhuyenMai km ON spct.IdKhuyenMai = km.ID
        WHERE spct.TrangThai = 1 AND spct.IdKichThuoc = ?
    """;
        return XQuery.getBeanList(SanPhamChiTietView.class, sql, idKichCo);
    }

}
