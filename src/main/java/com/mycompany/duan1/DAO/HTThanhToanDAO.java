
package com.mycompany.duan1.DAO;

import com.mycompany.duan1.entity.HTThanhToan;
import com.mycompany.duan1.util.XQuery;
import java.util.List;


public class HTThanhToanDAO {
    String Get_All = "select * from HinhThucThanhToan";
    String findIdByName = "select * from HinhThucThanhToan where TenHTTT = ?";
    public List<HTThanhToan> getAll(){
        return XQuery.getBeanList(HTThanhToan.class, Get_All);
    }
    public HTThanhToan findIdByName(String TenHTTT){
        return XQuery.getSingleBean(HTThanhToan.class, findIdByName, TenHTTT);
    }
}
