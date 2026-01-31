/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package com.mycompany.duan1.UI;

import com.mycompany.duan1.DAO.KichThuocDAO;
import com.mycompany.duan1.DAO.LoaiSanPhamDAO;
import com.mycompany.duan1.DAO.MauSacDAO;
import com.mycompany.duan1.DAO.SPChiTietDAO;
import com.mycompany.duan1.DAO.SanPhamDAO;
import com.mycompany.duan1.DAO.TTDBDAO;
import com.mycompany.duan1.DAO.ThuongHieuDAO;
import com.mycompany.duan1.entity.KichThuoc;
import com.mycompany.duan1.entity.LoaiSanPham;
import com.mycompany.duan1.entity.MauSac;
import com.mycompany.duan1.entity.SPChiTiet;
import com.mycompany.duan1.entity.SanPham;
import com.mycompany.duan1.entity.ThuocTinhDacBiet;
import com.mycompany.duan1.entity.ThuongHieu;
import com.mycompany.duan1.panel.BanHangJPanel;
import com.mycompany.duan1.panel.HoaDonJPanel;
import com.mycompany.duan1.panel.KhachHangPanel;
import com.mycompany.duan1.panel.KhuyenMai;
import com.mycompany.duan1.panel.NhanVienPanel;
import com.mycompany.duan1.panel.SanPhamJPanel;
import com.mycompany.duan1.panel.TestHoaDonJPanel;
import java.awt.Color;
import java.util.List;
import javax.swing.ButtonGroup;
import javax.swing.DefaultComboBoxModel;
import javax.swing.ImageIcon;
import javax.swing.JComboBox;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTabbedPane;
import javax.swing.table.DefaultTableModel;

/**
 *
 * @author nvq08
 */
public class MainJframe extends javax.swing.JFrame {
//private boolean isSubMenuSPOpen = false;
private MauSacDAO mauSacDAO;
private KichThuocDAO kichThuocDAO;
private LoaiSanPhamDAO loaiSanPhamDAO;
private SPChiTietDAO spctdao;
private ThuongHieuDAO thuongHieuDAO;
private SanPhamDAO sanPhamDAO;
private TTDBDAO ttdbdao;
private int index  = -1;
private int selectedSanPhamId = -1;
private BanHangJPanel banHangPanel = new BanHangJPanel();
    public MainJframe() {
        initComponents();
        this.setLocationRelativeTo(null);
//        pnlSubSanPham.setVisible(false);
        ButtonGroup group = new ButtonGroup();
        group.add(rdo_MauSac);
        group.add(rdo_KichThuoc);
        group.add(rdo_LoaiSanPham);
        group.add(rdo_ThuongHieu);
        //Đặt mặc định là bảng Màu Sắc
        rdo_MauSac.setSelected(true);
        mauSacDAO = new MauSacDAO();
        loaiSanPhamDAO = new LoaiSanPhamDAO();
        kichThuocDAO = new KichThuocDAO();
        spctdao = new SPChiTietDAO();
        sanPhamDAO = new SanPhamDAO();
        thuongHieuDAO = new ThuongHieuDAO();
        ttdbdao = new TTDBDAO();
        //Load Table ThuocTinh
        DefaultTableModel modelThuocTinh = new DefaultTableModel();
        modelThuocTinh.addColumn("Id");
        modelThuocTinh.addColumn("Mã Thuộc Tính");
        modelThuocTinh.addColumn("Tên Thuộc Tính");
        modelThuocTinh.addColumn("Trạng Thái");
        fillTable(1);
        //Load Table SanPhamCT
        DefaultTableModel modelSanPham = new DefaultTableModel();
        
        modelSanPham.addColumn("Id");
        modelSanPham.addColumn("Mã SPCT");
        modelSanPham.addColumn("Tên SPCT");
        modelSanPham.addColumn("Thương Hiệu");
        modelSanPham.addColumn("Loại Sản Phẩm");
        modelSanPham.addColumn("Màu Sắc");
        modelSanPham.addColumn("Kích Cỡ");
        modelSanPham.addColumn("Số Lượng");
        modelSanPham.addColumn("Đơn Giá");
//        modelSanPham.addColumn("MoTa");
        modelSanPham.addColumn("Trạng Thái");
        tbl_SPCT.setModel(modelSanPham);
        fillTableSPCT();
        fillComboBoxKT();
        fillComboBoxMS();
        fillComboBoxTH();
        fillComboBoxTT();
        fillComboBoxTT2();
        fillComboBoxTH2();
        //Load Table SanPham
        DefaultTableModel modelSP = new DefaultTableModel();
        
        modelSP.addColumn("ID");
        modelSP.addColumn("Mã Sản Phẩm");
        modelSP.addColumn("Tên Sản Phẩm");
        modelSP.addColumn("Loại Sản Phẩm");
        modelSP.addColumn("Thương Hiệu");
        modelSP.addColumn("Trạng Thái");
        List<SanPham> sp = sanPhamDAO.layTenTT();
        fillTableSP(sp);
        
        JTabbedPane BangSP;
    }

    private void fillComboBoxKT(){
        cbo_KichCo.removeAllItems();
    List<KichThuoc> kt = kichThuocDAO.getAll();
        for(KichThuoc kichThuoc: kt){
            cbo_KichCo.addItem(kichThuoc.getTen());
        }
    }
    
    private void fillComboBoxMS(){
        cbo_MauSac.removeAllItems();
    List<MauSac> ms = mauSacDAO.getAll();
        for(MauSac mauSac: ms){
            cbo_MauSac.addItem(mauSac.getTen());
        }
    }
    
    private void fillComboBoxTT(){
        cbo_LSP.removeAllItems();
        List<LoaiSanPham> ltt = loaiSanPhamDAO.getAll();
        for(LoaiSanPham loaiThuocTinh: ltt){
            cbo_LSP.addItem(loaiThuocTinh.getTen());
        }
    }
    
    
        private void fillComboBoxTT2(){
            cbo_LSP2.removeAllItems();
        List<LoaiSanPham> lsp = loaiSanPhamDAO.getAll();
        for(LoaiSanPham loaiThuocTinh: lsp){
            cbo_LSP2.addItem(loaiThuocTinh.getTen());
        }
    }
    
    private void fillComboBoxTH(){
        cbo_ThuongHieu.removeAllItems();
    List<ThuongHieu> th = thuongHieuDAO.getAll();
        for(ThuongHieu thuongHieu: th){
            cbo_ThuongHieu.addItem(thuongHieu.getTen());
        }
    }
   
       private void fillComboBoxTH2(){
           cbo_TH.removeAllItems();
    List<ThuongHieu> th = thuongHieuDAO.getAll();
        for(ThuongHieu thuongHieu: th){
            cbo_TH.addItem(thuongHieu.getTen());
        }
    }

       
        private SanPham readFormSanPham(){
            SanPham sp = new SanPham();

            String maSanPham = txt_MaSanPham.getText();
            String tenSanPham = txt_TenSanPham.getText();
            LoaiSanPham lsp = loaiSanPhamDAO.addIfNotExist(cbo_LSP2.getSelectedItem().toString());
            int idLoaiSanPham = lsp.getId();
            
            ThuongHieu th = thuongHieuDAO.addIfNotExist(cbo_TH.getSelectedItem().toString());
            int idThuongHieu = th.getId();
            boolean trangThai = rdo_DangSXSP.isSelected();
            
            if( tenSanPham.isEmpty()){
                JOptionPane.showMessageDialog(this, "Vui lòng nhập đủ thông tin!");
                return null;
            }
            
            
            sp.setMa(maSanPham);
            sp.setTen(tenSanPham);
//            sp.setTenLSP(lsp);
//            sp.setTenThuongHieu(thuongHieu);
            sp.setTrangThai(trangThai);
            sp.setIdLoaiSanPham(idLoaiSanPham);
            sp.setIdThuongHieu(idThuongHieu);
            return sp;
        }
        
            private SanPham readFormSanPhamUP(){
            SanPham sp = new SanPham();
            int id = Integer.parseInt(txt_IDSanPham.getText());
            String maSanPham = txt_MaSanPham.getText();
            String tenSanPham = txt_TenSanPham.getText();
            LoaiSanPham lsp = loaiSanPhamDAO.addIfNotExist(cbo_LSP2.getSelectedItem().toString());
            int idLoaiSanPham = lsp.getId();
            
            ThuongHieu th = thuongHieuDAO.addIfNotExist(cbo_TH.getSelectedItem().toString());
            int idThuongHieu = th.getId();
            boolean trangThai = rdo_DangSXSP.isSelected();
             
            if(maSanPham.isEmpty() || tenSanPham.isEmpty()){
                JOptionPane.showMessageDialog(this, "Vui lòng nhập đủ thông tin!");
                return null;
            }
            
            
            sp.setId(id);
            sp.setMa(maSanPham);
            sp.setTen(tenSanPham);
            sp.setIdLoaiSanPham(idLoaiSanPham);
            sp.setIdThuongHieu(idThuongHieu);
            sp.setTrangThai(trangThai);
//            sp.setIdLoaiSanPham(ltt.getId());
//            sp.setIdThuongHieu(th.getId());
            return sp;
        }
            
    private void loadPanel(JPanel panel){
        pnlContent.removeAll();
        pnlContent.add(panel);
        pnlContent.revalidate();
        pnlContent.repaint();
    }
        private void fillTable(int type){
        DefaultTableModel modelThuocTinh = (DefaultTableModel) tbl_ThuocTinh.getModel();
        modelThuocTinh.setRowCount(0);
        if(type == 1){
            List<MauSac> ms = mauSacDAO.getAll();
                for(MauSac mauSac: ms){
                    modelThuocTinh.addRow(new Object[]{
                        mauSac.getId(),
                        mauSac.getMa(),
                        mauSac.getTen(),
                        mauSac.isTrangThai() ? "Đang sản xuất" : "Ngừng sản xuất"
                    });
                }
            } else if (type == 2){
                List<KichThuoc> kt = kichThuocDAO.getAll();
                for(KichThuoc kichThuoc: kt){
                    modelThuocTinh.addRow(new Object[]{
                        kichThuoc.getId(),
                        kichThuoc.getMa(),
                        kichThuoc.getTen(),
                        kichThuoc.isTrangThai() ? "Đang sản xuất" : "Ngừng sản xuất"
                    });
                }
            } else if(type == 3){
                List<LoaiSanPham> lsp = loaiSanPhamDAO.getAll();
                for(LoaiSanPham loaiThuocTinh: lsp){
                    modelThuocTinh.addRow(new Object[]{
                        loaiThuocTinh.getId(),
                        loaiThuocTinh.getMa(),
                        loaiThuocTinh.getTen(),
                        loaiThuocTinh.isTrangThai() ? "Đang sản xuất" : "Ngừng sản xuất"
                    });
                }
            } else if(type == 4){
                List<ThuongHieu> th = thuongHieuDAO.getAll();
                for(ThuongHieu thuongHieu: th){
                    modelThuocTinh.addRow(new Object[]{
                        thuongHieu.getId(),
                        thuongHieu.getMa(),
                        thuongHieu.getTen(),
                        thuongHieu.isTrangThai() ? "Đang sản xuất" : "Ngừng sản xuất"
                    });
                }
            }
        }
        
        //FillTableSP
        
        private void fillTableSP(List<SanPham> sp){
            DefaultTableModel modelSP = (DefaultTableModel) tbl_BangSP.getModel();
            modelSP.setRowCount(0);
            
            for(SanPham sanPham: sp){
                modelSP.addRow(new Object[]{
                    sanPham.getId(),
                    sanPham.getMa(),
                    sanPham.getTen(),
//                    ttdbdao.layTenTT(sanPham.getTenThuocTinh()).getTenThuocTinh(),
                    loaiSanPhamDAO.findIdByName(sanPham.getTenLSP()).getTen(),
                    thuongHieuDAO.findIdByName(sanPham.getTenThuongHieu()).getTen(),
//                    sanPham.getTenLSP(),
//                    sanPham.getTenThuongHieu(),
                    sanPham.isTrangThai() ? "Đang Sản Xuất" : "Ngừng Sản Xuất"
                });
            }
        }
        
        //FillTable SPCT&
        private void fillTableSPCT(){
            DefaultTableModel modelSanPham = (DefaultTableModel) tbl_SPCT.getModel();
            modelSanPham.setRowCount(0);
            List<SPChiTiet> ct = spctdao.getAll();
            for(SPChiTiet spct: ct){
                modelSanPham.addRow(new Object[]{
                    spct.getIdSPCT(),
                    spct.getMaSPCT(),
                    sanPhamDAO.findIdByName(spct.getTenSanPham()).getTen(),
                    thuongHieuDAO.findIdByName(spct.getThuongHieu()).getTen(),
                    loaiSanPhamDAO.findIdByName(spct.getLoaiSanPham()).getTen(),
                    mauSacDAO.findIdByName(spct.getMauSac()).getTen(),
                    kichThuocDAO.findIdByName(spct.getKichThuoc()).getTen(),
                    spct.getSoLuong(),
                    spct.getDonGia(),
                    spct.isTrangThai() ? "Đang sản xuất" : "Ngừng sản Xuất"
                });
            }
        }
        
