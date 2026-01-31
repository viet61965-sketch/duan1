/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.duan1.DAO;

import com.mycompany.duan1.entity.HoaDonChiTiet;
import com.mycompany.duan1.util.DBConnection;
import com.mycompany.duan1.util.XJdbc;
import com.mycompany.duan1.util.XQuery;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class HoaDonChiTietDAO {
    String Get_MaHD = "select hdct.ID as id, hdct.IdHoaDon as idHoaDon,\n" +
"hdct.IdSPCT as idSPCT, sp.Ten as tenSP, hdct.SoLuong as soLuong,\n" +
"hdct.DonGia, km.PhanTramGiam from HoaDonChiTiet as hdct\n" +
"join SPChiTiet as spct on hdct.IdSPCT = spct.ID\n" +
" join SanPham as sp on spct.IdSanPham = sp.ID\n" +
" join HoaDon as hd on hdct.IdHoaDon = hd.ID\n" +
" join KhuyenMai as km on spct.IdKhuyenMai = km.ID where hd.ID = ?";
    
//    String Get_MaHD = "select \n" +
//"        hdct.ID as id,\n" +
//"        hdct.IdHoaDon as idHoaDon,\n" +
//"        hdct.IdSPCT as idSPCT,\n" +
//"        sp.Ten as tenSP,\n" +
//"        hdct.SoLuong as soLuong,\n" +
//"        hdct.DonGia as donGia\n" +
//"    from HoaDonChiTiet as hdct\n" +
//"    join SPChiTiet as spct on hdct.IdSPCT = spct.ID\n" +
//"    join SanPham as sp on spct.IdSanPham = sp.ID\n" +
//"    join HoaDon as hd on hdct.IdHoaDon = hd.ID\n" +
//"    where hd.ID = ?";
    
    public List<HoaDonChiTiet> getByMaHoaDon(String maHD){
        return XQuery.getBeanList(HoaDonChiTiet.class, Get_MaHD, maHD);
    }
    
        public List<Object[]> getHoaDonChiTietByHoaDonId(int idHoaDon) {
        String sql = """
            SELECT 
                hdct.ID AS IdHDCT,
                spct.ID AS IdSPCT,
                sp.TenSP,
                hdct.SoLuong,
                hdct.DonGia,
                ISNULL(km.MucGiam, 0) AS GiamGia,
                (hdct.DonGia - ISNULL(km.MucGiam, 0)) * hdct.SoLuong AS ThanhTien
            FROM HoaDonChiTiet hdct
            JOIN SPChiTiet spct ON hdct.IdSPCT = spct.ID
            JOIN SanPham sp ON spct.IdSanPham = sp.ID
            LEFT JOIN KhuyenMai km ON spct.IdKhuyenMai = km.ID
            WHERE hdct.IdHoaDon = ?
        """;

        List<Object[]> list = new ArrayList<>();
        try {
            ResultSet rs = XJdbc.executeQuery(sql, idHoaDon);
            while (rs.next()) {
                Object[] row = {
                    rs.getInt("IdHDCT"),
                    rs.getInt("IdSPCT"),
                    rs.getString("TenSP"),
                    rs.getInt("SoLuong"),
                    rs.getBigDecimal("DonGia"),
                    rs.getBigDecimal("GiamGia"),
                    rs.getBigDecimal("ThanhTien")
                };
                list.add(row);
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return list;
    }
    
        public List<HoaDonChiTiet> selectByHoaDon(int idHoaDon) {
        String sql = """
        SELECT 
            hdct.ID AS Id, 
            hdct.IdHoaDon, 
            hdct.IdSPCT, 
            hdct.SoLuong, 
            hdct.DonGia, 
            hdct.TrangThai
        FROM HoaDonChiTiet hdct
        WHERE hdct.IdHoaDon = ?
    """;

        return XQuery.getBeanList(HoaDonChiTiet.class, sql, idHoaDon);
    }

    public boolean themChiTiet(int IdHoaDon, String maSP, int soLuong, double donGia) {
        String sql = "INSERT INTO HoaDonChiTiet (IdHoaDon, IdSPCT, SoLuong, DonGia, TrangThai) "
                + "VALUES (?, (SELECT ID FROM SPChiTiet WHERE MaSPCT = ?), ?, ?, 0)";

        try {
            int result = XJdbc.executeUpdate(sql, IdHoaDon, maSP, soLuong, donGia);
            return result > 0;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }
         public int layIDHoaDonMoiNhat() {
        String sql = "SELECT TOP 1 ID FROM HoaDon ORDER BY ID DESC";
        try {
            ResultSet rs = XJdbc.executeQuery(sql);
            if (rs.next()) {
                return rs.getInt("ID");
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return -1;
    }
}
