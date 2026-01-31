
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
public class HoaDonChiTiet {
    private int id;
    private int idHoaDon;
    private int idSPCT;
    private int soLuong;
    private double donGia;
    private boolean trangThai;
    
    private String maHoaDon;
    private String tenSP;
    private String MaHDCT;
    private String maSP;
    private int phanTramGiam;
    public double getThanhTien(){
        return donGia * soLuong;
    }
}
