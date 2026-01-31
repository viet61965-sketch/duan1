/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.duan1.DAO;

import com.mycompany.duan1.entity.ThuongHieu;
import com.mycompany.duan1.util.XJdbc;
import com.mycompany.duan1.util.XQuery;
import java.util.List;

public class ThuongHieuDAO {
//    String GET_ALL = "select * from ThuongHieu where TrangThai = 1";
    String GET_ALL = "select * from ThuongHieu";
    String FIND_ID_BY_NAME = "select * from ThuongHieu where Ten like ?";
    String DELETE_SOFT = "Delete from ThuongHieu WHERE ID=?";
    String ADD_SQL = "insert into ThuongHieu (Ma, Ten, TrangThai) values(?,?,?)";
    String UPDATE_SQL = "update ThuongHieu set Ma =?, Ten = ?, TrangThai = ? where ID = ?";
    String FIND_ID_BY_MA = "select * from ThuongHieu where Ma = ?";
    public List<ThuongHieu> getAll(){
        return XQuery.getBeanList(ThuongHieu.class, GET_ALL);
    }
    
    public ThuongHieu findIdByName(String Ten){
        return XQuery.getSingleBean(ThuongHieu.class, FIND_ID_BY_NAME, Ten);
    }
    
    public ThuongHieu findIdByMa(String ma){
        return XQuery.getSingleBean(ThuongHieu.class, FIND_ID_BY_MA, ma);
    }
//    public ThuongHieu add(ThuongHieu e){
//        Object[] values = {
//            e.getMa(),
//            e.getTen(),
//            e.isTrangThai(),
//        };
//        XJdbc.executeUpdate(ADD_SQL, values);
//        return e;
//    }
    
    public void deleteSoft(int id){
        XJdbc.executeUpdate(DELETE_SOFT, id);
    }
    
    public ThuongHieu add(ThuongHieu e){
    if (e.getMa() == null || e.getMa().trim().isEmpty()) {
        e.setMa(generateNewMa()); 
    }
        Object[] values = {
            e.getMa(),
            e.getTen(),
            e.isTrangThai()
        };
        XJdbc.executeUpdate(ADD_SQL, values);
        return e;
    }
    
    public ThuongHieu update(ThuongHieu e){
        Object[] values = {
            e.getMa(),
            e.getTen(),
            e.isTrangThai(),
            e.getId()
        };
        XJdbc.executeUpdate(UPDATE_SQL, values);
        return e;
    }
    
    public ThuongHieu addIfNotExist(String tenTH){
        ThuongHieu th = findIdByName(tenTH);
        if(th == null){
            String ADD_SQL = "INSERT INTO ThuongHieu (Ma, Ten, TrangThai) VALUES(?,?,?)";
            String ma = "TH" + System.currentTimeMillis();
            XJdbc.executeUpdate(ADD_SQL, ma, tenTH, true);
            th = findIdByName(tenTH);
        }
        return th;
    }
    public ThuongHieu addOrUpdate(String tenTH){
        ThuongHieu th = findIdByName(tenTH);
        if(th == null){
            String ADD_SQL = "INSERT INTO ThuongHieu (Ma, Ten, TrangThai) VALUES(?,?,?)";
            String ma = "TH" + System.currentTimeMillis();
            XJdbc.executeUpdate(ADD_SQL, ma, tenTH, true);
            th = findIdByName(tenTH);
        } else {
           String UPDATE_NKTT = "update ThuongHieu set Ten = ?, TrangThai =? where ID = ?";  
           XJdbc.executeUpdate(UPDATE_NKTT, tenTH, true, th.getId());
        }
        return th;
    }
        public String getNextMa() {
            String sql = "SELECT MAX(Ma) FROM ThuongHieu";
            String lastMa = (String) XJdbc.getValue(sql); // vd: MS10
            if (lastMa == null) return "TH1";
            int so = Integer.parseInt(lastMa.replace("TH", ""));
            return "TH" + (so + 1);
        }
        
        private String generateNewMa() {
            try {
                String sql = "SELECT MAX(Ma) FROM ThuongHieu WHERE Ma LIKE 'TH%'";
                String lastMa = (String) XJdbc.getValue(sql);

                if (lastMa == null) {
                    return "TH01"; // chưa có dữ liệu
                }

                // Tách phần số ra (bỏ "MS")
                int number = Integer.parseInt(lastMa.replace("TH", ""));
                return "TH" + (number + 1);

            } catch (Exception e) {
                e.printStackTrace();
                return "TH01"; // fallback
            }
        }
}
