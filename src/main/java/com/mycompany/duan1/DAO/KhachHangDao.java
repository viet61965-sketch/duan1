/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.duan1.DAO;

import com.mycompany.duan1.entity.KhachHang;
import java.util.List;
import com.mycompany.duan1.util.XJdbc;
import com.mycompany.duan1.util.XQuery;

/**
 *
 * @author viet0
 */
public class KhachHangDao {
    String FIND_ALL = "select * from KhachHang";
    String ADD_SQL = "insert into KhachHang(MaKH, Ten, SDT, Email, DiaChi, GioiTinh, TrangThai) values(?, ?, ?, ?, ?, ?, ?)"; 
    String UPDATE_SQL = "update KhachHang set MaKH = ?, Ten = ?, SDT = ?, Email = ?, DiaChi = ?, GioiTinh = ?, TrangThai = ? where ID = ?"; 
    String FindBy_SQL = "SELECT * FROM KhachHang WHERE ID = ?";

    public List<KhachHang> getall() {
        return XQuery.getBeanList(KhachHang.class, FIND_ALL);
    }

    public KhachHang findById(int id) { 
        return XQuery.getSingleBean(KhachHang.class, FindBy_SQL, id);
    }

    public KhachHang add(KhachHang e) {
        Object[] values = {
            e.getMaKH(), 
            e.getTen(),
            e.getSdt(), 
            e.getEmail(), 
            e.getDiaChi(), 
            e.isGioiTinh(), 
            e.isTrangThai()
        };
        XJdbc.executeUpdate(ADD_SQL, values);
        return e;
    }

    public KhachHang update(KhachHang e) {
        Object[] values = {
            e.getMaKH(), 
            e.getTen(),
            e.getSdt(), 
            e.getEmail(), 
            e.getDiaChi(), 
            e.isGioiTinh(), 
            e.isTrangThai(),
            e.getId()
        };
        XJdbc.executeUpdate(UPDATE_SQL, values);
        return e;
    }
        public void delete(int id) {
            String DELETE_SQL = "DELETE FROM KhachHang WHERE ID = ?";
            XJdbc.executeUpdate(DELETE_SQL, id);
        }
}