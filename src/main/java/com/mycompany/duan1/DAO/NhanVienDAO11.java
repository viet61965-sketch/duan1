/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.duan1.DAO;

import com.mycompany.duan1.entity.NhanVien;
import com.mycompany.duan1.util.XQuery;
import java.util.List;

public class NhanVienDAO11 {
    String Get_All = "select * from NhanVien";
    String findIdByName = "select * from NhanVien where Ten = ?";
    String findById = "select * from NhanVien where MaNV = ?";
    public List<NhanVien> getAll(){
        return XQuery.getBeanList(NhanVien.class, Get_All);
    }
    public NhanVien findIdByName (String Ten){
        return XQuery.getSingleBean(NhanVien.class, findIdByName, Ten);
    }
    public NhanVien findById (String Ma){
        return XQuery.getSingleBean(NhanVien.class, findById, Ma);
    }
}