        //ReadForm Thuộc Tính
        private MauSac readFormMS() {
            String ma = txt_Ma.getText().trim();
            String ten = txt_Ten.getText().trim();
            boolean trangThai = rdo_DangSX.isSelected();

            if (ten.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Vui lòng nhập đầy đủ tên màu sắc!");
                return null;
            }

            MauSac ms = new MauSac();
            ms.setMa(ma);
            ms.setTen(ten);
            ms.setTrangThai(trangThai);
            return ms;
        }
        private KichThuoc readFormKT() {
        String ma = txt_Ma.getText().trim();
        String ten = txt_Ten.getText().trim();
        boolean trangThai = rdo_DangSX.isSelected();

    if (ten.isEmpty()) {
        JOptionPane.showMessageDialog(this, "Vui lòng nhập đầy đủ tên kích thước!");
        return null;
    }

    KichThuoc kt = new KichThuoc();
    kt.setMa(ma);
    kt.setTen(ten);
    kt.setTrangThai(trangThai);
    return kt;
}
        private LoaiSanPham readFormLTT() {
    String ma = txt_Ma.getText().trim();
    String ten = txt_Ten.getText().trim();
    boolean trangThai = rdo_DangSX.isSelected();

    if (ten.isEmpty()) {
        JOptionPane.showMessageDialog(this, "Vui lòng nhập đầy đủ tên loại sản phẩm!");
        return null;
    }

    LoaiSanPham lsp = new LoaiSanPham();
    lsp.setMa(ma);
    lsp.setTen(ten);
    lsp.setTrangThai(trangThai);
    return lsp;
}
        private ThuongHieu readFormTH() {
    String ma = txt_Ma.getText().trim();
    String ten = txt_Ten.getText().trim();
    boolean trangThai = rdo_DangSX.isSelected();

    if (ten.isEmpty()) {
        JOptionPane.showMessageDialog(this, "Vui lòng nhập đầy đủ tên thương hiệu!");
        return null;
    }

    ThuongHieu th = new ThuongHieu();
    th.setMa(ma);
    th.setTen(ten);
    th.setTrangThai(trangThai);
    return th;
}
        
        private ThuongHieu readFormTHUp(){
            ThuongHieu th = new ThuongHieu();
            if(th == null){
                JOptionPane.showMessageDialog(this, "Vui lòng chọn và cập nhật thương hiệu!");
                return null;
            }
            th.setId(Integer.parseInt(txt_ID.getText()));
            th.setMa(txt_Ma.getText());
            th.setTen(txt_Ten.getText());
            th.setTrangThai(rdo_DangSX.isSelected());
            return th;
        }
        
        
        private MauSac readFormMSUp(){

            MauSac ms = new MauSac();
            if(ms == null){
                JOptionPane.showMessageDialog(this, "Vui lòng chọn và nhập màu sắc!");
                return null;
            }
            ms.setId(Integer.parseInt(txt_ID.getText()));
            ms.setMa(txt_Ma.getText());
            ms.setTen(txt_Ten.getText());
            ms.setTrangThai(rdo_DangSX.isSelected());
            return ms;
        }
        
        private KichThuoc readFormKTUp(){
            KichThuoc kt = new KichThuoc();
            if(kt == null){
                JOptionPane.showMessageDialog(this, "Vui lòng chọn và nhập kích thước!");
                return null;
            }
            kt.setId(Integer.parseInt(txt_ID.getText()));
            kt.setMa(txt_Ma.getText());
            kt.setTen(txt_Ten.getText());
            kt.setTrangThai(rdo_DangSX.isSelected());
            return kt;
        }
        private LoaiSanPham readFormLTTUp(){
            LoaiSanPham lsp = new LoaiSanPham();
            if(lsp == null){
                JOptionPane.showMessageDialog(this, "Vui lòng chọn và nhập loại sản phẩm!");
                return null;
            }
            lsp.setId(Integer.parseInt(txt_ID.getText()));
            lsp.setMa(txt_Ma.getText());
            lsp.setTen(txt_Ten.getText());
            lsp.setTrangThai(rdo_DangSX.isSelected());
            return lsp;
        }
        //ReadForm Sản Phẩm
        private SPChiTiet readFormSPKhongID() {
    String maSPCT = txt_MaSPCT.getText().trim();
    String donGiaText = txt_DonGia.getText().trim();
    String soLuongText = txt_SoLuong.getText().trim();
//    String moTa = txt_MoTa.getText().trim();

    // 🔍 Check trống
    if (maSPCT.isEmpty() || donGiaText.isEmpty() || soLuongText.isEmpty()) {
        JOptionPane.showMessageDialog(this, "Vui lòng nhập đầy đủ Mã SPCT, Đơn giá, Số lượng và Mô tả!");
        return null;
    }

    // 🔍 Check số hợp lệ
    float donGia;
    int soLuong;
    try {
        donGia = Float.parseFloat(donGiaText);
        if (donGia < 0) throw new NumberFormatException();
    } catch (NumberFormatException e) {
        JOptionPane.showMessageDialog(this, "Đơn giá phải là số dương hợp lệ!");
        return null;
    }

    try {
        soLuong = Integer.parseInt(soLuongText);
        if (soLuong < 0) throw new NumberFormatException();
    } catch (NumberFormatException e) {
        JOptionPane.showMessageDialog(this, "Số lượng phải là số nguyên dương!");
        return null;
    }

    boolean trangThai = rdo_Dang.isSelected();

    // 🔁 Thêm hoặc lấy ID từ các combobox
    MauSac ms = mauSacDAO.addIfNotExist(cbo_MauSac.getSelectedItem().toString().trim());
    int idMauSac = ms.getId();

    KichThuoc kc = kichThuocDAO.addIfNotExist(cbo_KichCo.getSelectedItem().toString().trim());
    int idKichThuoc = kc.getId();

    SanPham sp = sanPhamDAO.addIfNotExist(
        txt_TenSP.getText().trim(),
        cbo_ThuongHieu.getSelectedItem().toString().trim(),
        cbo_LSP.getSelectedItem().toString().trim()
    );
    int idSanPham = sp.getId();

//    ThuocTinhDacBiet ttdb = ttdbdao.addOrUpdate(txt_MoTa.getText());
    // Thêm mô tả
//    ThuocTinhDacBiet ttdb = new ThuocTinhDacBiet();
//    ttdb.setIdSanPham(idSanPham);
//    ttdb.setTenThuocTinh("Mô tả: ");
//    ttdb.setMoTa(moTa);
//    ttdb.setTrangThai(true);
//    ttdbdao.addIfNotExist(moTa);

    // Gán vào SPCT
    SPChiTiet spct = new SPChiTiet();
    spct.setMaSPCT(maSPCT);
    spct.setIdSanPham(idSanPham);
    spct.setIdMauSac(idMauSac);
    spct.setIdKichThuoc(idKichThuoc);
    spct.setSoLuong(soLuong);
    spct.setDonGia(donGia);
//    spct.setMoTa(moTa);
    spct.setTrangThai(trangThai);

    return spct;
}

private SPChiTiet readFormSPCoID() {
    String idText = txt_IDSP.getText().trim();
    String maSPCT = txt_MaSPCT.getText().trim();
    String donGiaText = txt_DonGia.getText().trim();
    String soLuongText = txt_SoLuong.getText().trim();
//    String moTa = txt_MoTa.getText().trim();

    // 🔍 Check trống
    if (idText.isEmpty() || maSPCT.isEmpty() || donGiaText.isEmpty() || soLuongText.isEmpty()) {
        JOptionPane.showMessageDialog(this, "Vui lòng nhập đầy đủ thông tin sản phẩm chi tiết!");
        return null;
    }

    int id;
    float donGia;
    int soLuong;

    // 🔍 Check ID
    try {
        id = Integer.parseInt(idText);
    } catch (NumberFormatException e) {
        JOptionPane.showMessageDialog(this, "ID không hợp lệ!");
        return null;
    }

    // 🔍 Check đơn giá
    try {
        donGia = Float.parseFloat(donGiaText);
        if (donGia < 0) throw new NumberFormatException();
    } catch (NumberFormatException e) {
        JOptionPane.showMessageDialog(this, "Đơn giá phải là số dương hợp lệ!");
        return null;
    }

    // 🔍 Check số lượng
    try {
        soLuong = Integer.parseInt(soLuongText);
        if (soLuong < 0) throw new NumberFormatException();
    } catch (NumberFormatException e) {
        JOptionPane.showMessageDialog(this, "Số lượng phải là số nguyên dương!");
        return null;
    }

    boolean trangThai = rdo_Dang.isSelected();

    // 🔁 Tìm ID từ combo
    MauSac ms = mauSacDAO.addIfNotExist(cbo_MauSac.getSelectedItem().toString().trim());
    int idMauSac = ms.getId();

    KichThuoc kc = kichThuocDAO.addIfNotExist(cbo_KichCo.getSelectedItem().toString().trim());
    int idKichThuoc = kc.getId();

    SanPham sp = sanPhamDAO.addOrUpdate(
        txt_TenSP.getText().trim(),
        cbo_ThuongHieu.getSelectedItem().toString().trim(),
        cbo_LSP.getSelectedItem().toString().trim()
    );
    int idSanPham = sp.getId();

    // ✅ Gán vào đối tượng
    SPChiTiet spct = new SPChiTiet();
    spct.setIdSPCT(id);
    spct.setMaSPCT(maSPCT);
    spct.setIdSanPham(idSanPham);
    spct.setIdMauSac(idMauSac);
    spct.setIdKichThuoc(idKichThuoc);
    spct.setSoLuong(soLuong);
//    spct.setMoTa(moTa);
    spct.setDonGia(donGia);
    spct.setTrangThai(trangThai);

    return spct;
}

        private void fillTableSPCTTheoSanPham(int idSanPham) {
    DefaultTableModel model = (DefaultTableModel) tbl_SPCT.getModel();
    model.setRowCount(0);

    List<SPChiTiet> list = spctdao.getByIdSanPham(idSanPham); 
    for (SPChiTiet spct : list) {
        model.addRow(new Object[]{
            spct.getIdSPCT(),
            spct.getMaSPCT(),
            spct.getTenSanPham(),
            spct.getThuongHieu(),
            spct.getLoaiSanPham(),
            spct.getMauSac(),
            spct.getKichThuoc(),
            spct.getSoLuong(),
            spct.getDonGia(),
            spct.isTrangThai() ? "Đang sản xuất" : "Ngừng sản xuất"
        });
    }
}

    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        buttonGroup1 = new javax.swing.ButtonGroup();
        buttonGroup2 = new javax.swing.ButtonGroup();
        buttonGroup3 = new javax.swing.ButtonGroup();
        buttonGroup4 = new javax.swing.ButtonGroup();
        jPanel1 = new javax.swing.JPanel();
        pnlSideBar = new javax.swing.JPanel();
        btn_SanPham = new javax.swing.JButton();
        btn_NhanVien = new javax.swing.JButton();
        btn_HoaDon = new javax.swing.JButton();
        btn_KhachHang = new javax.swing.JButton();
        btn_KhuyenMai = new javax.swing.JButton();
        jLabel1 = new javax.swing.JLabel();
        btn_BanHang = new javax.swing.JButton();
        btn_DangXuat = new javax.swing.JButton();
        pnlContent = new javax.swing.JPanel();
        tp_BangSP = new javax.swing.JTabbedPane();
        jPanel4 = new javax.swing.JPanel();
        jLabel4 = new javax.swing.JLabel();
        txt_IDSanPham = new javax.swing.JTextField();
        jLabel5 = new javax.swing.JLabel();
        txt_MaSanPham = new javax.swing.JTextField();
        jLabel6 = new javax.swing.JLabel();
        txt_TenSanPham = new javax.swing.JTextField();
        jPanel2 = new javax.swing.JPanel();
        rdo_DangSXSP = new javax.swing.JRadioButton();
        rdo_NgungSXSP = new javax.swing.JRadioButton();
        jPanel8 = new javax.swing.JPanel();
        jLabel8 = new javax.swing.JLabel();
        txt_TKSP = new javax.swing.JTextField();
        btn_TimKiem = new javax.swing.JButton();
        jScrollPane2 = new javax.swing.JScrollPane();
        tbl_BangSP = new javax.swing.JTable();
        btn_ThemSanPham = new javax.swing.JButton();
        btn_SuaSanPham = new javax.swing.JButton();
        btn_XoaSanPham = new javax.swing.JButton();
        jLabel9 = new javax.swing.JLabel();
        cbo_LSP2 = new javax.swing.JComboBox<>();
        jLabel10 = new javax.swing.JLabel();
        cbo_TH = new javax.swing.JComboBox<>();
        btn_LamMoiSP = new javax.swing.JButton();
        jPanel5 = new javax.swing.JPanel();
        jPanel3 = new javax.swing.JPanel();
        jLabel2 = new javax.swing.JLabel();
        txt_Ma = new javax.swing.JTextField();
        btn_Them = new javax.swing.JButton();
        btn_CapNhat = new javax.swing.JButton();
        btn_Xoa = new javax.swing.JButton();
        rdo_MauSac = new javax.swing.JRadioButton();
        rdo_KichThuoc = new javax.swing.JRadioButton();
        rdo_LoaiSanPham = new javax.swing.JRadioButton();
        jLabel3 = new javax.swing.JLabel();
        txt_Ten = new javax.swing.JTextField();
        jPanel7 = new javax.swing.JPanel();
        rdo_DangSX = new javax.swing.JRadioButton();
        rdo_NgungSX = new javax.swing.JRadioButton();
        jLable10 = new javax.swing.JLabel();
        txt_ID = new javax.swing.JTextField();
        rdo_ThuongHieu = new javax.swing.JRadioButton();
        btn_LamMoi = new javax.swing.JButton();
        jPanel6 = new javax.swing.JPanel();
        jScrollPane1 = new javax.swing.JScrollPane();
        tbl_ThuocTinh = new javax.swing.JTable();
        jPanel9 = new javax.swing.JPanel();
        jPanel10 = new javax.swing.JPanel();
        jLabel14 = new javax.swing.JLabel();
        txt_IDSP = new javax.swing.JTextField();
        jLabel15 = new javax.swing.JLabel();
        txt_MaSPCT = new javax.swing.JTextField();
        jLabel16 = new javax.swing.JLabel();
        txt_TenSP = new javax.swing.JTextField();
        jLabel17 = new javax.swing.JLabel();
        txt_DonGia = new javax.swing.JTextField();
        jLabel18 = new javax.swing.JLabel();
        txt_SoLuong = new javax.swing.JTextField();
        jLabel19 = new javax.swing.JLabel();
        jLabel20 = new javax.swing.JLabel();
        jLabel21 = new javax.swing.JLabel();
        jLabel22 = new javax.swing.JLabel();
        jLabel23 = new javax.swing.JLabel();
        rdo_Dang = new javax.swing.JRadioButton();
        rdo_Ngung = new javax.swing.JRadioButton();
        cbo_KichCo = new javax.swing.JComboBox<>();
        btn__ThemSP = new javax.swing.JButton();
        btn_UpdateSP = new javax.swing.JButton();
        btn_DeleteSP = new javax.swing.JButton();
        cbo_MauSac = new javax.swing.JComboBox<>();
        cbo_LSP = new javax.swing.JComboBox<>();
        cbo_ThuongHieu = new javax.swing.JComboBox<>();
        btn_LamMoiSPCT = new javax.swing.JButton();
        jPanel11 = new javax.swing.JPanel();
        jScrollPane3 = new javax.swing.JScrollPane();
        tbl_SPCT = new javax.swing.JTable();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jPanel1.setLayout(new java.awt.BorderLayout());

