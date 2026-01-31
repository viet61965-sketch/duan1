
package com.mycompany.duan1.DAO;

import com.mycompany.duan1.entity.LoaiSanPham;
import com.mycompany.duan1.util.XJdbc;
import com.mycompany.duan1.util.XQuery;
import java.util.List;

public class LoaiSanPhamDAO {
//    String FIND_ALL = "select * from LoaiSanPham where TrangThai = 1";
    String FIND_ALL = "select * from LoaiSanPham";
    String ADD_SQL = "insert into LoaiSanPham (Ma, Ten, TrangThai) values(?,?,?)";
    String DELETE_SOFT = "Delete from LoaiSanPham WHERE ID = ?"; //Xóa Mềm
    String UPDATE_SQL = "update LoaiSanPham set Ma =?, Ten = ?, TrangThai = ? where ID = ?";
    String FIND_ID_BY_NAME = "select * from LoaiSanPham where Ten like ?";
    String FIND_ID_BY_MA = "select * from LoaiSanPham where Ma = ?";
    public List<LoaiSanPham> getAll(){
        return XQuery.getBeanList(LoaiSanPham.class, FIND_ALL);
    }
    
    public LoaiSanPham findIdByName(String Ten){
        return XQuery.getSingleBean(LoaiSanPham.class, FIND_ID_BY_NAME, Ten);
    }
    
    public LoaiSanPham findIdByMa(String ma){
        return XQuery.getSingleBean(LoaiSanPham.class, FIND_ID_BY_MA, ma);
    }
    
    public LoaiSanPham add(LoaiSanPham e){
    if (e.getMa() == null || e.getMa().trim().isEmpty()) {
        e.setMa(generateNewMa()); 
    }
        Object[] values ={
            e.getMa(),
            e.getTen(),
            e.isTrangThai()
        };
        XJdbc.executeUpdate(ADD_SQL, values);
        return e;
    }
    public void deleteSoft(int id){
        XJdbc.executeUpdate(DELETE_SOFT, id);
    }
    public LoaiSanPham update(LoaiSanPham e){
        Object[] values = {
            e.getMa(),
            e.getTen(),
            e.isTrangThai(),
            e.getId()
        };
        XJdbc.executeUpdate(UPDATE_SQL, values);
        return e;
    }
    public LoaiSanPham addIfNotExist(String tenLTT){
        LoaiSanPham ltt = findIdByName(tenLTT);
        if(ltt == null){
        String ADD_NKTT = "INSERT INTO LoaiSanPham (Ma, Ten, TrangThai) VALUES (?, ?, ?)";
        String ma = "LSP" + System.currentTimeMillis();
        XJdbc.executeUpdate(ADD_NKTT, ma, tenLTT, true);
        ltt = findIdByName(tenLTT);
        }
        return ltt;
    }
    public LoaiSanPham addOrUpdate(String tenLTT){
        LoaiSanPham ltt = findIdByName(tenLTT);
        if(ltt == null){
        String INSERT_SQL = "INSERT INTO LoaiSanPham (Ma, Ten, TrangThai) VALUES (?, ?, ?)";
        String ma = "LSP" + System.currentTimeMillis();
        XJdbc.executeUpdate(INSERT_SQL, ma, tenLTT, true);
        ltt = findIdByName(tenLTT);
        } else {
            String UPDATE_NKTT = "UPDATE LoaiSanPham SET Ten=?, TrangThai=? WHERE ID=?";
            XJdbc.executeUpdate(UPDATE_NKTT, tenLTT, true, ltt.getId());
        }
        return ltt;
    } 
    
    public String getNextMa() {
                String sql = "SELECT MAX(Ma) FROM LoaiSanPham";
                String lastMa = (String) XJdbc.getValue(sql); // vd: MS10
                if (lastMa == null) return "LSP1";
                int so = Integer.parseInt(lastMa.replace("LSP", ""));
                return "LSP" + (so + 1);
            }
        private String generateNewMa() {
            try {
                String sql = "SELECT MAX(Ma) FROM LoaiSanPham WHERE Ma LIKE 'LSP%'";
                String lastMa = (String) XJdbc.getValue(sql);

                if (lastMa == null) {
                    return "LSP01"; // chưa có dữ liệu
                }

                // Tách phần số ra (bỏ "MS")
                int number = Integer.parseInt(lastMa.replace("LSP", ""));
                return "LSP" + (number + 1);

            } catch (Exception e) {
                e.printStackTrace();
                return "LSP01"; // fallback
            }
        }
}
