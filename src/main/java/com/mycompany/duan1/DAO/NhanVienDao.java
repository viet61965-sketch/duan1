package com.mycompany.duan1.DAO;

import com.mycompany.duan1.entity.NhanVien;
import com.mycompany.duan1.util.XJdbc;
import com.mycompany.duan1.util.XQuery;
import java.util.List;

public class NhanVienDao {
    String FIND_ALL = "SELECT * FROM NhanVien";    
    String ADD_SQL = "INSERT INTO NhanVien (MaNV, Ten, SoDienThoai, Email, GioiTinh, TenDangNhap, MatKhau, VaiTro, TrangThai) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)";    
    String UPDATE_SQL = "UPDATE NhanVien SET MaNV = ?, Ten = ?, SoDienThoai = ?, Email = ?, GioiTinh = ?, TenDangNhap = ?, MatKhau = ?, VaiTro = ?, TrangThai = ? WHERE ID = ?";
    String FindBy_SQL = "SELECT * FROM NhanVien WHERE ID = ?";
    String Find_By_Email = "SELECT * FROM NhanVien where Email like ?";
    
    public List<NhanVien> getAll() {
        return XQuery.getBeanList(NhanVien.class, FIND_ALL);
    }

    public NhanVien findBy(int id) {
        return XQuery.getSingleBean(NhanVien.class, FindBy_SQL, id);
    }

    public NhanVien add(NhanVien e) {
        Object[] values = {
            e.getMaNV(),
            e.getTen(),
            e.getSoDienThoai(),
            e.getEmail(),
            e.isGioiTinh(),
            e.getTenDangNhap(), 
            e.getMatKhau(),
            e.getVaiTro(),
            e.isTrangThai(),
        };
        XJdbc.executeUpdate(ADD_SQL, values);
        return e;
    }

    public NhanVien update(NhanVien e) {
        Object[] values = {   
            e.getMaNV(),
            e.getTen(),
            e.getSoDienThoai(),
            e.getEmail(),
            e.isGioiTinh(),
            e.getTenDangNhap(), 
            e.getMatKhau(),
            e.getVaiTro(),
            e.isTrangThai(),
            e.getID()
        };
        XJdbc.executeUpdate(UPDATE_SQL, values);
        return e;
    }
    public NhanVien login(String userOrEmail, String password) {
        String sql = "SELECT * FROM NhanVien WHERE (TenDangNhap = ? OR Email = ?) AND MatKhau = ?";
        List<NhanVien> list = XQuery.getBeanList(NhanVien.class, sql, userOrEmail, userOrEmail, password);
        if (!list.isEmpty()) {
            return list.get(0); // Đăng nhập thành công
        }
        return null; // Sai tài khoản/mật khẩu
    }
        public NhanVien findByEmail(String email){
            return XQuery.getSingleBean(NhanVien.class, Find_By_Email, email);
        }
        public void updatePassword(NhanVien nv){
            String sql = "UPDATE NhanVien SET MatKhau=? WHERE Email=?";
            XJdbc.executeUpdate(sql, nv.getMatKhau(), nv.getEmail());
    }
        public void delete(int id) {
            String DELETE_SQL = "DELETE FROM NhanVien WHERE ID = ?";
            XJdbc.executeUpdate(DELETE_SQL, id);
        }
}