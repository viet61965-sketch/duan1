
package com.mycompany.duan1.DAO;

import com.mycompany.duan1.entity.ThuocTinhDacBiet;
import com.mycompany.duan1.util.XJdbc;
import com.mycompany.duan1.util.XQuery;
import java.util.List;

public class TTDBDAO {
    String GET_ALL = "Select * from ThuocTinhDacBiet";
    String FIND_ID_BY_NAME = "Select * from ThuocTinhDacBiet where MoTa like ?";
    String ADD_SQL = "INSERT INTO ThuocTinhDacBiet (IdSanPham, TenThuocTinh, MoTa, TrangThai) VALUES (?, ?, ?, ?)";
    String UPDATE_SQL = "UPDATE ThuocTinhDacBiet SET TenThuocTinh=?, MoTa=?, TrangThai=? WHERE IdSanPham=?";
    String DELETE_SOFT = "UPDATE ThuocTinhDacBiet SET TrangThai = 0 WHERE IdSanPham = ?";
    String LAY_TENTT = "Select * from ThuocTinhDacBiet where TenThuocTinh like ?";
    
    public List<ThuocTinhDacBiet> getAll(){
        return XQuery.getBeanList(ThuocTinhDacBiet.class, GET_ALL);
    }
    public ThuocTinhDacBiet findIdByName(String MoTa){
        return XQuery.getSingleBean(ThuocTinhDacBiet.class, FIND_ID_BY_NAME, MoTa);
    }
    public ThuocTinhDacBiet layTenTT(String TenThuocTinh){
        return XQuery.getSingleBean(ThuocTinhDacBiet.class, LAY_TENTT, TenThuocTinh);
    }
//    public ThuocTinhDacBiet addIfNotExist(ThuocTinhDacBiet ttdb) {
//    String FIND_SQL = "SELECT * FROM ThuocTinhDacBiet WHERE IdSanPham=? AND TenThuocTinh=?";
//    ThuocTinhDacBiet exist = XQuery.getSingleBean(ThuocTinhDacBiet.class, FIND_SQL, ttdb.getIdSanPham(), ttdb.getTenThuocTinh());
//
//    if (exist == null) {
//        String INSERT_SQL = "INSERT INTO ThuocTinhDacBiet (IdSanPham, TenThuocTinh, MoTa, TrangThai) VALUES (?, ?, ?, ?)";
//        XJdbc.executeUpdate(INSERT_SQL, ttdb.getIdSanPham(), ttdb.getTenThuocTinh(), ttdb.getMoTa(), ttdb.isTrangThai());
//        exist = XQuery.getSingleBean(ThuocTinhDacBiet.class, FIND_SQL, ttdb.getIdSanPham(), ttdb.getTenThuocTinh());
//        }
//    return exist;
//    }
    public ThuocTinhDacBiet addIfNotExist(String moTa){
        ThuocTinhDacBiet ttdb = findIdByName(moTa);
        if(ttdb == null){
            String ADD_NKTT = "INSERT INTO ThuocTinhDacBiet (IdSanPham, TenThuocTinh, MoTa, TrangThai) VALUES (?, ?, ?, ?)";
            String ma = "MoTa" + System.currentTimeMillis();
            ttdb = findIdByName(moTa);
        }
        return ttdb;
    }

    public ThuocTinhDacBiet themNKTT(String tenTT){
        ThuocTinhDacBiet ttdb = layTenTT(tenTT);
        if(ttdb == null){
            String ADD_NKTT = "INSERT INTO ThuocTinhDacBiet (IdSanPham, TenThuocTinh, MoTa, TrangThai) VALUES (?, ?, ?, ?)";
            String tenThuocTinh = "TenThuocTinh" + System.currentTimeMillis();
            ttdb = layTenTT(tenThuocTinh);
        }
        return ttdb;
    }
//    public ThuocTinhDacBiet addOrUpdate(ThuocTinhDacBiet ttdb) {
//    String FIND_SQL = "SELECT * FROM ThuocTinhDacBiet WHERE IdSanPham=? AND TenThuocTinh=?";
//    ThuocTinhDacBiet exist = XQuery.getSingleBean(ThuocTinhDacBiet.class, FIND_SQL, ttdb.getIdSanPham(), ttdb.getTenThuocTinh());
//
//    if (exist == null) {
//        // Thêm mới
//        String INSERT_SQL = "INSERT INTO ThuocTinhDacBiet (IdSanPham, TenThuocTinh, MoTa, TrangThai) VALUES (?, ?, ?, ?)";
//        XJdbc.executeUpdate(INSERT_SQL, ttdb.getIdSanPham(), ttdb.getTenThuocTinh(), ttdb.getMoTa(), ttdb.isTrangThai());
//    } else {
//        // Cập nhật
//        String UPDATE_SQL = "UPDATE ThuocTinhDacBiet SET MoTa=?, TrangThai=? WHERE ID=?";
//        XJdbc.executeUpdate(UPDATE_SQL, ttdb.getMoTa(), ttdb.isTrangThai(), exist.getId());
//        }
//
//    return XQuery.getSingleBean(ThuocTinhDacBiet.class, FIND_SQL, ttdb.getIdSanPham(), ttdb.getTenThuocTinh());
//    }
    public ThuocTinhDacBiet addOrUpdate(String MoTa){
        ThuocTinhDacBiet ttdb = findIdByName(MoTa);
        if(ttdb == null){
            String ADD_NKTT = "INSERT INTO ThuocTinhDacBiet (IdSanPham, TenThuocTinh, MoTa, TrangThai) VALUES (?, ?, ?, ?)";
            String ma = "MoTa" + System.currentTimeMillis();
            ttdb = findIdByName(MoTa);
        } else {
            String UPDATE_NKTT = "UPDATE ThuocTinhDacBiet SET TenThuocTinh=?, MoTa=?, TrangThai=? WHERE IdSanPham=?";
            XJdbc.executeUpdate(UPDATE_NKTT, ttdb.getTenThuocTinh() ,MoTa, true, ttdb.getIdSanPham());
        }
        return ttdb;
    }
    public ThuocTinhDacBiet themHoacUpdate(String TenTT){
        ThuocTinhDacBiet ttdb = layTenTT(TenTT);
        if(ttdb == null){
            String ADD_NKTT = "INSERT INTO ThuocTinhDacBiet (IdSanPham, TenThuocTinh, MoTa, TrangThai) VALUES (?, ?, ?, ?)";
            String ma = "TenThuocTinh" + System.currentTimeMillis();
            ttdb = layTenTT(TenTT);
        } else {
            String UPDATE_NKTT = "UPDATE ThuocTinhDacBiet SET TenThuocTinh=?, MoTa=?, TrangThai=? WHERE IdSanPham=?";
            XJdbc.executeUpdate(UPDATE_NKTT, TenTT, ttdb.getMoTa(), true, ttdb.getIdSanPham());
        }
        return ttdb;
    }
}
