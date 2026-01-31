/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.duan1.DAO;

import com.mycompany.duan1.entity.KichThuoc;
import com.mycompany.duan1.util.XJdbc;
import com.mycompany.duan1.util.XQuery;
import java.util.List;

public class KichThuocDAO {
//    String FIND_ALL = "select * from KichThuoc where TrangThai = 1";
    String FIND_ALL = "select * from KichThuoc";
    String ADD_SQL = "insert into KichThuoc (Ma, Ten, TrangThai) values(?,?,?)";
    String DELETE_SOFT = "Delete from KichThuoc WHERE ID=?";
    String UPDATE_SQL = "update KichThuoc set Ma =?, Ten = ?, TrangThai = ? where ID = ?";
    String FIND_ID_BY_NAME = "select * from KichThuoc where Ten like ?";
    String FIND_ID_BY_MA = "select * from KichThuoc where Ma = ?";
    public List<KichThuoc> getAll(){
        return XQuery.getBeanList(KichThuoc.class, FIND_ALL);
    }
    
    public KichThuoc findIdByName(String Ten){
        return XQuery.getSingleBean(KichThuoc.class, FIND_ID_BY_NAME, Ten);
    }
    
    public KichThuoc findIdByMa(String ma){
        return XQuery.getSingleBean(KichThuoc.class, FIND_ID_BY_MA, ma);
    }
    
    public KichThuoc add(KichThuoc e){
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
    public KichThuoc update(KichThuoc e){
        Object[] values = {
            e.getMa(),
            e.getTen(),
            e.isTrangThai(),
            e.getId()
        };
        XJdbc.executeUpdate(UPDATE_SQL, values);
        return e;
    }
    public KichThuoc addIfNotExist(String tenKT){
        KichThuoc kc = findIdByName(tenKT);
        if(kc == null){
            String ADD_NKTT = "INSERT INTO KichThuoc (Ma, Ten, TrangThai) VALUES (?, ?, ?)";
            String ma = "KC" + System.currentTimeMillis();
            XJdbc.executeUpdate(ADD_NKTT, ma, tenKT, true);
            kc = findIdByName(tenKT);
        }
        return kc;
    }
        public KichThuoc addOrUpdate(String tenKT){
        KichThuoc kc = findIdByName(tenKT);
        if(kc == null){
            String ADD_NKTT = "INSERT INTO KichThuoc (Ma, Ten, TrangThai) VALUES (?, ?, ?)";
            String ma = "KC" + System.currentTimeMillis();
            XJdbc.executeUpdate(ADD_NKTT, ma, tenKT, true);
            kc = findIdByName(tenKT);
        } else {
            String UPDATE_NKTT = "update KichThuoc set Ten = ?, TrangThai = ? where ID = ?";
            XJdbc.executeUpdate(UPDATE_NKTT, tenKT, true, kc.getId());
        }
        return kc;
    }
        public String getNextMa() {
        String sql = "SELECT MAX(Ma) FROM KichThuoc";
        String lastMa = (String) XJdbc.getValue(sql); // vd: MS10
        if (lastMa == null) return "KT1";
        int so = Integer.parseInt(lastMa.replace("KT", ""));
        return "KT" + (so + 1);
    }

        private String generateNewMa() {
            try {
                String sql = "SELECT MAX(Ma) FROM KichThuoc WHERE Ma LIKE 'KT%'";
                String lastMa = (String) XJdbc.getValue(sql);

                if (lastMa == null) {
                    return "KT01"; // chưa có dữ liệu
                }

                // Tách phần số ra (bỏ "MS")
                int number = Integer.parseInt(lastMa.replace("KT", ""));
                return "KT" + (number + 1);

            } catch (Exception e) {
                e.printStackTrace();
                return "KT01"; // fallback
            }
        }
}
