
package com.mycompany.duan1.DAO;

import com.mycompany.duan1.entity.SPChiTiet;
import com.mycompany.duan1.util.XJdbc;
import com.mycompany.duan1.util.XQuery;
import java.math.BigDecimal;
import java.sql.ResultSet;
import java.util.List;
import java.util.UUID;

public class SPChiTietDAO {
    String GET_ALL ="SELECT \n"
            + "    spct.ID AS idSPCT,\n"
            + "    spct.MaSPCT,\n"
            + "    sp.Ten AS tenSanPham,\n"
            + "    th.Ten AS thuongHieu,\n"
            + "    lsp.Ten AS loaiSanPham,\n"
            + "    ms.Ten AS mauSac,\n"
            + "    kt.Ten AS kichThuoc,\n"
            + "    spct.SoLuong,\n"
            + "    spct.DonGia,\n"
            + "    ISNULL(km.PhanTramGiam, 0) AS giamGia,\n"

            + "    spct.TrangThai\n"
            + "FROM SPChiTiet spct\n"
            + "JOIN SanPham sp ON spct.IdSanPham = sp.ID\n"
            + "JOIN ThuongHieu th ON sp.IdThuongHieu = th.ID\n"
            + "JOIN LoaiSanPham lsp ON sp.IdLoaiSanPham = lsp.ID\n"
            + "JOIN MauSac ms ON spct.IdMauSac = ms.ID\n"
            + "JOIN KichThuoc kt ON spct.IdKichThuoc = kt.ID\n"
            + "LEFT JOIN KhuyenMai km ON spct.IdKhuyenMai = km.ID\n"
            + "LEFT JOIN ThuocTinhDacBiet ttdb ON ttdb.IdSanPham = sp.ID";
    
    String LAY_ID  = "SELECT \n" +
"    spct.ID AS idSPCT,\n" +
"    spct.MaSPCT,\n" +
"    sp.Ten AS tenSanPham,\n" +
"    th.Ten AS thuongHieu,\n" +
"    lsp.Ten AS tenLSP,\n" +
"    ms.Ten AS mauSac,\n" +
"    kt.Ten AS kichThuoc,\n" +
"    spct.SoLuong,\n" +
"    spct.DonGia,\n" +
"    spct.TrangThai\n" +
"FROM SPChiTiet spct\n" +
"JOIN SanPham sp ON spct.IdSanPham = sp.ID\n" +
"JOIN ThuongHieu th ON sp.IdThuongHieu = th.ID\n" +
"JOIN LoaiSanPham lsp ON sp.IdLoaiSanPham = lsp.ID\n" +
"JOIN MauSac ms ON spct.IdMauSac = ms.ID\n" +
"JOIN KichThuoc kt ON spct.IdKichThuoc = kt.ID\n" +
"LEFT JOIN ThuocTinhDacBiet ttdb ON ttdb.IdSanPham = sp.ID where sp.ID = ?";
String ADD_SQL = "INSERT INTO SPChiTiet (MaSPCT, IdSanPham, IdMauSac, IdKichThuoc, SoLuong, DonGia, TrangThai) VALUES (?, ?, ?, ?, ?, ?, ?)";
String UPDATE_SQL = "UPDATE SPChiTiet SET MaSPCT=?, IdSanPham=?, IdMauSac=?, IdKichThuoc=?, SoLuong=?, DonGia=?, TrangThai=? WHERE ID=?";
String DELETE_SQL = "DELETE FROM SPChiTiet WHERE ID=?";
    
 String SELECT_BY_SANPHAM = "SELECT spct.*, sp.Ten AS TenSanPham, ms.Ten AS TenMauSac, kt.Ten AS TenKichThuoc " +
                               "FROM SPChiTiet spct " +
                               "JOIN SanPham sp ON spct.IdSanPham = sp.Id " +
                               "JOIN MauSac ms ON spct.IdMauSac = ms.Id " +
                               "JOIN KichThuoc kt ON spct.IdKichThuoc = kt.Id " +
                               "WHERE spct.IdSanPham = ?";    

