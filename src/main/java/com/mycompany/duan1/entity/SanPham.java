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
public class SanPham {
    private int id;
    private String ma;
    private String ten;
    private int idLoaiSanPham;
    private int idThuongHieu;
    private boolean trangThai;
    
    private String loaiSanPham;
    private String thuongHieu;
    private String tenLSP;
    private String tenThuongHieu;
}
