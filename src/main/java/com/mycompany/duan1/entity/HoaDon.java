
package com.mycompany.duan1.entity;


import java.math.BigDecimal;
import java.util.Date;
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
public class HoaDon {
    private Integer id;
    private BigDecimal tongTien;
    private int idKhachHang;
    private int idNhanVien;
    private Date ngayMuaHang;
    private int idHTTT;
    private int idKhuyenMai;
    private boolean trangThai;

    
    private String tenHTTT;      // join từ bảng HinhThucThanhToan
    private String maNhanVien;
    private String tenNhanVien;
    private String maKhachHang;
    private String tenKhachHang;
    private int phanTramGiam;
}
