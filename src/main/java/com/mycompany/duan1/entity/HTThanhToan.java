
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
public class HTThanhToan {
    private int id;
    private String tenHTTT;
    private String moTa;
    private boolean trangThai;
}
