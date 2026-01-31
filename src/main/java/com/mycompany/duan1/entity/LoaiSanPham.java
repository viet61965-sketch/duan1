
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
public class LoaiSanPham {
    private int id;
    private String Ma;
    private String Ten;
    private boolean trangThai;
    
//    @Override
//    public String toString(){
//        return this.Ten;
//    }
}
