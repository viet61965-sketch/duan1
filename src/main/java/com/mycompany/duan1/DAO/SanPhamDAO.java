
package com.mycompany.duan1.DAO;

import com.mycompany.duan1.entity.SanPham;
import com.mycompany.duan1.entity.ThuongHieu;
import com.mycompany.duan1.util.XJdbc;
import com.mycompany.duan1.util.XQuery;
import java.util.List;
import com.mycompany.duan1.DAO.ThuongHieuDAO;
import com.mycompany.duan1.entity.LoaiSanPham;
public class SanPhamDAO {
    String GET_ALL = "select * from SanPham";
    String FIND_ID_BY_NAME = "select * from SanPham where Ten = ?";
    String ADD_SQL = "INSERT INTO SanPham (Ma, Ten, IdLoaiSanPham, IdThuongHieu, TrangThai) VALUES(?,?,?,?,?)";
    String LAY_TENTT = "select sp.ID, sp.Ma, sp.Ten, lsp.Ten as tenLSP, th.Ten as tenThuongHieu, sp.TrangThai from SanPham as sp \n" +
"join LoaiSanPham as lsp on sp.IdLoaiSanPham = lsp.ID\n" +
"join ThuongHieu as th on sp.IdThuongHieu = th.ID";
    String UPDATE_SQL = "update SanPham set Ma =?, Ten = ?, IdLoaiSanPham = ?, IdThuongHieu = ?, TrangThai = ? where ID = ?";
    String DELETE_SQL = "delete from SanPham where ID = ?";
    String TIM_KIEM = 
                  "select sp.ID, sp.Ma, sp.Ten, lsp.Ten as tenLSP, th.Ten as tenThuongHieu, sp.TrangThai from SanPham as sp \n" +
"join LoaiSanPham as lsp on sp.IdLoaiSanPham = lsp.ID\n" +
"join ThuongHieu as th on sp.IdThuongHieu = th.ID " +
                  "WHERE sp.Ten LIKE ?";
    public List<SanPham> getAll(){
        return XQuery.getBeanList(SanPham.class, GET_ALL);
    }
    
    public SanPham findIdByName(String Ten){
        return XQuery.getSingleBean(SanPham.class, FIND_ID_BY_NAME, Ten);
    }
    
    public List<SanPham> layTenTT(){
        return XQuery.getBeanList(SanPham.class, LAY_TENTT);
    }
    
    public SanPham update(SanPham e){
        Object[] values = {
            e.getMa(),
            e.getTen(),
            e.getIdLoaiSanPham(),
            e.getIdThuongHieu(),
            e.isTrangThai(),
            e.getId()
        };
        XJdbc.executeUpdate(UPDATE_SQL, values);
        return e;
    }
    
    public SanPham add(SanPham e){
        Object[] values  = {
            e.getMa(),
            e.getTen(),
            e.getIdLoaiSanPham(),
            e.getIdThuongHieu(),
            e.isTrangThai(),
        };
        XJdbc.executeUpdate(ADD_SQL, values);
        return e;
    }
    
    public SanPham delete(SanPham e){
        Object[] values = {
            e.getId()
        };
        XJdbc.executeUpdate(DELETE_SQL, values);
        return e;
    }
    
    public List<SanPham> findByName(String key){
        String [] values = {
            "%" + key + "%"
        };
        return XQuery.getBeanList(SanPham.class, TIM_KIEM, values);
    }
    
    private ThuongHieuDAO thuongHieuDAO;
    private LoaiSanPhamDAO loaiThuocTinhDAO;
    public SanPhamDAO() {
        this.thuongHieuDAO = new ThuongHieuDAO();
        this.loaiThuocTinhDAO = new LoaiSanPhamDAO();
    }
    public SanPham addIfNotExist(String tenSP, String tenTH, String tenLSP){
        thuongHieuDAO = new ThuongHieuDAO();
        loaiThuocTinhDAO = new LoaiSanPhamDAO();
        SanPham sp = findIdByName(tenSP);
        if(sp == null){
            
            // 1. Tìm hoặc thêm mới Thương Hiệu
            ThuongHieu th = thuongHieuDAO.addIfNotExist(tenTH);
            
            // 2. Tìm hoặc thêm mới Loại Sản Phẩm
            LoaiSanPham ltt = loaiThuocTinhDAO.addIfNotExist(tenLSP);
            
            String AddIfNotExists = "INSERT INTO SanPham (Ma, Ten, IdLoaiSanPham, IdThuongHieu, TrangThai) VALUES(?,?,?,?,?)";
            String maSP = generateMaSP();
            XJdbc.executeUpdate(AddIfNotExists, maSP, tenSP, ltt.getId(), th.getId(), true);
            sp = findIdByName(tenSP);
        }
        return sp;
    }
    