    public List<SPChiTiet> getAll(){
        return XQuery.getBeanList(SPChiTiet.class, GET_ALL);
    }
    public List<SPChiTiet> findById(int idSanPham){
        return XQuery.getBeanList(SPChiTiet.class, LAY_ID, idSanPham);
    }
//    public SPChiTiet  findByIdSanPham(int idSanPham){
//        return XQuery.getSingleBean(SPChiTiet.class, SELECT_BY_SANPHAM, idSanPham);
//    }
    public SPChiTiet add(SPChiTiet e){
        Object[] values = {
            e.getMaSPCT(),
            e.getIdSanPham(),
            e.getIdMauSac(),
            e.getIdKichThuoc(),
            e.getSoLuong(),
            e.getDonGia(),
            e.isTrangThai()
        };
        XJdbc.executeUpdate(ADD_SQL, values);
        return e;
    }
    public SPChiTiet update(SPChiTiet e){
        Object[] values = {
           e.getMaSPCT(),
           e.getIdSanPham(),
           e.getIdMauSac(),
           e.getIdKichThuoc(),
           e.getSoLuong(),
           e.getDonGia(),
           e.isTrangThai(),
           e.getIdSPCT()
        };
        XJdbc.executeUpdate(UPDATE_SQL, values);
        return e;
    }
    public SPChiTiet delete(SPChiTiet e){
        Object[] values = {
            e.getIdSPCT()
        };
        XJdbc.executeUpdate(DELETE_SQL, values);
        return e;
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
        
            public List<SPChiTiet> timKiemTheoTen(String tenSP) {
        String sql = """
        SELECT 
            spct.ID AS id,
            spct.MaSPCT AS maSPCT,
            sp.Ten AS tenSanPham,
            ms.Ten AS mauSac,
            kt.Ten AS kichThuoc,
            spct.SoLuong AS soLuong,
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

        return XQuery.getBeanList(SPChiTiet.class, sql, "%" + tenSP + "%");
    }
            
    public List<SPChiTiet> selectByKichCo(int idKichCo) {
        String sql = """
        SELECT 
            spct.ID AS id,
            spct.MaSPCT AS maSPCT,
            sp.Ten AS tenSanPham,
            ms.Ten AS mauSac,
            kt.Ten AS kichThuoc,
            spct.SoLuong AS soLuong,
            spct.DonGia AS donGia,
            km.PhanTramGiam AS giamGia
        FROM SPChiTiet spct
        JOIN SanPham sp ON spct.IdSanPham = sp.ID
        JOIN MauSac ms ON spct.IdMauSac = ms.ID
        JOIN KichThuoc kt ON spct.IdKichThuoc = kt.ID
        LEFT JOIN KhuyenMai km ON spct.IdKhuyenMai = km.ID
        WHERE spct.TrangThai = 1 AND spct.IdKichThuoc = ?
    """;
        return XQuery.getBeanList(SPChiTiet.class, sql, idKichCo);
    }
        public void truSoLuongSPCT(String maSPCT, int soLuongMua) {
            String sql = "UPDATE SPChiTiet SET SoLuong = SoLuong - ? WHERE MaSPCT = ?";
            XJdbc.executeUpdate(sql, soLuongMua, maSPCT);
        }
    public List<SPChiTiet> getByIdSanPham(int idSanPham) {
        String sql = 
            "SELECT spct.ID as idSPCT, spct.MaSPCT, " +
            "       sp.Ten as tenSanPham, th.Ten as thuongHieu, lsp.Ten as loaiSanPham, " +
            "       ms.Ten as mauSac, kt.Ten as kichThuoc, " +
            "       spct.SoLuong, spct.DonGia, spct.TrangThai " +
            "FROM SPChiTiet spct " +
            "JOIN SanPham sp ON spct.IdSanPham = sp.ID " +
            "JOIN ThuongHieu th ON sp.IdThuongHieu = th.ID " +
            "JOIN LoaiSanPham lsp ON sp.IdLoaiSanPham = lsp.ID " +
            "JOIN MauSac ms ON spct.IdMauSac = ms.ID " +
            "JOIN KichThuoc kt ON spct.IdKichThuoc = kt.ID " +
            "WHERE spct.IdSanPham = ?";
        return XQuery.getBeanList(SPChiTiet.class, sql, idSanPham);
    }
    
    //Check trùng
    public SPChiTiet findByMaSPCT(String maSPCT) {
        String sql = "SELECT * FROM SPChiTiet WHERE MaSPCT=?";
        List<SPChiTiet> list = XQuery.getBeanList(SPChiTiet.class, sql, maSPCT);
        return list.isEmpty() ? null : list.get(0);
    }

    public String getNextMaSPCT() {
    String sql = "SELECT MAX(MaSPCT) FROM SPChiTiet";
    String lastMa = (String) XJdbc.getValue(sql); // vd: SPCT10
    if (lastMa == null) {
        return "SPCT1";
    }
    int so = Integer.parseInt(lastMa.replace("SPCT", ""));
    return "SPCT" + (so + 1);
    }
        
    public boolean existsSPCT(int idSanPham, int idMauSac, int idKichThuoc) {
        String sql = "SELECT COUNT(*) FROM SPChiTiet WHERE IdSanPham=? AND IdMauSac=? AND IdKichThuoc=?";
        int count = (int) XJdbc.getValue(sql, idSanPham, idMauSac, idKichThuoc);
        return count > 0;
    }
}