        pnlSideBar.setBackground(new java.awt.Color(51, 204, 255));
        pnlSideBar.setPreferredSize(new java.awt.Dimension(200, 625));
        pnlSideBar.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        btn_SanPham.setBackground(new java.awt.Color(0, 204, 255));
        btn_SanPham.setFont(new java.awt.Font("Segoe UI", 0, 24)); // NOI18N
        btn_SanPham.setForeground(new java.awt.Color(0, 0, 0));
        btn_SanPham.setIcon(new javax.swing.ImageIcon("D:\\DuAn1\\DuAn1\\src\\icon\\features-32px.png")); // NOI18N
        btn_SanPham.setText("Sản Phẩm");
        btn_SanPham.setBorderPainted(false);
        btn_SanPham.setContentAreaFilled(false);
        btn_SanPham.setFocusPainted(false);
        btn_SanPham.setHideActionText(true);
        btn_SanPham.setHorizontalTextPosition(javax.swing.SwingConstants.RIGHT);
        btn_SanPham.setOpaque(true);
        btn_SanPham.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                btn_SanPhamMouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                btn_SanPhamMouseExited(evt);
            }
        });
        btn_SanPham.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn_SanPhamActionPerformed(evt);
            }
        });
        pnlSideBar.add(btn_SanPham, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 160, 200, 50));

        btn_NhanVien.setBackground(new java.awt.Color(0, 204, 255));
        btn_NhanVien.setFont(new java.awt.Font("Segoe UI", 0, 24)); // NOI18N
        btn_NhanVien.setForeground(new java.awt.Color(0, 0, 0));
        btn_NhanVien.setIcon(new javax.swing.ImageIcon("D:\\DuAn1\\DuAn1\\src\\icon\\grouping-32px.png")); // NOI18N
        btn_NhanVien.setText("Nhân Viên");
        btn_NhanVien.setContentAreaFilled(false);
        btn_NhanVien.setOpaque(true);
        btn_NhanVien.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                btn_NhanVienMouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                btn_NhanVienMouseExited(evt);
            }
        });
        btn_NhanVien.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn_NhanVienActionPerformed(evt);
            }
        });
        pnlSideBar.add(btn_NhanVien, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 250, 200, 50));

        btn_HoaDon.setBackground(new java.awt.Color(0, 204, 255));
        btn_HoaDon.setFont(new java.awt.Font("Segoe UI", 0, 24)); // NOI18N
        btn_HoaDon.setForeground(new java.awt.Color(0, 0, 0));
        btn_HoaDon.setIcon(new javax.swing.ImageIcon("D:\\DuAn1\\DuAn1\\src\\icon\\bill-32px.png")); // NOI18N
        btn_HoaDon.setText("Hóa Đơn");
        btn_HoaDon.setBorderPainted(false);
        btn_HoaDon.setContentAreaFilled(false);
        btn_HoaDon.setOpaque(true);
        btn_HoaDon.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                btn_HoaDonMouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                btn_HoaDonMouseExited(evt);
            }
        });
        btn_HoaDon.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn_HoaDonActionPerformed(evt);
            }
        });
        pnlSideBar.add(btn_HoaDon, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 330, 200, 50));

        btn_KhachHang.setBackground(new java.awt.Color(0, 204, 255));
        btn_KhachHang.setFont(new java.awt.Font("Segoe UI", 0, 24)); // NOI18N
        btn_KhachHang.setForeground(new java.awt.Color(0, 0, 0));
        btn_KhachHang.setIcon(new javax.swing.ImageIcon("D:\\DuAn1\\DuAn1\\src\\icon\\client-32px.png")); // NOI18N
        btn_KhachHang.setText("Khách Hàng");
        btn_KhachHang.setToolTipText("");
        btn_KhachHang.setContentAreaFilled(false);
        btn_KhachHang.setOpaque(true);
        btn_KhachHang.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                btn_KhachHangMouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                btn_KhachHangMouseExited(evt);
            }
        });
        btn_KhachHang.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn_KhachHangActionPerformed(evt);
            }
        });
        pnlSideBar.add(btn_KhachHang, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 420, 200, 50));

        btn_KhuyenMai.setBackground(new java.awt.Color(0, 204, 255));
        btn_KhuyenMai.setFont(new java.awt.Font("Segoe UI", 0, 24)); // NOI18N
        btn_KhuyenMai.setForeground(new java.awt.Color(0, 0, 0));
        btn_KhuyenMai.setIcon(new javax.swing.ImageIcon("D:\\DuAn1\\DuAn1\\src\\icon\\promotions-32px.png")); // NOI18N
        btn_KhuyenMai.setText("Khuyến Mãi");
        btn_KhuyenMai.setContentAreaFilled(false);
        btn_KhuyenMai.setOpaque(true);
        btn_KhuyenMai.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                btn_KhuyenMaiMouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                btn_KhuyenMaiMouseExited(evt);
            }
        });
        btn_KhuyenMai.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn_KhuyenMaiActionPerformed(evt);
            }
        });
        pnlSideBar.add(btn_KhuyenMai, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 510, 200, 50));

        jLabel1.setFont(new java.awt.Font("Segoe UI", 0, 24)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(0, 0, 0));
        jLabel1.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel1.setIcon(new javax.swing.ImageIcon("D:\\DuAn1\\DuAn1\\src\\icon\\store.png")); // NOI18N
        jLabel1.setText("ActiveWear");
        pnlSideBar.add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 200, 60));

        btn_BanHang.setBackground(new java.awt.Color(0, 204, 255));
        btn_BanHang.setFont(new java.awt.Font("Segoe UI", 0, 24)); // NOI18N
        btn_BanHang.setForeground(new java.awt.Color(0, 0, 0));
        btn_BanHang.setIcon(new javax.swing.ImageIcon("D:\\DuAn1\\DuAn1\\src\\icon\\tag-32px.png")); // NOI18N
        btn_BanHang.setText("Bán Hàng");
        btn_BanHang.setBorderPainted(false);
        btn_BanHang.setContentAreaFilled(false);
        btn_BanHang.setFocusPainted(false);
        btn_BanHang.setHideActionText(true);
        btn_BanHang.setHorizontalTextPosition(javax.swing.SwingConstants.RIGHT);
        btn_BanHang.setOpaque(true);
        btn_BanHang.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                btn_BanHangMouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                btn_BanHangMouseExited(evt);
            }
        });
        btn_BanHang.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn_BanHangActionPerformed(evt);
            }
        });
        pnlSideBar.add(btn_BanHang, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 80, 200, 50));

        btn_DangXuat.setBackground(new java.awt.Color(0, 204, 255));
        btn_DangXuat.setFont(new java.awt.Font("Segoe UI", 0, 24)); // NOI18N
        btn_DangXuat.setForeground(new java.awt.Color(0, 0, 0));
        btn_DangXuat.setIcon(new javax.swing.ImageIcon("D:\\DuAn1\\DuAn1\\src\\icon\\logout-32px.png")); // NOI18N
        btn_DangXuat.setText("Đăng Xuất");
        btn_DangXuat.setContentAreaFilled(false);
        btn_DangXuat.setOpaque(true);
        btn_DangXuat.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                btn_DangXuatMouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                btn_DangXuatMouseExited(evt);
            }
        });
        btn_DangXuat.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn_DangXuatActionPerformed(evt);
            }
        });
        pnlSideBar.add(btn_DangXuat, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 600, 200, 50));

        jPanel1.add(pnlSideBar, java.awt.BorderLayout.LINE_START);

        pnlContent.setBackground(new java.awt.Color(255, 255, 255));
        pnlContent.setLayout(new java.awt.CardLayout());

        jLabel4.setFont(new java.awt.Font("Segoe UI", 0, 24)); // NOI18N
        jLabel4.setText("ID:");

        txt_IDSanPham.setEditable(false);
        txt_IDSanPham.setBackground(new java.awt.Color(204, 204, 204));
        txt_IDSanPham.setFont(new java.awt.Font("Segoe UI", 0, 20)); // NOI18N

        jLabel5.setFont(new java.awt.Font("Segoe UI", 0, 24)); // NOI18N
        jLabel5.setText("Mã Sản Phẩm:");

        txt_MaSanPham.setFont(new java.awt.Font("Segoe UI", 0, 20)); // NOI18N

        jLabel6.setFont(new java.awt.Font("Segoe UI", 0, 24)); // NOI18N
        jLabel6.setText("Tên Sản Phẩm:");

        txt_TenSanPham.setFont(new java.awt.Font("Segoe UI", 0, 20)); // NOI18N

        jPanel2.setBorder(javax.swing.BorderFactory.createTitledBorder(null, "Trạng Thái", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Segoe UI", 0, 24))); // NOI18N

        buttonGroup4.add(rdo_DangSXSP);
        rdo_DangSXSP.setFont(new java.awt.Font("Segoe UI", 0, 22)); // NOI18N
        rdo_DangSXSP.setText("Đang Sản Xuất");

        buttonGroup4.add(rdo_NgungSXSP);
        rdo_NgungSXSP.setFont(new java.awt.Font("Segoe UI", 0, 22)); // NOI18N
        rdo_NgungSXSP.setText("Ngừng Sản Xuất");

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(rdo_DangSXSP, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(rdo_NgungSXSP, javax.swing.GroupLayout.DEFAULT_SIZE, 206, Short.MAX_VALUE)))
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(rdo_DangSXSP, javax.swing.GroupLayout.PREFERRED_SIZE, 33, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(rdo_NgungSXSP, javax.swing.GroupLayout.PREFERRED_SIZE, 33, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
        );

        jPanel8.setBorder(javax.swing.BorderFactory.createTitledBorder(null, "Tìm Kiếm", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Segoe UI", 0, 24))); // NOI18N

        jLabel8.setFont(new java.awt.Font("Segoe UI", 0, 24)); // NOI18N
        jLabel8.setText("Mời nhập tên sản phẩm:");

        txt_TKSP.setFont(new java.awt.Font("Segoe UI", 0, 20)); // NOI18N

        btn_TimKiem.setBackground(new java.awt.Color(0, 204, 255));
        btn_TimKiem.setFont(new java.awt.Font("Segoe UI", 0, 24)); // NOI18N
        btn_TimKiem.setForeground(new java.awt.Color(0, 0, 0));
        btn_TimKiem.setText("Tìm Kiếm");
        btn_TimKiem.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn_TimKiemActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel8Layout = new javax.swing.GroupLayout(jPanel8);
        jPanel8.setLayout(jPanel8Layout);
        jPanel8Layout.setHorizontalGroup(
            jPanel8Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel8Layout.createSequentialGroup()
                .addGap(19, 19, 19)
                .addComponent(jLabel8, javax.swing.GroupLayout.PREFERRED_SIZE, 268, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(txt_TKSP, javax.swing.GroupLayout.PREFERRED_SIZE, 637, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(44, 44, 44)
                .addComponent(btn_TimKiem, javax.swing.GroupLayout.PREFERRED_SIZE, 163, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(54, Short.MAX_VALUE))
        );
        jPanel8Layout.setVerticalGroup(
            jPanel8Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel8Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel8Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel8, javax.swing.GroupLayout.PREFERRED_SIZE, 37, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txt_TKSP)
                    .addComponent(btn_TimKiem, javax.swing.GroupLayout.PREFERRED_SIZE, 37, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(15, Short.MAX_VALUE))
        );

        tbl_BangSP.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null}
            },
            new String [] {
                "ID", "Mã Sản Phẩm", "Tên Sản Phẩm", "Loại Sản Phẩm", "Thương Hiệu", "Trạng Thái"
            }
        ));
        tbl_BangSP.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tbl_BangSPMouseClicked(evt);
            }
        });
        jScrollPane2.setViewportView(tbl_BangSP);

        btn_ThemSanPham.setBackground(new java.awt.Color(0, 204, 255));
        btn_ThemSanPham.setFont(new java.awt.Font("Segoe UI", 0, 24)); // NOI18N
        btn_ThemSanPham.setForeground(new java.awt.Color(0, 0, 0));
        btn_ThemSanPham.setIcon(new javax.swing.ImageIcon("D:\\DuAn1\\DuAn1\\src\\icon\\add-24px.png")); // NOI18N
        btn_ThemSanPham.setText("Thêm");
        btn_ThemSanPham.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn_ThemSanPhamActionPerformed(evt);
            }
        });

        btn_SuaSanPham.setBackground(new java.awt.Color(0, 204, 255));
        btn_SuaSanPham.setFont(new java.awt.Font("Segoe UI", 0, 24)); // NOI18N
        btn_SuaSanPham.setForeground(new java.awt.Color(0, 0, 0));
        btn_SuaSanPham.setIcon(new javax.swing.ImageIcon("D:\\DuAn1\\DuAn1\\src\\icon\\refresh-24px.png")); // NOI18N
        btn_SuaSanPham.setText("Cập Nhật");
        btn_SuaSanPham.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn_SuaSanPhamActionPerformed(evt);
            }
        });

        btn_XoaSanPham.setBackground(new java.awt.Color(0, 204, 255));
        btn_XoaSanPham.setFont(new java.awt.Font("Segoe UI", 0, 24)); // NOI18N
        btn_XoaSanPham.setForeground(new java.awt.Color(0, 0, 0));
        btn_XoaSanPham.setIcon(new javax.swing.ImageIcon("D:\\DuAn1\\DuAn1\\src\\icon\\delete-24px.png")); // NOI18N
        btn_XoaSanPham.setText("Xóa");
        btn_XoaSanPham.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn_XoaSanPhamActionPerformed(evt);
            }
        });

        jLabel9.setFont(new java.awt.Font("Segoe UI", 0, 24)); // NOI18N
        jLabel9.setText("Loại Sản Phẩm:");

        cbo_LSP2.setFont(new java.awt.Font("Segoe UI", 0, 20)); // NOI18N

        jLabel10.setFont(new java.awt.Font("Segoe UI", 0, 24)); // NOI18N
        jLabel10.setText("Thương Hiệu:");

        cbo_TH.setFont(new java.awt.Font("Segoe UI", 0, 20)); // NOI18N

        btn_LamMoiSP.setBackground(new java.awt.Color(0, 204, 255));
        btn_LamMoiSP.setFont(new java.awt.Font("Segoe UI", 0, 24)); // NOI18N
        btn_LamMoiSP.setForeground(new java.awt.Color(0, 0, 0));
        btn_LamMoiSP.setIcon(new javax.swing.ImageIcon("D:\\DuAn1\\DuAn1\\src\\icon\\lammoi-24px.png")); // NOI18N
        btn_LamMoiSP.setText("Làm mới");
        btn_LamMoiSP.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn_LamMoiSPActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel4Layout = new javax.swing.GroupLayout(jPanel4);
        jPanel4.setLayout(jPanel4Layout);
        jPanel4Layout.setHorizontalGroup(
            jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel4Layout.createSequentialGroup()
                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel4Layout.createSequentialGroup()
                        .addGap(14, 14, 14)
                        .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jPanel8, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGroup(jPanel4Layout.createSequentialGroup()
                                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addGroup(jPanel4Layout.createSequentialGroup()
                                        .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                                            .addGroup(jPanel4Layout.createSequentialGroup()
                                                .addComponent(jLabel6, javax.swing.GroupLayout.PREFERRED_SIZE, 163, javax.swing.GroupLayout.PREFERRED_SIZE)
                                                .addGap(47, 47, 47)
                                                .addComponent(txt_TenSanPham))
                                            .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                                .addGroup(jPanel4Layout.createSequentialGroup()
                                                    .addComponent(jLabel4, javax.swing.GroupLayout.PREFERRED_SIZE, 111, javax.swing.GroupLayout.PREFERRED_SIZE)
                                                    .addGap(99, 99, 99)
                                                    .addComponent(txt_IDSanPham, javax.swing.GroupLayout.PREFERRED_SIZE, 307, javax.swing.GroupLayout.PREFERRED_SIZE))
                                                .addGroup(jPanel4Layout.createSequentialGroup()
                                                    .addComponent(jLabel5, javax.swing.GroupLayout.PREFERRED_SIZE, 163, javax.swing.GroupLayout.PREFERRED_SIZE)
                                                    .addGap(47, 47, 47)
                                                    .addComponent(txt_MaSanPham, javax.swing.GroupLayout.PREFERRED_SIZE, 307, javax.swing.GroupLayout.PREFERRED_SIZE))))
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                        .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                            .addComponent(jLabel9, javax.swing.GroupLayout.PREFERRED_SIZE, 163, javax.swing.GroupLayout.PREFERRED_SIZE)
                                            .addComponent(jLabel10, javax.swing.GroupLayout.PREFERRED_SIZE, 163, javax.swing.GroupLayout.PREFERRED_SIZE))
                                        .addGap(47, 47, 47))
                                    .addGroup(jPanel4Layout.createSequentialGroup()
                                        .addComponent(btn_ThemSanPham, javax.swing.GroupLayout.PREFERRED_SIZE, 163, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addGap(60, 60, 60)
                                        .addComponent(btn_SuaSanPham, javax.swing.GroupLayout.PREFERRED_SIZE, 163, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addGap(81, 81, 81)
                                        .addComponent(btn_XoaSanPham, javax.swing.GroupLayout.PREFERRED_SIZE, 163, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addGap(64, 64, 64)
                                        .addComponent(btn_LamMoiSP, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)))
                                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(cbo_TH, javax.swing.GroupLayout.PREFERRED_SIZE, 322, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(cbo_LSP2, javax.swing.GroupLayout.PREFERRED_SIZE, 322, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addGroup(jPanel4Layout.createSequentialGroup()
                                        .addGap(66, 66, 66)
                                        .addComponent(jPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                                .addGap(68, 68, 68))))
                    .addGroup(jPanel4Layout.createSequentialGroup()
                        .addContainerGap()
                        .addComponent(jScrollPane2)))
                .addContainerGap())
        );
        jPanel4Layout.setVerticalGroup(
            jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel4Layout.createSequentialGroup()
                .addGap(16, 16, 16)
                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                        .addComponent(txt_IDSanPham)
                        .addComponent(jLabel4, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                    .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                        .addComponent(jLabel9, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(cbo_LSP2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel4Layout.createSequentialGroup()
                        .addGap(35, 35, 35)
                        .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel10)
                            .addComponent(cbo_TH, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(31, 31, 31))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel4Layout.createSequentialGroup()
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(txt_MaSanPham)
                            .addComponent(jLabel5, javax.swing.GroupLayout.PREFERRED_SIZE, 37, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(21, 21, 21)))
                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addGroup(jPanel4Layout.createSequentialGroup()
                        .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(txt_TenSanPham)
                            .addComponent(jLabel6, javax.swing.GroupLayout.PREFERRED_SIZE, 37, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(29, 29, 29)
                        .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(btn_ThemSanPham, javax.swing.GroupLayout.PREFERRED_SIZE, 37, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(btn_SuaSanPham, javax.swing.GroupLayout.PREFERRED_SIZE, 37, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(btn_XoaSanPham, javax.swing.GroupLayout.PREFERRED_SIZE, 37, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(btn_LamMoiSP, javax.swing.GroupLayout.PREFERRED_SIZE, 37, javax.swing.GroupLayout.PREFERRED_SIZE)))
                    .addComponent(jPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addComponent(jPanel8, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(26, 26, 26)
                .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 240, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(21, Short.MAX_VALUE))
        );

        tp_BangSP.addTab("Sản Phẩm", jPanel4);

        jPanel3.setBorder(javax.swing.BorderFactory.createTitledBorder(null, "Thuộc Tính Sản Phẩm", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Segoe UI", 0, 24))); // NOI18N

        jLabel2.setFont(new java.awt.Font("Segoe UI", 0, 20)); // NOI18N
        jLabel2.setText("Mã Thuộc Tính:");

        txt_Ma.setFont(new java.awt.Font("Segoe UI", 0, 20)); // NOI18N

        btn_Them.setBackground(new java.awt.Color(0, 204, 255));
        btn_Them.setFont(new java.awt.Font("Segoe UI", 0, 20)); // NOI18N
        btn_Them.setForeground(new java.awt.Color(0, 0, 0));
        btn_Them.setIcon(new javax.swing.ImageIcon("D:\\DuAn1\\DuAn1\\src\\icon\\add-24px.png")); // NOI18N
        btn_Them.setText("Thêm");
        btn_Them.setMaximumSize(new java.awt.Dimension(112, 50));
        btn_Them.setMinimumSize(new java.awt.Dimension(112, 50));
        btn_Them.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn_ThemActionPerformed(evt);
            }
        });

        btn_CapNhat.setBackground(new java.awt.Color(0, 204, 255));
        btn_CapNhat.setFont(new java.awt.Font("Segoe UI", 0, 20)); // NOI18N
        btn_CapNhat.setForeground(new java.awt.Color(0, 0, 0));
        btn_CapNhat.setIcon(new javax.swing.ImageIcon("D:\\DuAn1\\DuAn1\\src\\icon\\refresh-24px.png")); // NOI18N
        btn_CapNhat.setText("Cập Nhật");
        btn_CapNhat.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn_CapNhatActionPerformed(evt);
            }
        });

        btn_Xoa.setBackground(new java.awt.Color(0, 204, 255));
        btn_Xoa.setFont(new java.awt.Font("Segoe UI", 0, 20)); // NOI18N
        btn_Xoa.setForeground(new java.awt.Color(0, 0, 0));
        btn_Xoa.setIcon(new javax.swing.ImageIcon("D:\\DuAn1\\DuAn1\\src\\icon\\delete-24px.png")); // NOI18N
        btn_Xoa.setText("Xóa");
        btn_Xoa.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn_XoaActionPerformed(evt);
            }
        });

        buttonGroup1.add(rdo_MauSac);
        rdo_MauSac.setFont(new java.awt.Font("Segoe UI", 0, 20)); // NOI18N
        rdo_MauSac.setSelected(true);
        rdo_MauSac.setText("Màu Sắc");
        rdo_MauSac.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                rdo_MauSacActionPerformed(evt);
            }
        });

        buttonGroup1.add(rdo_KichThuoc);
        rdo_KichThuoc.setFont(new java.awt.Font("Segoe UI", 0, 20)); // NOI18N
        rdo_KichThuoc.setText("Kích Cỡ");
        rdo_KichThuoc.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                rdo_KichThuocActionPerformed(evt);
            }
        });

        buttonGroup1.add(rdo_LoaiSanPham);
        rdo_LoaiSanPham.setFont(new java.awt.Font("Segoe UI", 0, 20)); // NOI18N
        rdo_LoaiSanPham.setText("Loại Sản Phẩm");
        rdo_LoaiSanPham.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                rdo_LoaiSanPhamActionPerformed(evt);
            }
        });

        jLabel3.setFont(new java.awt.Font("Segoe UI", 0, 20)); // NOI18N
        jLabel3.setText("Tên Thuộc Tính:");

        txt_Ten.setFont(new java.awt.Font("Segoe UI", 0, 20)); // NOI18N

        jPanel7.setBorder(javax.swing.BorderFactory.createTitledBorder(null, "Trạng Thái", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Segoe UI", 0, 24))); // NOI18N

        buttonGroup2.add(rdo_DangSX);
        rdo_DangSX.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        rdo_DangSX.setText("Đang Sản Xuất");

        buttonGroup2.add(rdo_NgungSX);
        rdo_NgungSX.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        rdo_NgungSX.setText("Ngừng Sản Xuất");

        javax.swing.GroupLayout jPanel7Layout = new javax.swing.GroupLayout(jPanel7);
        jPanel7.setLayout(jPanel7Layout);
        jPanel7Layout.setHorizontalGroup(
            jPanel7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel7Layout.createSequentialGroup()
                .addGap(19, 19, 19)
                .addGroup(jPanel7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(rdo_DangSX)
                    .addComponent(rdo_NgungSX))
                .addContainerGap(22, Short.MAX_VALUE))
        );
        jPanel7Layout.setVerticalGroup(
            jPanel7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel7Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(rdo_DangSX)
                .addGap(18, 18, 18)
                .addComponent(rdo_NgungSX)
                .addContainerGap(16, Short.MAX_VALUE))
        );

        jLable10.setFont(new java.awt.Font("Segoe UI", 0, 20)); // NOI18N
        jLable10.setText("ID:");

        txt_ID.setEditable(false);
        txt_ID.setBackground(new java.awt.Color(204, 204, 204));
        txt_ID.setFont(new java.awt.Font("Segoe UI", 0, 20)); // NOI18N

        buttonGroup1.add(rdo_ThuongHieu);
        rdo_ThuongHieu.setFont(new java.awt.Font("Segoe UI", 0, 20)); // NOI18N
        rdo_ThuongHieu.setText("Thương Hiệu");
        rdo_ThuongHieu.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                rdo_ThuongHieuActionPerformed(evt);
            }
        });

        btn_LamMoi.setBackground(new java.awt.Color(0, 204, 255));
        btn_LamMoi.setFont(new java.awt.Font("Segoe UI", 0, 20)); // NOI18N
        btn_LamMoi.setForeground(new java.awt.Color(0, 0, 0));
        btn_LamMoi.setIcon(new javax.swing.ImageIcon("D:\\DuAn1\\DuAn1\\src\\icon\\lammoi-24px.png")); // NOI18N
        btn_LamMoi.setText("Làm Mới");
        btn_LamMoi.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn_LamMoiActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel3Layout = new javax.swing.GroupLayout(jPanel3);
        jPanel3.setLayout(jPanel3Layout);
        jPanel3Layout.setHorizontalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                        .addGroup(jPanel3Layout.createSequentialGroup()
                            .addComponent(jLabel3)
                            .addGap(18, 18, 18)
                            .addComponent(txt_Ten, javax.swing.GroupLayout.PREFERRED_SIZE, 275, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addGroup(jPanel3Layout.createSequentialGroup()
                                .addComponent(jLable10)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(txt_ID, javax.swing.GroupLayout.PREFERRED_SIZE, 275, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(jPanel3Layout.createSequentialGroup()
                                .addComponent(jLabel2)
                                .addGap(18, 18, 18)
                                .addComponent(txt_Ma, javax.swing.GroupLayout.PREFERRED_SIZE, 275, javax.swing.GroupLayout.PREFERRED_SIZE))))
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addComponent(rdo_MauSac)
                        .addGap(49, 49, 49)
                        .addComponent(rdo_KichThuoc)
                        .addGap(46, 46, 46)
                        .addComponent(rdo_LoaiSanPham)))
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addGap(71, 71, 71)
                        .addComponent(jPanel7, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addGap(53, 53, 53)
                        .addComponent(rdo_ThuongHieu, javax.swing.GroupLayout.PREFERRED_SIZE, 162, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addGap(239, 239, 239)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(btn_Xoa, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(btn_Them, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(btn_CapNhat, javax.swing.GroupLayout.DEFAULT_SIZE, 216, Short.MAX_VALUE)
                    .addComponent(btn_LamMoi, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addGap(57, 57, 57))
        );
        jPanel3Layout.setVerticalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addGap(18, 18, 18)
                        .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jPanel7, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGroup(jPanel3Layout.createSequentialGroup()
                                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                    .addComponent(jLable10, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(txt_ID, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addGap(25, 25, 25)
                                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                    .addComponent(txt_Ma, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(jLabel2, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addGap(28, 28, 28)
                                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                    .addComponent(txt_Ten, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(jLabel3, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE))))
                        .addGap(18, 18, 18))
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addContainerGap()
                        .addComponent(btn_Them, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(27, 27, 27)
                        .addComponent(btn_CapNhat, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(btn_Xoa, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(27, 27, 27)))
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE, false)
                    .addComponent(rdo_MauSac, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(rdo_KichThuoc, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(rdo_LoaiSanPham, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(rdo_ThuongHieu, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btn_LamMoi, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(13, Short.MAX_VALUE))
        );

        jPanel6.setBorder(javax.swing.BorderFactory.createTitledBorder(null, "Thông Tin Thuộc Tính", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Segoe UI", 0, 24))); // NOI18N

        tbl_ThuocTinh.setForeground(new java.awt.Color(0, 0, 0));
        tbl_ThuocTinh.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null}
            },
            new String [] {
                "Id", "Mã Thuộc Tính", "Tên Thuộc Tính", "Trạng Thái"
            }
        ));
        tbl_ThuocTinh.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tbl_ThuocTinhMouseClicked(evt);
            }
        });
        jScrollPane1.setViewportView(tbl_ThuocTinh);

        javax.swing.GroupLayout jPanel6Layout = new javax.swing.GroupLayout(jPanel6);
        jPanel6.setLayout(jPanel6Layout);
        jPanel6Layout.setHorizontalGroup(
            jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel6Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jScrollPane1)
                .addContainerGap())
        );
        jPanel6Layout.setVerticalGroup(
            jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jScrollPane1, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, 323, Short.MAX_VALUE)
        );

        javax.swing.GroupLayout jPanel5Layout = new javax.swing.GroupLayout(jPanel5);
        jPanel5.setLayout(jPanel5Layout);
        jPanel5Layout.setHorizontalGroup(
            jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel5Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jPanel3, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jPanel6, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addContainerGap())
        );
        jPanel5Layout.setVerticalGroup(
            jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel5Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jPanel3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(jPanel6, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
        );

        tp_BangSP.addTab("Thuộc Tính Sản Phẩm", jPanel5);

        jPanel10.setBorder(javax.swing.BorderFactory.createTitledBorder(null, "Quản Lí Sản Phẩm", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Segoe UI", 0, 24))); // NOI18N

        jLabel14.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jLabel14.setText("ID:");

        txt_IDSP.setEditable(false);
        txt_IDSP.setBackground(new java.awt.Color(204, 204, 204));
        txt_IDSP.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N

        jLabel15.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jLabel15.setText("Mã SPCT:");

        txt_MaSPCT.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N

        jLabel16.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jLabel16.setText("Tên SPCT:");

        txt_TenSP.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N

        jLabel17.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jLabel17.setText("Đơn Giá:");

        txt_DonGia.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N

        jLabel18.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jLabel18.setText("Số Lượng:");

        txt_SoLuong.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N

        jLabel19.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jLabel19.setText("Màu Sắc:");

        jLabel20.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jLabel20.setText("Kích Cỡ:");

        jLabel21.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jLabel21.setText("Loại Sản Phẩm:");

        jLabel22.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jLabel22.setText("Thương Hiệu:");

        jLabel23.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jLabel23.setText("Trạng Thái:");

        buttonGroup3.add(rdo_Dang);
        rdo_Dang.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        rdo_Dang.setText("Đang Sản Xuất");

        buttonGroup3.add(rdo_Ngung);
        rdo_Ngung.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        rdo_Ngung.setText("Ngừng Sản Xuất");

        cbo_KichCo.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        cbo_KichCo.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cbo_KichCoActionPerformed(evt);
            }
        });

        btn__ThemSP.setBackground(new java.awt.Color(0, 204, 255));
        btn__ThemSP.setFont(new java.awt.Font("Segoe UI", 0, 24)); // NOI18N
        btn__ThemSP.setForeground(new java.awt.Color(0, 0, 0));
        btn__ThemSP.setIcon(new javax.swing.ImageIcon("D:\\DuAn1\\DuAn1\\src\\icon\\add-24px.png")); // NOI18N
        btn__ThemSP.setText("Thêm");
        btn__ThemSP.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn__ThemSPActionPerformed(evt);
            }
        });

        btn_UpdateSP.setBackground(new java.awt.Color(0, 204, 255));
        btn_UpdateSP.setFont(new java.awt.Font("Segoe UI", 0, 24)); // NOI18N
        btn_UpdateSP.setForeground(new java.awt.Color(0, 0, 0));
        btn_UpdateSP.setIcon(new javax.swing.ImageIcon("D:\\DuAn1\\DuAn1\\src\\icon\\refresh-24px.png")); // NOI18N
        btn_UpdateSP.setText("Cập Nhật");
        btn_UpdateSP.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn_UpdateSPActionPerformed(evt);
            }
        });

        btn_DeleteSP.setBackground(new java.awt.Color(0, 204, 255));
        btn_DeleteSP.setFont(new java.awt.Font("Segoe UI", 0, 24)); // NOI18N
        btn_DeleteSP.setForeground(new java.awt.Color(0, 0, 0));
        btn_DeleteSP.setIcon(new javax.swing.ImageIcon("D:\\DuAn1\\DuAn1\\src\\icon\\delete-24px.png")); // NOI18N
        btn_DeleteSP.setText("Xóa");
        btn_DeleteSP.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn_DeleteSPActionPerformed(evt);
            }
        });

        cbo_MauSac.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N

        cbo_LSP.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N

        cbo_ThuongHieu.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N

        btn_LamMoiSPCT.setBackground(new java.awt.Color(0, 204, 255));
        btn_LamMoiSPCT.setFont(new java.awt.Font("Segoe UI", 0, 24)); // NOI18N
        btn_LamMoiSPCT.setForeground(new java.awt.Color(0, 0, 0));
        btn_LamMoiSPCT.setIcon(new javax.swing.ImageIcon("D:\\DuAn1\\DuAn1\\src\\icon\\lammoi-24px.png")); // NOI18N
        btn_LamMoiSPCT.setText("Làm mới");
        btn_LamMoiSPCT.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn_LamMoiSPCTActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel10Layout = new javax.swing.GroupLayout(jPanel10);
        jPanel10.setLayout(jPanel10Layout);
        jPanel10Layout.setHorizontalGroup(
            jPanel10Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel10Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel10Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(jLabel14, javax.swing.GroupLayout.PREFERRED_SIZE, 78, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel17, javax.swing.GroupLayout.PREFERRED_SIZE, 78, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel15, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jLabel18, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jLabel16, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addGap(49, 49, 49)
                .addGroup(jPanel10Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(txt_IDSP, javax.swing.GroupLayout.DEFAULT_SIZE, 245, Short.MAX_VALUE)
                    .addComponent(txt_MaSPCT, javax.swing.GroupLayout.DEFAULT_SIZE, 245, Short.MAX_VALUE)
                    .addComponent(txt_TenSP, javax.swing.GroupLayout.DEFAULT_SIZE, 245, Short.MAX_VALUE)
                    .addComponent(txt_DonGia, javax.swing.GroupLayout.DEFAULT_SIZE, 245, Short.MAX_VALUE)
                    .addComponent(txt_SoLuong, javax.swing.GroupLayout.DEFAULT_SIZE, 245, Short.MAX_VALUE))
                .addGap(105, 105, 105)
                .addGroup(jPanel10Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel10Layout.createSequentialGroup()
                        .addComponent(jLabel19, javax.swing.GroupLayout.PREFERRED_SIZE, 114, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel10Layout.createSequentialGroup()
                        .addGroup(jPanel10Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addGroup(jPanel10Layout.createSequentialGroup()
                                .addComponent(jLabel20, javax.swing.GroupLayout.DEFAULT_SIZE, 243, Short.MAX_VALUE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(cbo_KichCo, javax.swing.GroupLayout.PREFERRED_SIZE, 245, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(jPanel10Layout.createSequentialGroup()
                                .addGroup(jPanel10Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(jLabel22, javax.swing.GroupLayout.PREFERRED_SIZE, 132, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(jLabel21, javax.swing.GroupLayout.PREFERRED_SIZE, 141, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addGroup(jPanel10Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                                    .addComponent(cbo_LSP, javax.swing.GroupLayout.PREFERRED_SIZE, 245, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(cbo_ThuongHieu, javax.swing.GroupLayout.PREFERRED_SIZE, 245, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(cbo_MauSac, javax.swing.GroupLayout.PREFERRED_SIZE, 245, javax.swing.GroupLayout.PREFERRED_SIZE))))
                        .addGap(70, 70, 70))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel10Layout.createSequentialGroup()
                        .addComponent(jLabel23, javax.swing.GroupLayout.PREFERRED_SIZE, 132, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(54, 54, 54)
                        .addComponent(rdo_Dang)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(rdo_Ngung)
                        .addGap(34, 34, 34)))
                .addGroup(jPanel10Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                    .addComponent(btn_UpdateSP, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(btn__ThemSP, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(btn_DeleteSP, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(btn_LamMoiSPCT, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addGap(41, 41, 41))
        );
        jPanel10Layout.setVerticalGroup(
            jPanel10Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel10Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel10Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel10Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                        .addGroup(jPanel10Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel19, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(cbo_MauSac, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addComponent(btn__ThemSP))
                    .addGroup(jPanel10Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                        .addComponent(txt_IDSP)
                        .addComponent(jLabel14, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
                .addGap(25, 25, 25)
                .addGroup(jPanel10Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel10Layout.createSequentialGroup()
                        .addGroup(jPanel10Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(btn_UpdateSP)
                            .addGroup(jPanel10Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                .addComponent(jLabel20, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addComponent(cbo_KichCo, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE)))
                        .addGroup(jPanel10Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel10Layout.createSequentialGroup()
                                .addGap(28, 28, 28)
                                .addComponent(btn_DeleteSP))
                            .addGroup(jPanel10Layout.createSequentialGroup()
                                .addGap(22, 22, 22)
                                .addGroup(jPanel10Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                                    .addComponent(jLabel21, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(cbo_LSP, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addGroup(jPanel10Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                        .addComponent(txt_TenSP)
                                        .addComponent(jLabel16, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE))))))
                    .addGroup(jPanel10Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                        .addComponent(txt_MaSPCT)
                        .addComponent(jLabel15, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addGroup(jPanel10Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel10Layout.createSequentialGroup()
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 23, Short.MAX_VALUE)
                        .addGroup(jPanel10Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel10Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                .addComponent(jLabel22, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addComponent(cbo_ThuongHieu, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(jPanel10Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                .addComponent(txt_DonGia)
                                .addComponent(jLabel17, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE)))
                        .addGap(24, 24, 24))
                    .addGroup(jPanel10Layout.createSequentialGroup()
                        .addGap(27, 27, 27)
                        .addComponent(btn_LamMoiSPCT)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 14, Short.MAX_VALUE)))
                .addGroup(jPanel10Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel10Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(rdo_Dang, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(rdo_Ngung, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(jLabel23, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(jPanel10Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                        .addComponent(txt_SoLuong)
                        .addComponent(jLabel18, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap(13, Short.MAX_VALUE))
        );

        jPanel11.setBorder(javax.swing.BorderFactory.createTitledBorder(null, "Thông Tin Sản Phẩm", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Segoe UI", 0, 24))); // NOI18N

        tbl_SPCT.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null, null, null}
            },
            new String [] {
                "ID", "Mã Sản Phẩm", "Tên Sản Phẩm", "Thương Hiệu", "Loại Sản Phẩm", "Màu Sắc", "Kích Thước", "Số Lượng", "Đơn Giá", "Trạng Thái"
            }
        ));
        tbl_SPCT.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tbl_SPCTMouseClicked(evt);
            }
        });
        jScrollPane3.setViewportView(tbl_SPCT);

        javax.swing.GroupLayout jPanel11Layout = new javax.swing.GroupLayout(jPanel11);
        jPanel11.setLayout(jPanel11Layout);
        jPanel11Layout.setHorizontalGroup(
            jPanel11Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jScrollPane3)
        );
        jPanel11Layout.setVerticalGroup(
            jPanel11Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel11Layout.createSequentialGroup()
                .addComponent(jScrollPane3, javax.swing.GroupLayout.DEFAULT_SIZE, 246, Short.MAX_VALUE)
                .addContainerGap())
        );

        javax.swing.GroupLayout jPanel9Layout = new javax.swing.GroupLayout(jPanel9);
        jPanel9.setLayout(jPanel9Layout);
        jPanel9Layout.setHorizontalGroup(
            jPanel9Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel10, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addComponent(jPanel11, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        jPanel9Layout.setVerticalGroup(
            jPanel9Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel9Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jPanel10, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGap(18, 18, 18)
                .addComponent(jPanel11, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
        );

        tp_BangSP.addTab("Sản Phẩm Chi Tiết", jPanel9);

        pnlContent.add(tp_BangSP, "card2");

        jPanel1.add(pnlContent, java.awt.BorderLayout.CENTER);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btn_SanPhamActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_SanPhamActionPerformed
        // TODO add your handling code here:
//        isSubMenuSPOpen = !isSubMenuSPOpen;
//        pnlSubSanPham.setVisible(isSubMenuSPOpen);
//        if(isSubMenuSPOpen){
//            btn_SanPham.setIcon(new ImageIcon("src/icon/up-16px.png"));
//        } else {
//            btn_SanPham.setIcon(new ImageIcon("src/icon/down-16px.png"));
//        }
        pnlContent.removeAll();
        pnlContent.add(new SanPhamJPanel());
        pnlContent.revalidate();
        pnlContent.repaint();
    }//GEN-LAST:event_btn_SanPhamActionPerformed

    private void btn_SanPhamMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_btn_SanPhamMouseEntered
        // TODO add your handling code here:
        btn_SanPham.setBackground(new Color(0,102,255));
//        btn_SanPham.setForeground(Color.WHITE);
    }//GEN-LAST:event_btn_SanPhamMouseEntered

    private void btn_SanPhamMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_btn_SanPhamMouseExited
        // TODO add your handling code here:
        btn_SanPham.setBackground(new Color(51, 204, 255));
//        btn_SanPham.setForeground(Color.BLACK);
    }//GEN-LAST:event_btn_SanPhamMouseExited

    private void btn_NhanVienActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_NhanVienActionPerformed
        // TODO add your handling code here:
        pnlContent.removeAll();
        loadPanel(new NhanVienPanel());
        pnlContent.revalidate();
        pnlContent.repaint();
    }//GEN-LAST:event_btn_NhanVienActionPerformed

    private void btn_NhanVienMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_btn_NhanVienMouseEntered
        // TODO add your handling code here:
            btn_NhanVien.setBackground(new Color(0,102,255));
    }//GEN-LAST:event_btn_NhanVienMouseEntered

    private void btn_NhanVienMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_btn_NhanVienMouseExited
        // TODO add your handling code here:
        btn_NhanVien.setBackground(new Color(51, 204, 255));
    }//GEN-LAST:event_btn_NhanVienMouseExited

    private void tbl_ThuocTinhMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tbl_ThuocTinhMouseClicked
        // TODO add your handling code here:
        index = tbl_ThuocTinh.getSelectedRow();
        txt_ID.setText(tbl_ThuocTinh.getValueAt(index, 0).toString());
        txt_Ma.setText(tbl_ThuocTinh.getValueAt(index, 1).toString());
        txt_Ten.setText(tbl_ThuocTinh.getValueAt(index, 2).toString());
        String tt;
        tt = tbl_ThuocTinh.getValueAt(index, 3).toString();
        if(tt.equalsIgnoreCase("Đang sản xuất")){
            rdo_DangSX.setSelected(true);
        } else {
            rdo_NgungSX.setSelected(true);
        }
    }//GEN-LAST:event_tbl_ThuocTinhMouseClicked

    private void rdo_MauSacActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_rdo_MauSacActionPerformed
        // TODO add your handling code here:
        fillTable(1);
    }//GEN-LAST:event_rdo_MauSacActionPerformed

    private void rdo_KichThuocActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_rdo_KichThuocActionPerformed
        // TODO add your handling code here:
        fillTable(2);
    }//GEN-LAST:event_rdo_KichThuocActionPerformed

    private void btn_XoaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_XoaActionPerformed
        // TODO add your handling code here:
String idText = txt_ID.getText().trim();
    
    if (idText.isEmpty()) {
        JOptionPane.showMessageDialog(this, "Vui lòng chọn dữ liệu để xóa!");
        return;
    }

    int confirm = JOptionPane.showConfirmDialog(this, "Bạn có chắc muốn xóa không?", "Xác nhận", JOptionPane.YES_NO_OPTION);
    if (confirm != JOptionPane.YES_OPTION) {
        return; // Người dùng chọn không
    }

    int id = Integer.parseInt(idText);

    if (rdo_MauSac.isSelected()) {
        mauSacDAO.deleteSoft(id);
        fillTable(1);
        JOptionPane.showMessageDialog(this, "Xóa màu sắc thành công!");
    } else if (rdo_KichThuoc.isSelected()) {
        kichThuocDAO.deleteSoft(id);
        fillTable(2);
        JOptionPane.showMessageDialog(this, "Xóa kích thước thành công!");
    } else if (rdo_LoaiSanPham.isSelected()) {
        loaiSanPhamDAO.deleteSoft(id);
        fillTable(3);
        JOptionPane.showMessageDialog(this, "Xóa loại sản phẩm thành công!");
    } else if (rdo_ThuongHieu.isSelected()) {
        thuongHieuDAO.deleteSoft(id);
        fillTable(4);
        JOptionPane.showMessageDialog(this, "Xóa thương hiệu thành công!");
        } 
    }//GEN-LAST:event_btn_XoaActionPerformed

    private void rdo_LoaiSanPhamActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_rdo_LoaiSanPhamActionPerformed
        // TODO add your handling code here:
        fillTable(3);
    }//GEN-LAST:event_rdo_LoaiSanPhamActionPerformed

    private void btn_ThemActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_ThemActionPerformed
        // TODO add your handling code here:
        try {
               if (rdo_MauSac.isSelected()) {
                   MauSac ms = readFormMS();
                   ms.setMa(mauSacDAO.getNextMa());
                   // check trùng mã
                   if (mauSacDAO.findIdByMa(ms.getMa()) != null) {
                       JOptionPane.showMessageDialog(this, "Mã màu sắc đã tồn tại!");
                       return;
                   }
                   // check trùng tên
                   if (mauSacDAO.findIdByName(ms.getTen()) != null) {
                       JOptionPane.showMessageDialog(this, "Tên màu sắc đã tồn tại!");
                       return;
                   }
                   
                   mauSacDAO.add(ms);
                   fillTable(1);
                   JOptionPane.showMessageDialog(this, "Đã thêm màu sắc thành công!");

               } else if (rdo_KichThuoc.isSelected()) {
                   KichThuoc kt = readFormKT();
                   kt.setMa(kichThuocDAO.getNextMa());
                   if (kichThuocDAO.findIdByMa(kt.getMa()) != null) {
                       JOptionPane.showMessageDialog(this, "Mã kích thước đã tồn tại!");
                       return;
                   }
                   if (kichThuocDAO.findIdByName(kt.getTen()) != null) {
                       JOptionPane.showMessageDialog(this, "Tên kích thước đã tồn tại!");
                       return;
                   }

                   kichThuocDAO.add(kt);
                   fillTable(2);
                   JOptionPane.showMessageDialog(this, "Đã thêm kích thước thành công!");

               } else if (rdo_LoaiSanPham.isSelected()) {
                   LoaiSanPham lsp = readFormLTT();
                   lsp.setMa(loaiSanPhamDAO.getNextMa());
                   if (loaiSanPhamDAO.findIdByMa(lsp.getMa()) != null) {
                       JOptionPane.showMessageDialog(this, "Mã loại sản phẩm đã tồn tại!");
                       return;
                   }
                   if (loaiSanPhamDAO.findIdByName(lsp.getTen()) != null) {
                       JOptionPane.showMessageDialog(this, "Tên loại sản phẩm đã tồn tại!");
                       return;
                   }

                   loaiSanPhamDAO.add(lsp);
                   fillTable(3);
                   JOptionPane.showMessageDialog(this, "Đã thêm loại sản phẩm thành công!");

               } else if (rdo_ThuongHieu.isSelected()) {
                   ThuongHieu th = readFormTH();
                   th.setMa(thuongHieuDAO.getNextMa());
                   if (thuongHieuDAO.findIdByMa(th.getMa()) != null) {
                       JOptionPane.showMessageDialog(this, "Mã thương hiệu đã tồn tại!");
                       return;
                   }
                   if (thuongHieuDAO.findIdByName(th.getTen()) != null) {
                       JOptionPane.showMessageDialog(this, "Tên thương hiệu đã tồn tại!");
                       return;
                   }

                   thuongHieuDAO.add(th);
                   fillTable(4);
                   JOptionPane.showMessageDialog(this, "Đã thêm thương hiệu thành công!");
               }

           } catch (Exception e) {
               e.printStackTrace();
               JOptionPane.showMessageDialog(this, "Thêm thất bại!");
           }
    }//GEN-LAST:event_btn_ThemActionPerformed

    private void btn_CapNhatActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_CapNhatActionPerformed
        // TODO add your handling code here:
         try {
        if (rdo_MauSac.isSelected()) {
            MauSac ms = readFormMSUp();
            mauSacDAO.update(ms);
            JOptionPane.showMessageDialog(this, "Đã cập nhật màu sắc thành công!");
            fillTable(1);
            fillComboBoxMS();
        } else if (rdo_KichThuoc.isSelected()) {
            KichThuoc kt = readFormKTUp();
            kichThuocDAO.update(kt);
            fillComboBoxKT();
            JOptionPane.showMessageDialog(this, "Đã cập nhật kích thước thành công!");
            fillTable(2);
        } else if (rdo_LoaiSanPham.isSelected()) {
            LoaiSanPham lsp = readFormLTTUp();
            loaiSanPhamDAO.update(lsp);
            JOptionPane.showMessageDialog(this, "Đã cập nhật loại sản phẩm thành công!");
            fillTable(3);
            fillComboBoxTT();
        } else if (rdo_ThuongHieu.isSelected()) {
            ThuongHieu th = readFormTHUp();
            thuongHieuDAO.update(th);
            JOptionPane.showMessageDialog(this, "Đã cập nhật thương hiệu thành công!");
            fillTable(4);
            fillComboBoxTH();
        }
    } catch (Exception e) {
        e.printStackTrace();
        JOptionPane.showMessageDialog(this, "Cập nhật thất bại!");
    }
    }//GEN-LAST:event_btn_CapNhatActionPerformed

    private void rdo_ThuongHieuActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_rdo_ThuongHieuActionPerformed
        // TODO add your handling code here:
        fillTable(4);
    }//GEN-LAST:event_rdo_ThuongHieuActionPerformed

    private void btn__ThemSPActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn__ThemSPActionPerformed
        // TODO add your handling code here:
    try {
          SPChiTiet spct = readFormSPKhongID();
          spct.setMaSPCT(spctdao.getNextMaSPCT());
          // ✅ Check trùng theo bộ thuộc tính
            if (spctdao.existsSPCT(spct.getIdSanPham(), spct.getIdMauSac(), spct.getIdKichThuoc())) {
                        JOptionPane.showMessageDialog(this, "SPCT đã tồn tại với màu sắc và kích thước này!");
                        return;
                    }
        MauSac ms = mauSacDAO.findIdByName(cbo_MauSac.getSelectedItem().toString());
        if (ms != null && ms.isTrangThai()== false) {
            JOptionPane.showMessageDialog(this, "Màu này đã ngừng sản xuất, không thể thêm SPCT mới với màu sắc đã ngừng sản xuất!");
            return;
        }

        // ✅ Tương tự kiểm tra kích thước
        KichThuoc kt = kichThuocDAO.findIdByName(cbo_KichCo.getSelectedItem().toString());
        if (kt != null && kt.isTrangThai() == false) {
            JOptionPane.showMessageDialog(this, "Kích cỡ này đã ngừng sản xuất, không thể thêm SPCT mới với kích cỡ đã ngừng sản xuất!");
            return;
        }
        
        LoaiSanPham lsp = loaiSanPhamDAO.findIdByName(cbo_LSP.getSelectedItem().toString());
        if(lsp != null && lsp.isTrangThai() == false){
             JOptionPane.showMessageDialog(this, "Loại sản phẩm này đã ngừng sản xuất, không thể thêm SPCT mới với loại sản phẩm đã ngừng sản xuất!");
            return;
        }
        ThuongHieu th = thuongHieuDAO.findIdByName(cbo_ThuongHieu.getSelectedItem().toString());
        if(th != null && th.isTrangThai() == false){
            JOptionPane.showMessageDialog(this, "Thương hiệu này đã ngừng sản xuất, không thể thêm SPCT mới với thương hiệu đã ngừng sản xuất!");
            return;
        }
          // ✅ Check trùng mã SPCT
          if (spctdao.findByMaSPCT(spct.getMaSPCT()) != null) {
              JOptionPane.showMessageDialog(this, "Mã SPCT đã tồn tại, vui lòng nhập mã khác!");
              return;
          }

          spctdao.add(spct);
          fillTableSPCTTheoSanPham(spct.getIdSanPham());
          JOptionPane.showMessageDialog(this, "Thêm sản phẩm chi tiết thành công!");
      } catch (Exception e) {
          e.printStackTrace();
          JOptionPane.showMessageDialog(this, "Thêm sản phẩm chi tiết thất bại!");
      }
    }//GEN-LAST:event_btn__ThemSPActionPerformed

    private void btn_UpdateSPActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_UpdateSPActionPerformed
        // TODO add your handling code here:
        try{
            SPChiTiet spct = readFormSPCoID();
  MauSac ms = mauSacDAO.findIdByName(cbo_MauSac.getSelectedItem().toString());
        if (ms != null && ms.isTrangThai()== false) {
            JOptionPane.showMessageDialog(this, "Màu này đã ngừng sản xuất, không thể cập nhật sản phẩm với màu sắc đã ngừng sản xuất!");
            return;
        }

        // ✅ Tương tự kiểm tra kích thước
        KichThuoc kt = kichThuocDAO.findIdByName(cbo_KichCo.getSelectedItem().toString());
        if (kt != null && kt.isTrangThai() == false) {
            JOptionPane.showMessageDialog(this, "Kích cỡ này đã ngừng sản xuất, không thể cập nhật sản phẩm với kích cỡ đã ngừng sản xuất!");
            return;
        }
        
        LoaiSanPham lsp = loaiSanPhamDAO.findIdByName(cbo_LSP.getSelectedItem().toString());
        if(lsp != null && lsp.isTrangThai() == false){
             JOptionPane.showMessageDialog(this, "Loại sản phẩm này đã ngừng sản xuất, không thể cập nhật sản phẩm với loại sản phẩm đã ngừng sản xuất!");
            return;
        }
        ThuongHieu th = thuongHieuDAO.findIdByName(cbo_ThuongHieu.getSelectedItem().toString());
        if(th != null && th.isTrangThai() == false){
            JOptionPane.showMessageDialog(this, "Thương hiệu này đã ngừng sản xuất, không thể cập nhật sản phẩm với thương hiệu đã ngừng sản xuất!");
            return;
        }
            spctdao.update(spct);

            fillTableSPCT();
            JOptionPane.showMessageDialog(this, "Cập nhật sản phẩm thành công!");
        } catch (Exception e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(this, "Cập nhật sản phẩm thất bại!");
        }
    }//GEN-LAST:event_btn_UpdateSPActionPerformed

    private void btn_DeleteSPActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_DeleteSPActionPerformed
        // TODO add your handling code here:
        try {
        int confirm = JOptionPane.showConfirmDialog(
            this,
            "Mày có chắc muốn xóa sản phẩm chi tiết này không?",
            "Xác nhận xóa",
            JOptionPane.YES_NO_OPTION,
            JOptionPane.WARNING_MESSAGE
        );

        if (confirm == JOptionPane.YES_OPTION) {
            spctdao.delete(readFormSPCoID());
            fillTableSPCT();
            JOptionPane.showMessageDialog(this, "Xóa sản phẩm thành công!");
            } else {
                JOptionPane.showMessageDialog(this, "Đã hủy thao tác xóa!");
            }
        } catch (Exception e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(this, "Xóa sản phẩm thất bại!");
        }
    }//GEN-LAST:event_btn_DeleteSPActionPerformed

    private void tbl_SPCTMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tbl_SPCTMouseClicked
        // TODO add your handling code here:
        index = tbl_SPCT.getSelectedRow();
        txt_IDSP.setText(tbl_SPCT.getValueAt(index, 0).toString());
        txt_MaSPCT.setText(tbl_SPCT.getValueAt(index, 1).toString());
        txt_TenSP.setText(tbl_SPCT.getValueAt(index, 2).toString());
        cbo_ThuongHieu.setSelectedItem(tbl_SPCT.getValueAt(index, 3).toString());
        cbo_LSP.setSelectedItem(tbl_SPCT.getValueAt(index, 4).toString());
        cbo_MauSac.setSelectedItem(tbl_SPCT.getValueAt(index, 5).toString());
        cbo_KichCo.setSelectedItem(tbl_SPCT.getValueAt(index, 6).toString());
        txt_SoLuong.setText(tbl_SPCT.getValueAt(index, 7).toString());
        txt_DonGia.setText(tbl_SPCT.getValueAt(index, 8).toString());
//        txt_MoTa.setText(tbl_SPCT.getValueAt(index, 9).toString());
        String tt;
        tt = tbl_SPCT.getValueAt(index, 9).toString();
        if(tt.equalsIgnoreCase("Đang Sản Xuất")){
            rdo_Dang.setSelected(true);
        } else {
            rdo_Ngung.setSelected(true);
        }
    }//GEN-LAST:event_tbl_SPCTMouseClicked

    private void cbo_KichCoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cbo_KichCoActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_cbo_KichCoActionPerformed

    private void tbl_BangSPMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tbl_BangSPMouseClicked
        // TODO add your handling code here:
        index = tbl_BangSP.getSelectedRow();
        txt_IDSanPham.setText(tbl_BangSP.getValueAt(index, 0).toString());
        txt_MaSanPham.setText(tbl_BangSP.getValueAt(index, 1).toString());
        txt_TenSanPham.setText(tbl_BangSP.getValueAt(index, 2).toString());
        cbo_LSP2.setSelectedItem(tbl_BangSP.getValueAt(index, 3).toString());
        cbo_TH.setSelectedItem(tbl_BangSP.getValueAt(index, 4).toString());
        String tt;
        tt = tbl_BangSP.getValueAt(index, 5).toString();
        if(tt.equalsIgnoreCase("Đang Sản Xuất")){
            rdo_DangSXSP.setSelected(true);
        } else {
            rdo_NgungSXSP.setSelected(true);
        }
        
        if(evt.getClickCount() == 2){
            int row = tbl_BangSP.getSelectedRow();
            System.out.println("Đã click đúp");
            tp_BangSP.setSelectedIndex(2);
            if(row != -1){
            int idSP = (int) tbl_BangSP.getValueAt(row, 0);
            String maSP = tbl_BangSP.getValueAt(row, 1).toString();
            String tenSP = tbl_BangSP.getValueAt(row, 2).toString();

            txt_MaSPCT.setText(maSP);
            txt_TenSP.setText(tenSP);
            String maSPCT = "SPCT" + maSP.replace("SP", "");  
            txt_MaSPCT.setText(maSPCT);
            fillTableSPCTTheoSanPham(idSP);
                List<SPChiTiet> list = spctdao.getByIdSanPham(idSP);
                DefaultTableModel modelSanPhamLoc = (DefaultTableModel) tbl_SPCT.getModel();
                modelSanPhamLoc.setRowCount(0);
                
                if(list.isEmpty()){
                    JOptionPane.showMessageDialog(this, "Sản phẩm này chưa có thuộc tính nào! Vui lòng thêm mới!");
                    
                    String loaiSP = tbl_BangSP.getValueAt(row, 3).toString();
                    String thuongHieu = tbl_BangSP.getValueAt(row, 4).toString();
                    cbo_LSP.setSelectedItem(loaiSP);
                    cbo_ThuongHieu.setSelectedItem(thuongHieu);
                    cbo_MauSac.setSelectedIndex(-1);
                    cbo_KichCo.setSelectedIndex(-1);
                    txt_SoLuong.setText("");
                    txt_DonGia.setText("");
                    rdo_Dang.setSelected(true);
                } else {
                                for(SPChiTiet spct: list){
                    modelSanPhamLoc.addRow(new Object[]{
                       spct.getIdSPCT(),
                        spct.getMaSPCT(),
                        spct.getTenSanPham(),
                        spct.getThuongHieu(),
                        spct.getLoaiSanPham(),
                        spct.getMauSac(),
                        spct.getKichThuoc(),
                        spct.getSoLuong(),
                        spct.getDonGia(),
                        spct.isTrangThai() ? "Đang sản xuất" : "Ngừng sản Xuất"
                    });
                }
               }

            }
        }
        tbl_BangSP.setDefaultEditor(Object.class, null);

    }//GEN-LAST:event_tbl_BangSPMouseClicked

    private void btn_ThemSanPhamActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_ThemSanPhamActionPerformed
        // TODO add your handling code here:
            try {
            SanPham sp = readFormSanPham();
            sp.setMa(sanPhamDAO.getNextMaSP());
            // check trùng mã
            if (sanPhamDAO.findByMa(sp.getMa()) != null) {
                JOptionPane.showMessageDialog(this, "Mã sản phẩm đã tồn tại!");
                return;
            }

            // check trùng tên
            if (sanPhamDAO.findByTen(sp.getTen()) != null) {
                JOptionPane.showMessageDialog(this, "Tên sản phẩm đã tồn tại!");
                return;
            }
                LoaiSanPham lsp = loaiSanPhamDAO.findIdByName(cbo_LSP2.getSelectedItem().toString());
                if(lsp != null && lsp.isTrangThai() == false){
                     JOptionPane.showMessageDialog(this, "Loại sản phẩm này đã ngừng sản xuất, không thể thêm SPCT mới với loại sản phẩm đã ngừng sản xuất!");
                    return;
                }
                ThuongHieu th = thuongHieuDAO.findIdByName(cbo_TH.getSelectedItem().toString());
                if(th != null && th.isTrangThai() == false){
                    JOptionPane.showMessageDialog(this, "Thương hiệu này đã ngừng sản xuất, không thể thêm SPCT mới với thương hiệu đã ngừng sản xuất!");
                    return;
                }
            sanPhamDAO.add(sp);
            List<SanPham> list = sanPhamDAO.layTenTT(); // load lại
            fillTableSP(list);

            JOptionPane.showMessageDialog(this, "Thêm sản phẩm thành công!");
        } catch (Exception e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(this, "Thêm sản phẩm thất bại!");
        }
    }//GEN-LAST:event_btn_ThemSanPhamActionPerformed

    private void btn_SuaSanPhamActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_SuaSanPhamActionPerformed
        // TODO add your handling code here:
         try {
         sanPhamDAO.update(readFormSanPhamUP());
        List<SanPham> sp = sanPhamDAO.layTenTT();
        LoaiSanPham lsp = loaiSanPhamDAO.findIdByName(cbo_LSP2.getSelectedItem().toString());
        if(lsp != null && lsp.isTrangThai() == false){
             JOptionPane.showMessageDialog(this, "Loại sản phẩm này đã ngừng sản xuất, không thể cập nhật sản phẩm mới với loại sản phẩm đã ngừng sản xuất!");
            return;
        }
        ThuongHieu th = thuongHieuDAO.findIdByName(cbo_TH.getSelectedItem().toString());
        if(th != null && th.isTrangThai() == false){
            JOptionPane.showMessageDialog(this, "Thương hiệu này đã ngừng sản xuất, không thể cập nhật sản phẩm mới với thương hiệu đã ngừng sản xuất!");
            return;
        }
        fillTableSP(sp);
            JOptionPane.showMessageDialog(this, "Cập nhật thành công!");
        } catch (Exception e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(this, "Cập nhật thất bại! Vui lòng chọn và sửa dữ liệu!");
        }
    }//GEN-LAST:event_btn_SuaSanPhamActionPerformed

    private void btn_XoaSanPhamActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_XoaSanPhamActionPerformed
        // TODO add your handling code here:
        try {
        int confirm = JOptionPane.showConfirmDialog(
            this,
            "Bạn có chắc muốn xóa sản phẩm này không?",
            "Xác nhận xóa",
            JOptionPane.YES_NO_OPTION,
            JOptionPane.QUESTION_MESSAGE
        );

        if (confirm == JOptionPane.YES_OPTION) {
            sanPhamDAO.delete(readFormSanPhamUP());
            List<SanPham> sp = sanPhamDAO.layTenTT();
            fillTableSP(sp);
            JOptionPane.showMessageDialog(this, "Xóa thành công!");
            } else {
                JOptionPane.showMessageDialog(this, "Đã hủy xóa!");
            }
            } catch (Exception e) {
                e.printStackTrace();
                JOptionPane.showMessageDialog(this, "Xóa thất bại!");
            }
    }//GEN-LAST:event_btn_XoaSanPhamActionPerformed

    private void btn_TimKiemActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_TimKiemActionPerformed
        // TODO add your handling code here:
        String key = txt_TKSP.getText().trim();
        List<SanPham> foundSanPham = sanPhamDAO.findByName(key);
        foundSanPham.forEach(p -> System.out.println(p.getTen()));
        
        fillTableSP(foundSanPham);
    }//GEN-LAST:event_btn_TimKiemActionPerformed

    private void btn_BanHangMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_btn_BanHangMouseEntered
        // TODO add your handling code here:
        btn_BanHang.setBackground(new Color(0,102,255));
    }//GEN-LAST:event_btn_BanHangMouseEntered

    private void btn_BanHangMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_btn_BanHangMouseExited
        // TODO add your handling code here:
        btn_BanHang.setBackground(new Color(51, 204, 255));
    }//GEN-LAST:event_btn_BanHangMouseExited

    private void btn_BanHangActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_BanHangActionPerformed
        // TODO add your handling code here:
        pnlContent.removeAll();
        loadPanel(banHangPanel); // dùng panel đã tạo sẵn
        pnlContent.revalidate();
        pnlContent.repaint();
    }//GEN-LAST:event_btn_BanHangActionPerformed

    private void btn_HoaDonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_HoaDonActionPerformed
        // TODO add your handling code here:
        pnlContent.removeAll();
        loadPanel(new TestHoaDonJPanel());
        pnlContent.revalidate();
        pnlContent.repaint();
    }//GEN-LAST:event_btn_HoaDonActionPerformed

    private void btn_HoaDonMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_btn_HoaDonMouseEntered
        // TODO add your handling code here:
        btn_HoaDon.setBackground(new Color(0,102,255));
    }//GEN-LAST:event_btn_HoaDonMouseEntered

    private void btn_HoaDonMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_btn_HoaDonMouseExited
        // TODO add your handling code here:
        btn_HoaDon.setBackground(new Color(51, 204, 255));
    }//GEN-LAST:event_btn_HoaDonMouseExited

    private void btn_KhuyenMaiActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_KhuyenMaiActionPerformed
        // TODO add your handling code here:
        pnlContent.removeAll();
        loadPanel(new KhuyenMai());
        pnlContent.revalidate();
        pnlContent.repaint();
    }//GEN-LAST:event_btn_KhuyenMaiActionPerformed

    private void btn_KhachHangActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_KhachHangActionPerformed
        // TODO add your handling code here:
        pnlContent.removeAll();
        loadPanel(new KhachHangPanel());
        pnlContent.revalidate();
        pnlContent.repaint();
    }//GEN-LAST:event_btn_KhachHangActionPerformed

    private void btn_KhachHangMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_btn_KhachHangMouseEntered
        // TODO add your handling code here:
        btn_KhachHang.setBackground(new Color(0,102,255));
    }//GEN-LAST:event_btn_KhachHangMouseEntered

    private void btn_KhachHangMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_btn_KhachHangMouseExited
        // TODO add your handling code here:
        btn_KhachHang.setBackground(new Color(51, 204, 255));
    }//GEN-LAST:event_btn_KhachHangMouseExited

    private void btn_KhuyenMaiMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_btn_KhuyenMaiMouseEntered
        // TODO add your handling code here:
        btn_KhuyenMai.setBackground(new Color(0,102,255));
    }//GEN-LAST:event_btn_KhuyenMaiMouseEntered

    private void btn_KhuyenMaiMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_btn_KhuyenMaiMouseExited
        // TODO add your handling code here:
        btn_KhuyenMai.setBackground(new Color(51, 204, 255));
    }//GEN-LAST:event_btn_KhuyenMaiMouseExited

    private void btn_DangXuatMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_btn_DangXuatMouseEntered
        // TODO add your handling code here:
        btn_DangXuat.setBackground(new Color(0,102,255));
    }//GEN-LAST:event_btn_DangXuatMouseEntered

    private void btn_DangXuatMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_btn_DangXuatMouseExited
        // TODO add your handling code here:
        btn_DangXuat.setBackground(new Color(51, 204, 255));
    }//GEN-LAST:event_btn_DangXuatMouseExited

    private void btn_DangXuatActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_DangXuatActionPerformed
        // TODO add your handling code here:
        int confirm = JOptionPane.showConfirmDialog(this, "Bạn có muốn đăng xuất không?", 
                "Xác nhận đăng xuất", JOptionPane.YES_NO_OPTION);
        
        if(confirm == JOptionPane.YES_NO_OPTION){
        this.dispose();
        }
        
        LoginJFrame login = new LoginJFrame();
        login.setLocationRelativeTo(null);
        login.setVisible(true);
    }//GEN-LAST:event_btn_DangXuatActionPerformed

    private void btn_LamMoiSPCTActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_LamMoiSPCTActionPerformed
    // TODO add your handling code here:
        fillTableSPCT();
        fillComboBoxKT();
        fillComboBoxMS();
        fillComboBoxTH();
        fillComboBoxTT();
    }//GEN-LAST:event_btn_LamMoiSPCTActionPerformed

    private void btn_LamMoiSPActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_LamMoiSPActionPerformed
        // TODO add your handling code here:
        
        List<SanPham> sp = sanPhamDAO.layTenTT();
        fillTableSP(sp);
       fillComboBoxTH2();
       fillComboBoxTT2();
    }//GEN-LAST:event_btn_LamMoiSPActionPerformed

    private void btn_LamMoiActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_LamMoiActionPerformed
        // TODO add your handling code here:
                txt_ID.setText("");
            txt_Ma.setText("");
            txt_Ten.setText("");

            // Bỏ chọn radio button
            buttonGroup2.clearSelection();
    }//GEN-LAST:event_btn_LamMoiActionPerformed

    /**
     * @param args the command line arguments
     */
