/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.duan1.entity;

import java.math.BigDecimal;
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

/**
 *
 * @author ZenBook
 */
public class SanPhamChiTietView {


        private int id;
        private String maSPCT;
        private String tenSP;
        private String mauSac;
        private String kichCo;
        private int soLuongTon;
        private BigDecimal donGia;
        private int giamGia;

        // Getter và Setter theo đúng tên (ví dụ: setMaSPCT(String maSPCT))
    

}
