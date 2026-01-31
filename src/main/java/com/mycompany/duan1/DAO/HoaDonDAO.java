package com.mycompany.duan1.DAO;

import com.mycompany.duan1.entity.HoaDon;
import com.mycompany.duan1.util.DBConnection;
import com.mycompany.duan1.util.XJdbc;
import com.mycompany.duan1.util.XQuery;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class HoaDonDAO {

    String Bang_HoaDon
            = "SELECT \n"
            + "    hd.ID,\n"
            + "    hd.TongTien,\n"
            + "    httt.TenHTTT,\n"
            + "    hd.NgayMuaHang,\n"
            + "    hd.TrangThai,\n"
            + "    nv.MaNV as maNhanVien,\n"
            + "    nv.Ten AS TenNhanVien,\n"
            + "    kh.MaKH as maKhachHang,\n"
            + "    kh.Ten AS TenKhachHang,\n"
            + "    km.PhanTramGiam\n"
            + "FROM HoaDon AS hd\n"
            + "JOIN NhanVien AS nv ON hd.IdNhanVien = nv.ID\n"
            + "JOIN KhachHang AS kh ON hd.IdKhachHang = kh.ID\n"
            + "JOIN HinhThucThanhToan AS httt ON hd.IdHTTT = httt.ID\n"
            + "LEFT JOIN HoaDonChiTiet AS hdct ON hdct.IdHoaDon = hd.ID\n"
            + "LEFT JOIN SPChiTiet AS spct ON hdct.IdSPCT = spct.ID\n"
            + "LEFT JOIN KhuyenMai AS km ON spct.IdKhuyenMai = km.ID\n";
//"GROUP BY \n" +
//"    hd.ID, hd.TongTien, httt.TenHTTT, hd.NgayMuaHang, hd.TrangThai,\n" +
//"    nv.MaNV, nv.Ten, kh.MaKH, kh.Ten";

    public List<HoaDon> getBangHD() {
        return XQuery.getBeanList(HoaDon.class, Bang_HoaDon);
    }

//    select hd.ID, hd.TongTien, httt.TenHTTT, hd.NgayMuaHang, hd.TrangThai,
//nv.MaNV, nv.Ten, kh.MaKH, kh.Ten, km.PhanTramGiam from HoaDon as hd join NhanVien as nv
//on hd.IdNhanVien = nv.ID join KhachHang as kh
//on hd.IdKhachHang = kh.ID join HinhThucThanhToan as httt
//on hd.IdHTTT = httt.ID join HoaDonChiTiet as hdct
//on hdct.IdHoaDon = hd.ID join SPChiTiet as spct
//on hdct.IdSPCT = spct.ID join KhuyenMai as km
//on spct.IdKhuyenMai = km.ID
    public List<HoaDon> getByTongTien(double min, double max) {
        String sql = "select  hd.ID, hd.TongTien,  httt.TenHTTT as tenHTTT, hd.NgayMuaHang, hd.TrangThai, \n"
                + "nv.MaNV as maNhanVien, nv.Ten as tenNhanVien, kh.MaKH as maKhachHang, kh.Ten as tenKhachHang, km.PhanTramGiam from HoaDon as hd\n"
                + "join NhanVien as nv on hd.IdNhanVien = nv.ID\n"
                + "join KhachHang as kh on hd.IdKhachHang = kh.ID\n"
                + "JOIN HoaDonChiTiet AS hdct ON hdct.IdHoaDon = hd.ID\n"
                + "JOIN SPChiTiet AS spct ON hdct.IdSPCT = spct.ID\n"
                + "LEFT JOIN KhuyenMai AS km ON spct.IdKhuyenMai = km.ID\n"
                + "join HinhThucThanhToan as httt on hd.IdHTTT = httt.ID WHERE hd.TongTien BETWEEN ? AND ?";
        return XQuery.getBeanList(HoaDon.class, sql, min, max);
    }

    public List<HoaDon> getByLoc(int thang, int nam, Double min, Double max, String httt, String trangThai) {
        StringBuilder sql = new StringBuilder("select hd.ID , hd.TongTien, httt.TenHTTT, hd.NgayMuaHang, hd.TrangThai,\n"
                + "nv.MaNV as maNhanVien, nv.Ten as tenNhanVien, kh.MaKH as maKhachHang, kh.Ten as tenKhachHang, km.PhanTramGiam from HoaDon as hd\n"
                + "join NhanVien as nv on hd.IdNhanVien = nv.ID\n"
                + "join KhachHang as kh on hd.IdKhachHang = kh.ID\n"
                + "JOIN HoaDonChiTiet AS hdct ON hdct.IdHoaDon = hd.ID\n"
                + "JOIN SPChiTiet AS spct ON hdct.IdSPCT = spct.ID\n"
                + "LEFT JOIN KhuyenMai AS km ON spct.IdKhuyenMai = km.ID\n"
                + "join HinhThucThanhToan as httt on hd.IdHTTT = httt.ID WHERE 1=1");

        List<Object> params = new ArrayList<>();

        if (min != null && max != null) {
            sql.append(" AND hd.TongTien BETWEEN ? AND ?");
            params.add(min);
            params.add(max);
        }

        if (thang != -1) {
            sql.append(" AND MONTH(hd.NgayMuaHang) = ?");
            params.add(thang);
        }

        if (nam != -1) {
            sql.append(" AND YEAR(hd.NgayMuaHang) = ?");
            params.add(nam);
        }

        if (!httt.equals("Tất cả")) {
            sql.append(" AND httt.TenHTTT = ?");
            params.add(httt);
        }

        if (!trangThai.equals("Tất cả")) {
            sql.append(" AND hd.TrangThai = ?");
            if (trangThai.equals("Đã Thanh Toán")) {
                params.add(1);
            } else {
                params.add(0);
            }
        }
        return XQuery.getBeanList(HoaDon.class, sql.toString(), params.toArray());
    }

    public int insert(HoaDon hd) {
        String sql = """
            INSERT INTO HoaDon (IdKhachHang, IdNhanVien, NgayMuaHang, IdHTTT, TrangThai, TongTien)
            VALUES (?, ?, ?, ?, ?, ?)
        """;
        return XJdbc.executeUpdate(sql,
                hd.getIdKhachHang(),
                hd.getIdNhanVien(),
                hd.getNgayMuaHang(),
                hd.getIdHTTT(),
                hd.isTrangThai(),
                hd.getTongTien()
        );
    }

    public HoaDon getById(int id) {
        String sql = "SELECT * FROM HoaDon WHERE ID = ?";
        return XQuery.getSingleBean(HoaDon.class, sql, id);
    }

    public List<HoaDon> getAll() {
        String sql = "SELECT * FROM HoaDon";
        return XQuery.getBeanList(HoaDon.class, sql);
    }

    public List<HoaDon> getHoaDonViewList() {
        String sql = "SELECT hd.ID, nv.Ten AS TenNhanVien, kh.Ten AS TenKhachHang, hd.NgayMuaHang "
                + "FROM HoaDon hd "
                + "JOIN NhanVien nv ON hd.IdNhanVien = nv.ID "
                + "JOIN KhachHang kh ON hd.IdKhachHang = kh.ID";
        return XQuery.getBeanList(HoaDon.class, sql);
    }

    public int insertReturnId(HoaDon hd) {
        String sql = """
        INSERT INTO HoaDon (IdKhachHang, IdNhanVien, NgayMuaHang, IdHTTT, TrangThai, TongTien)
        VALUES (?, ?, ?, ?, ?, ?);
        SELECT SCOPE_IDENTITY();
    """;

        try {
            ResultSet rs = XJdbc.executeQuery(sql,
                    hd.getIdKhachHang(),
                    hd.getIdNhanVien(),
                    new java.sql.Timestamp(hd.getNgayMuaHang().getTime()),
                    hd.getIdHTTT(),
                    hd.isTrangThai(),
                    hd.getTongTien()
            );

            if (rs.next()) {
                return rs.getInt(1); // Lấy ID vừa tạo
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return -1;
    }

    public String taoMaHoaDon() {
        try {
            String sql = "SELECT MAX(MaHD) FROM HoaDon";
            String maCu = XJdbc.getValue(sql); // ví dụ trả về: "HD009"

            if (maCu == null) {
                return "HD001"; // Nếu chưa có hóa đơn nào
            }

            int so = Integer.parseInt(maCu.substring(2)); // cắt phần số: "009" -> 9
            so++; // tăng lên 1
            return String.format("HD%03d", so); // tạo mã mới: "HD010"
        } catch (Exception e) {
            e.printStackTrace();
            return "HD001"; // fallback nếu lỗi
        }
    }

    public boolean themHoaDon(String maHD, Date ngayTao, double tongTien, String nhanVien) {
        String sql = "INSERT INTO HoaDon (MaHD, NgayTao, TongTien, MaNV) VALUES (?, ?, ?, ?)";
        try {
            int result = XJdbc.executeUpdate(sql, maHD, ngayTao, tongTien, nhanVien);
            return result > 0;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    public void capNhatTongTien(int idHD, double tongTien) {
        String sql = "UPDATE HoaDon SET TongTien = ? WHERE ID = ?";
        XJdbc.executeUpdate(sql, tongTien, idHD);
    }

    public void capNhatTrangThaiHoaDon(int idHD, int trangThai) {
        String sql = "UPDATE HoaDon SET TrangThai = ? WHERE ID = ?";
        XJdbc.executeUpdate(sql, trangThai, idHD);
    }
}
