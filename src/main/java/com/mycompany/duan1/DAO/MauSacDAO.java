/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.duan1.DAO;

import com.mycompany.duan1.entity.MauSac;
import com.mycompany.duan1.util.XJdbc;
import com.mycompany.duan1.util.XQuery;
import java.util.List;

public class MauSacDAO {
//    String FIND_ALL = "select * from MauSac where TrangThai = 1";
    String FIND_ALL = "select * from MauSac";
    String ADD_SQL = "insert into MauSac (Ma, Ten, TrangThai) values(?,?,?)";
    String DELETE_SOFT = "DELETE from MauSac WHERE ID=?";
    String UPDATE_SQL = "UPDATE MauSac SET Ten=?, TrangThai=? WHERE ID=?";
    String FIND_ID_BY_NAME = "select * from MauSac where Ten = ?";
    String FIND_ID_BY_MA = "select * from MauSac where Ma = ?";
    public List<MauSac> getAll(){
        return XQuery.getBeanList(MauSac.class, FIND_ALL);
    }
    
    public MauSac findIdByName(String Ten){
        return XQuery.getSingleBean(MauSac.class, FIND_ID_BY_NAME, Ten);
    }
    
    public MauSac findIdByMa(String ma){
        return XQuery.getSingleBean(MauSac.class, FIND_ID_BY_MA, ma);
    }
    
    public MauSac add(MauSac e){
        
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
    public MauSac update(MauSac e){
        Object[] values = {
            e.getTen(),
            e.isTrangThai(),
            e.getId()
        };
        XJdbc.executeUpdate(UPDATE_SQL, values);
        return e;
    }
    public MauSac addIfNotExist(String tenMau){
        MauSac ms = findIdByName(tenMau);
        if(ms == null){
            String ADD_NKTT = "INSERT INTO MauSac (Ma, Ten, TrangThai) VALUES (?, ?, ?)";
            String ma = "MS" + System.currentTimeMillis();
            XJdbc.executeUpdate(ADD_NKTT, ma, tenMau, true);
            ms = findIdByName(tenMau);
        }
        return ms;
    }
     public MauSac addOrUpdate(String tenMauSac){
        MauSac ms = findIdByName(tenMauSac);
        if(ms == null){
            String ADD_NKTT = "INSERT INTO MauSac (Ma, Ten, TrangThai) VALUES (?, ?, ?)";
            String ma = "MS" + System.currentTimeMillis();
            XJdbc.executeUpdate(ADD_NKTT, ma, tenMauSac, true);
            ms = findIdByName(tenMauSac);
            } else {
                String UPDATE_NKTT = "update MauSac set Ten = ?, TrangThai = ? where ID = ?";
                XJdbc.executeUpdate(UPDATE_NKTT, tenMauSac, true, ms.getId());
            }
        return ms;
        }
     public String getNextMa() {
            String sql = "SELECT MAX(Ma) FROM MauSac";
            String lastMa = (String) XJdbc.getValue(sql); // vd: MS10
            if (lastMa == null) return "MS1";
            int so = Integer.parseInt(lastMa.replace("MS", ""));
            return "MS" + (so + 1);
        }

        private String generateNewMa() {
            try {
                String sql = "SELECT MAX(Ma) FROM MauSac WHERE Ma LIKE 'MS%'";
                String lastMa = (String) XJdbc.getValue(sql);

                if (lastMa == null) {
                    return "MS01"; // chưa có dữ liệu
                }

                // Tách phần số ra (bỏ "MS")
                int number = Integer.parseInt(lastMa.replace("MS", ""));
                return "MS" + (number + 1);

            } catch (Exception e) {
                e.printStackTrace();
                return "MS01"; // fallback
            }
        }

}