//    public static void main(String args[]) {
//        /* Set the Nimbus look and feel */
//        //<editor-fold defaultstate="collapsed" desc=" Look and feel setting code (optional) ">
//        /* If Nimbus (introduced in Java SE 6) is not available, stay with the default look and feel.
//         * For details see http://download.oracle.com/javase/tutorial/uiswing/lookandfeel/plaf.html 
//         */
//        try {
//            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
//                if ("Nimbus".equals(info.getName())) {
//                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
//                    break;
//                }
//            }
//        } catch (ClassNotFoundException ex) {
//            java.util.logging.Logger.getLogger(MainJframe.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
//        } catch (InstantiationException ex) {
//            java.util.logging.Logger.getLogger(MainJframe.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
//        } catch (IllegalAccessException ex) {
//            java.util.logging.Logger.getLogger(MainJframe.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
//        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
//            java.util.logging.Logger.getLogger(MainJframe.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
//        }
//        //</editor-fold>
//
//        /* Create and display the form */
//        java.awt.EventQueue.invokeLater(new Runnable() {
//            public void run() {
//                new MainJframe().setVisible(true);
//            }
//        });
//    }
        public static void main(String args[]) {
        /* Set the Nimbus look and feel */
        //<editor-fold defaultstate="collapsed" desc=" Look and feel setting code (optional) ">
        /* If Nimbus (introduced in Java SE 6) is not available, stay with the default look and feel.
         * For details see http://download.oracle.com/javase/tutorial/uiswing/lookandfeel/plaf.html 
         */
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ClassNotFoundException ex) {
            java.util.logging.Logger.getLogger(LoginJFrame.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(LoginJFrame.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(LoginJFrame.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(LoginJFrame.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new LoginJFrame().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btn_BanHang;
    private javax.swing.JButton btn_CapNhat;
    private javax.swing.JButton btn_DangXuat;
    private javax.swing.JButton btn_DeleteSP;
    private javax.swing.JButton btn_HoaDon;
    private javax.swing.JButton btn_KhachHang;
    private javax.swing.JButton btn_KhuyenMai;
    private javax.swing.JButton btn_LamMoi;
    private javax.swing.JButton btn_LamMoiSP;
    private javax.swing.JButton btn_LamMoiSPCT;
    private javax.swing.JButton btn_NhanVien;
    private javax.swing.JButton btn_SanPham;
    private javax.swing.JButton btn_SuaSanPham;
    private javax.swing.JButton btn_Them;
    private javax.swing.JButton btn_ThemSanPham;
    private javax.swing.JButton btn_TimKiem;
    private javax.swing.JButton btn_UpdateSP;
    private javax.swing.JButton btn_Xoa;
    private javax.swing.JButton btn_XoaSanPham;
    private javax.swing.JButton btn__ThemSP;
    private javax.swing.ButtonGroup buttonGroup1;
    private javax.swing.ButtonGroup buttonGroup2;
    private javax.swing.ButtonGroup buttonGroup3;
    private javax.swing.ButtonGroup buttonGroup4;
    private javax.swing.JComboBox<String> cbo_KichCo;
    private javax.swing.JComboBox<String> cbo_LSP;
    private javax.swing.JComboBox<String> cbo_LSP2;
    private javax.swing.JComboBox<String> cbo_MauSac;
    private javax.swing.JComboBox<String> cbo_TH;
    private javax.swing.JComboBox<String> cbo_ThuongHieu;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel10;
    private javax.swing.JLabel jLabel14;
    private javax.swing.JLabel jLabel15;
    private javax.swing.JLabel jLabel16;
    private javax.swing.JLabel jLabel17;
    private javax.swing.JLabel jLabel18;
    private javax.swing.JLabel jLabel19;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel20;
    private javax.swing.JLabel jLabel21;
    private javax.swing.JLabel jLabel22;
    private javax.swing.JLabel jLabel23;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JLabel jLable10;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel10;
    private javax.swing.JPanel jPanel11;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JPanel jPanel4;
    private javax.swing.JPanel jPanel5;
    private javax.swing.JPanel jPanel6;
    private javax.swing.JPanel jPanel7;
    private javax.swing.JPanel jPanel8;
    private javax.swing.JPanel jPanel9;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JScrollPane jScrollPane3;
    private javax.swing.JPanel pnlContent;
    private javax.swing.JPanel pnlSideBar;
    private javax.swing.JRadioButton rdo_Dang;
    private javax.swing.JRadioButton rdo_DangSX;
    private javax.swing.JRadioButton rdo_DangSXSP;
    private javax.swing.JRadioButton rdo_KichThuoc;
    private javax.swing.JRadioButton rdo_LoaiSanPham;
    private javax.swing.JRadioButton rdo_MauSac;
    private javax.swing.JRadioButton rdo_Ngung;
    private javax.swing.JRadioButton rdo_NgungSX;
    private javax.swing.JRadioButton rdo_NgungSXSP;
    private javax.swing.JRadioButton rdo_ThuongHieu;
    private javax.swing.JTable tbl_BangSP;
    private javax.swing.JTable tbl_SPCT;
    private javax.swing.JTable tbl_ThuocTinh;
    private javax.swing.JTabbedPane tp_BangSP;
    private javax.swing.JTextField txt_DonGia;
    private javax.swing.JTextField txt_ID;
    private javax.swing.JTextField txt_IDSP;
    private javax.swing.JTextField txt_IDSanPham;
    private javax.swing.JTextField txt_Ma;
    private javax.swing.JTextField txt_MaSPCT;
    private javax.swing.JTextField txt_MaSanPham;
    private javax.swing.JTextField txt_SoLuong;
    private javax.swing.JTextField txt_TKSP;
    private javax.swing.JTextField txt_Ten;
    private javax.swing.JTextField txt_TenSP;
    private javax.swing.JTextField txt_TenSanPham;
    // End of variables declaration//GEN-END:variables
}