    public String generateMaSP() {
    String sql = "SELECT COUNT(*) FROM SanPham";
    int count = ((Number) XJdbc.getValue(sql)).intValue();
    return String.format("SP%d", count + 1);
}

    
    
    public SanPham addOrUpdate(String tenSP, String tenTH, String tenLSP){
      SanPham sp = findIdByName(tenSP);
      if(sp == null){
            // 1. Tìm hoặc thêm mới Thương Hiệu
            ThuongHieu th = thuongHieuDAO.addOrUpdate(tenTH);
            
            // 2. Tìm hoặc thêm mới Loại Sản Phẩm
            LoaiSanPham ltt = loaiThuocTinhDAO.addOrUpdate(tenLSP);
            
            String AddIfNotExists = "INSERT INTO SanPham (Ma, Ten, IdLoaiSanPham, IdThuongHieu, TrangThai) VALUES(?,?,?,?,?)";
            String maSP = generateMaSP();
            XJdbc.executeUpdate(AddIfNotExists, maSP, tenSP, ltt.getId(), th.getId(), true);
            sp = findIdByName(tenSP);
      } else {
          ThuongHieu th = thuongHieuDAO.addOrUpdate(tenTH);
          LoaiSanPham ltt = loaiThuocTinhDAO.addOrUpdate(tenLSP);
          String UPDATE_NKTT = "update SanPham set Ten = ?, IdLoaiSanPham = ?, IdThuongHieu = ?, TrangThai = ? where ID = ?";
          XJdbc.executeUpdate(UPDATE_NKTT, tenSP, ltt.getId(), th.getId(), true, sp.getId());
      }
      return sp;
    }
//    
//    public void updateSP(int idSanPham, String tenSP, int idLoaiSanPham, int idThuongHieu, boolean trangThai) {
//    String sql = "UPDATE SanPham SET Ten=?, IdLoaiSanPham=?, IdThuongHieu=?, TrangThai=? WHERE ID=?";
//    XJdbc.executeUpdate(sql, tenSP, idLoaiSanPham, idThuongHieu, trangThai, idSanPham);
//}

    
        public boolean capNhatSoLuongSauKhiBan(String maSP, int soLuongBan) {
        String sql = "UPDATE SPChiTiet SET SoLuongTon = SoLuongTon - ? WHERE MaSPCT = ?";
        try {
            int result = XJdbc.executeUpdate(sql, soLuongBan, maSP);
            return result > 0;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }
        
                    public SanPham findByMa(String ma) {
                String sql = "SELECT * FROM SanPham WHERE Ma = ?";
                List<SanPham> list = XQuery.getBeanList(SanPham.class, sql, ma);
                return list.isEmpty() ? null : list.get(0);
            }

            public SanPham findByTen(String ten) {
                String sql = "SELECT * FROM SanPham WHERE Ten = ?";
                List<SanPham> list = XQuery.getBeanList(SanPham.class, sql, ten);
                return list.isEmpty() ? null : list.get(0);
            }
                    public String getNextMaSP() {
            String sql = "SELECT MAX(Ma) FROM SanPham";
            String lastMa = XJdbc.getValue(sql); // vd: SP10
            if (lastMa == null) {
                return "SP1";
            }
            int so = Integer.parseInt(lastMa.replace("SP", ""));
            return "SP" + (so + 1);
}
        private String generateNewMaSP() {
            try {
                String sql = "SELECT MAX(Ma) FROM SanPham WHERE Ma LIKE 'SP%'";
                String lastMa = (String) XJdbc.getValue(sql);

                if (lastMa == null) {
                    return "SP1"; // chưa có dữ liệu
                }

                int number = Integer.parseInt(lastMa.replace("SP", ""));
                return "SP" + (number + 1);

            } catch (Exception e) {
                e.printStackTrace();
                return "SP1"; // fallback
            }
        }

}
