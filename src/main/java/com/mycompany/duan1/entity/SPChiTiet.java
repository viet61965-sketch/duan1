/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.duan1.entity;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@ToString
public class SPChiTiet {
    private int idSPCT;
    private String maSPCT;
    private int idSanPham;
    private int idMauSac;
    private int idKichThuoc;
    private int idKhuyenMai;
   private int giamGia;
    
    private int soLuong;
    private double donGia;
    private boolean trangThai;
    
    private String tenSanPham;
    private String thuongHieu;
    private String loaiSanPham;
    private String mauSac;
    private String kichThuoc;
    private int idThuongHieu;
    private int idLoaiSanPham;
}
