package com.mycompany.duan1.entity;



import java.sql.Date;

public class KhuyenMaiModel {
    private int id;
    private String tenKM;
    private String moTa;
    private int phanTramGiam;
    private Date ngayBatDau;
    private Date ngayKetThuc;
    private boolean trangThai;

    public KhuyenMaiModel() {}

    public KhuyenMaiModel(int id, String tenKM, String moTa, int phanTramGiam, Date ngayBatDau, Date ngayKetThuc, boolean trangThai) {
        this.id = id;
        this.tenKM = tenKM;
        this.moTa = moTa;
        this.phanTramGiam = phanTramGiam;
        this.ngayBatDau = ngayBatDau;
        this.ngayKetThuc = ngayKetThuc;
        this.trangThai = trangThai;
    }

    // Getters and Setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getTenKM() { return tenKM; }
    public void setTenKM(String tenKM) { this.tenKM = tenKM; }
    public String getMoTa() { return moTa; }
    public void setMoTa(String moTa) { this.moTa = moTa; }
    public int getPhanTramGiam() { return phanTramGiam; }
    public void setPhanTramGiam(int phanTramGiam) { this.phanTramGiam = phanTramGiam; }
    public Date getNgayBatDau() { return ngayBatDau; }
    public void setNgayBatDau(Date ngayBatDau) { this.ngayBatDau = ngayBatDau; }
    public Date getNgayKetThuc() { return ngayKetThuc; }
    public void setNgayKetThuc(Date ngayKetThuc) { this.ngayKetThuc = ngayKetThuc; }
    public boolean isTrangThai() { return trangThai; }
    public void setTrangThai(boolean trangThai) { this.trangThai = trangThai; }
}