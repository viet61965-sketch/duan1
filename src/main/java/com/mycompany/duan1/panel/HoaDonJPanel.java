/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JPanel.java to edit this template
 */
package com.mycompany.duan1.panel;

import com.mycompany.duan1.DAO.HTThanhToanDAO;
import com.mycompany.duan1.DAO.HoaDonChiTietDAO;
import com.mycompany.duan1.DAO.HoaDonDAO;
import com.mycompany.duan1.DAO.KhachHangDao;
import com.mycompany.duan1.DAO.NhanVienDAO11;
import com.mycompany.duan1.entity.HTThanhToan;
import com.mycompany.duan1.entity.HoaDon;
import com.mycompany.duan1.entity.HoaDonChiTiet;
import java.time.Year;
import java.util.List;
import javax.swing.DefaultComboBoxModel;
import javax.swing.table.DefaultTableModel;

/**
 *
 * @author nvq08
 */
public class HoaDonJPanel extends javax.swing.JPanel {
private HTThanhToanDAO htttdao;
private HoaDonDAO hoaDonDAO;
private NhanVienDAO11 nhanVienDAO;
private KhachHangDao khachHangDAO;
private HoaDonChiTietDAO hoaDonChiTietDAO;
    /**
     * Creates new form HoaDonJPanel
     */
    public HoaDonJPanel() {
        initComponents();
        htttdao = new HTThanhToanDAO();
        hoaDonDAO = new HoaDonDAO();
        nhanVienDAO = new NhanVienDAO11();
        khachHangDAO = new KhachHangDao();
        hoaDonChiTietDAO = new HoaDonChiTietDAO();
        cbo_TT.setModel(new DefaultComboBoxModel<>(new String[]{
                "Tất cả", 
                "0 - 500,000 VND", 
                "500,000 - 1,000,000 VND", 
                "1,000,000 - 2,000,000 VND", 
                "> 2,000,000 VND"
            }));
            cbo_TT.setSelectedIndex(0); // đảm bảo không null

        //FillComboBox HTTT
        fillComboBoxHTTT();
        cbo_HTTT.setSelectedIndex(0); // Đảm bảo luôn có selection là "Tất cả"

        

        
        //Fill Cbo Tháng
        fillCboThang();
        //Fill Cbo Năm
        fillCboNam();
        //Fil Loc
        fillComboBoxTTTT();
        
    }
   
    
    private void fillComboBoxHTTT(){
        cbo_HTTT.removeAllItems();
        cbo_HTTT.addItem("Tất cả");
    List<HTThanhToan> htt = htttdao.getAll();
            for(HTThanhToan httt: htt){
                cbo_HTTT.addItem(httt.getTenHTTT());
        }
    }
    
    private void fillComboBoxTTTT(){
        cbo_TTTT.addItem("Tất cả");
        cbo_TTTT.addItem("Đã Thanh Toán");
        cbo_TTTT.addItem("Đã Hủy");
    }
    
    
    private void fillCboTongTien(){
        DefaultComboBoxModel<String> modelTT = (DefaultComboBoxModel<String>) cbo_TT.getModel();
        modelTT.addElement("Tất cả");
        
        modelTT.addElement("0 VND - 500,000 VND");
        modelTT.addElement("500,000 - 1,000,000 VND");
        modelTT.addElement("1,000,000 - 2,000,000 VND");
        modelTT.addElement("2,000,000 - 5,000,000 VND");
        modelTT.addElement("Trên 5,000,000 VND");
    }
    
    private void fillCboThang(){
        DefaultComboBoxModel<String> modelThang = (DefaultComboBoxModel<String>) cbo_Thang.getModel();
        modelThang.addElement("Tất cả");
        for(int i = 1; i<=12; i++){
        modelThang.addElement(String.valueOf(i));
        }
    }
    
    private void fillCboNam(){
        DefaultComboBoxModel<String> modelNam = (DefaultComboBoxModel<String>) cbo_Nam.getModel();
        modelNam.addElement("Tất cả");
        int namHienTai = Year.now().getValue();
        for(int i = namHienTai; i > namHienTai - 10; i--){
            modelNam.addElement(String.valueOf(i));
        }
    }
    
    
    
    private void fillTableHoaDon(){
        DefaultTableModel modelHoaDon = (DefaultTableModel) tbl_HoaDon.getModel();
        tbl_HoaDon.setModel(modelHoaDon);
        modelHoaDon.setRowCount(0);
        
        List<HoaDon> hd = hoaDonDAO.getBangHD();
        for(HoaDon hoadon: hd){
            modelHoaDon.addRow(new Object[]{
                hoadon.getId(),
                hoadon.getTongTien(),
                hoadon.getTenHTTT(),
                hoadon.getNgayMuaHang(),
                hoadon.isTrangThai() ? "Đã Hủy" : "Đã Thanh Toán",
                hoadon.getMaNhanVien(),
                hoadon.getTenNhanVien(),
                hoadon.getMaKhachHang(),
                hoadon.getTenKhachHang(),
                hoadon.getPhanTramGiam()
            });
        }
    }
    private void fillTableHDLoc(){
        
        DefaultTableModel modelLoc = (DefaultTableModel) tbl_HoaDon.getModel();
        modelLoc.setRowCount(0);
        String tongTien = cbo_TT.getSelectedItem() != null ? cbo_TT.getSelectedItem().toString() : "Tất cả";
        String thang = cbo_Thang.getSelectedItem() != null ? cbo_Thang.getSelectedItem().toString() : "Tất cả";
        String nam = cbo_Nam.getSelectedItem() != null ? cbo_Nam.getSelectedItem().toString() : "Tất cả";
        String httt = cbo_HTTT.getSelectedItem() != null ? cbo_HTTT.getSelectedItem().toString().trim() : "Tất cả";
        String tttt = cbo_TTTT.getSelectedItem() != null ? cbo_TTTT.getSelectedItem().toString().trim() : "Tất cả";
        
        Double min = null, max = null;
        switch (tongTien) {
            case "0 - 500,000 VND":
                min = 0.0; max = 500000.0; break;
            case "500,000 - 1,000,000 VND":
                min = 500000.0; max = 1000000.0; break;
            case "1,000,000 - 2,000,000 VND":
                min = 1000000.0; max = 2000000.0; break;
            case "> 2,000,000 VND":
                min = 2000000.0; max = Double.MAX_VALUE; break;
            case "Tất cả":
                min = null; max = null; break;
        }

        
        int t = thang.equals("Tất cả") ? -1: Integer.parseInt(thang);
        int n = nam.equals("Tất cả") ? -1 : Integer.parseInt(nam);

        List<HoaDon> hd = hoaDonDAO.getByLoc(t, n, min, max, httt, tttt);
        for (HoaDon hoadon : hd) {
            modelLoc.addRow(new Object[]{
                hoadon.getId(),
                hoadon.getTongTien(),

                hoadon.getTenHTTT(),
                hoadon.getNgayMuaHang(),
                hoadon.isTrangThai() ? "Đã Thanh Toán" : "Đã Hủy",
                hoadon.getMaNhanVien(),
                hoadon.getTenNhanVien(),
                hoadon.getMaKhachHang(),
                hoadon.getTenKhachHang(),
                hoadon.getPhanTramGiam()
            });
        }
    }
    
    private void fillTableHDCT(String maHD){
        DefaultTableModel modelHDCT = (DefaultTableModel) tbl_HDCT.getModel();
        modelHDCT.setRowCount(0);
        
        List<HoaDonChiTiet> ct = hoaDonChiTietDAO.getByMaHoaDon(maHD);
        for(HoaDonChiTiet hoaDonChiTiet: ct){
            modelHDCT.addRow(new Object[]{
                hoaDonChiTiet.getId(),
                hoaDonChiTiet.getIdSPCT(),
                hoaDonChiTiet.getTenSP(),
                hoaDonChiTiet.getSoLuong(),
                hoaDonChiTiet.getDonGia(),
                hoaDonChiTiet.getThanhTien()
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

        jPanel1 = new javax.swing.JPanel();
        jPanel3 = new javax.swing.JPanel();
        jScrollPane2 = new javax.swing.JScrollPane();
        tbl_HoaDon = new javax.swing.JTable();
        jPanel4 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        cbo_HTTT = new javax.swing.JComboBox<>();
        jPanel6 = new javax.swing.JPanel();
        jLabel3 = new javax.swing.JLabel();
        cbo_TT = new javax.swing.JComboBox<>();
        jPanel7 = new javax.swing.JPanel();
        jLabel4 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        cbo_Thang = new javax.swing.JComboBox<>();
        cbo_Nam = new javax.swing.JComboBox<>();
        jPanel8 = new javax.swing.JPanel();
        jLabel6 = new javax.swing.JLabel();
        cbo_TTTT = new javax.swing.JComboBox<>();
        jPanel2 = new javax.swing.JPanel();
        jScrollPane1 = new javax.swing.JScrollPane();
        tbl_HDCT = new javax.swing.JTable();

        jPanel3.setBorder(javax.swing.BorderFactory.createTitledBorder(null, "Hóa Đơn", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Segoe UI", 0, 24))); // NOI18N

        tbl_HoaDon.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null, null, null}
            },
            new String [] {
                "ID", "Tổng Tiền", "Hình Thức Thanh Toán", "Ngày Lập Hóa Đơn", "Trạng Thái", "Mã NV", "Tên NV", "Mã Khách Hàng", "Tên Khách Hàng", "Khuyến Mãi"
            }
        ));
        tbl_HoaDon.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tbl_HoaDonMouseClicked(evt);
            }
        });
        jScrollPane2.setViewportView(tbl_HoaDon);

        jPanel4.setBorder(javax.swing.BorderFactory.createEtchedBorder());

        jLabel1.setFont(new java.awt.Font("Segoe UI", 0, 16)); // NOI18N
        jLabel1.setText("Hình Thức Thanh Toán:");

        cbo_HTTT.setFont(new java.awt.Font("Segoe UI", 0, 16)); // NOI18N
        cbo_HTTT.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cbo_HTTTActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel4Layout = new javax.swing.GroupLayout(jPanel4);
        jPanel4.setLayout(jPanel4Layout);
        jPanel4Layout.setHorizontalGroup(
            jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel4Layout.createSequentialGroup()
                .addGap(21, 21, 21)
                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(cbo_HTTT, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jLabel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addContainerGap(39, Short.MAX_VALUE))
        );
        jPanel4Layout.setVerticalGroup(
            jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel4Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 37, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(cbo_HTTT, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        jPanel6.setBorder(javax.swing.BorderFactory.createEtchedBorder());

        jLabel3.setFont(new java.awt.Font("Segoe UI", 0, 16)); // NOI18N
        jLabel3.setText("Tổng Tiền:");

        cbo_TT.setFont(new java.awt.Font("Segoe UI", 0, 16)); // NOI18N
        cbo_TT.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cbo_TTActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel6Layout = new javax.swing.GroupLayout(jPanel6);
        jPanel6.setLayout(jPanel6Layout);
        jPanel6Layout.setHorizontalGroup(
            jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel6Layout.createSequentialGroup()
                .addGap(21, 21, 21)
                .addGroup(jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel6Layout.createSequentialGroup()
                        .addComponent(jLabel3, javax.swing.GroupLayout.PREFERRED_SIZE, 140, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(0, 0, Short.MAX_VALUE))
                    .addComponent(cbo_TT, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addContainerGap())
        );
        jPanel6Layout.setVerticalGroup(
            jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel6Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel3, javax.swing.GroupLayout.PREFERRED_SIZE, 37, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(cbo_TT, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(16, Short.MAX_VALUE))
        );

        jPanel7.setBorder(javax.swing.BorderFactory.createEtchedBorder());

        jLabel4.setFont(new java.awt.Font("Segoe UI", 0, 16)); // NOI18N
        jLabel4.setText("Tháng:");

        jLabel5.setFont(new java.awt.Font("Segoe UI", 0, 16)); // NOI18N
        jLabel5.setText("Năm:");

        cbo_Thang.setFont(new java.awt.Font("Segoe UI", 0, 16)); // NOI18N
        cbo_Thang.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cbo_ThangActionPerformed(evt);
            }
        });

        cbo_Nam.setFont(new java.awt.Font("Segoe UI", 0, 16)); // NOI18N
        cbo_Nam.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cbo_NamActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel7Layout = new javax.swing.GroupLayout(jPanel7);
        jPanel7.setLayout(jPanel7Layout);
        jPanel7Layout.setHorizontalGroup(
            jPanel7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel7Layout.createSequentialGroup()
                .addGap(15, 15, 15)
                .addComponent(jLabel4, javax.swing.GroupLayout.PREFERRED_SIZE, 69, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(jLabel5, javax.swing.GroupLayout.PREFERRED_SIZE, 69, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(28, 28, 28))
            .addGroup(jPanel7Layout.createSequentialGroup()
                .addComponent(cbo_Thang, javax.swing.GroupLayout.PREFERRED_SIZE, 95, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 26, Short.MAX_VALUE)
                .addComponent(cbo_Nam, javax.swing.GroupLayout.PREFERRED_SIZE, 95, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
        );
        jPanel7Layout.setVerticalGroup(
            jPanel7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel7Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel4, javax.swing.GroupLayout.PREFERRED_SIZE, 37, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel5, javax.swing.GroupLayout.PREFERRED_SIZE, 37, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(cbo_Thang)
                    .addComponent(cbo_Nam))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        jPanel8.setBorder(javax.swing.BorderFactory.createEtchedBorder());

        jLabel6.setFont(new java.awt.Font("Segoe UI", 0, 16)); // NOI18N
        jLabel6.setText("Trạng Thái Thanh Toán");

        cbo_TTTT.setFont(new java.awt.Font("Segoe UI", 0, 16)); // NOI18N
        cbo_TTTT.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cbo_TTTTActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel8Layout = new javax.swing.GroupLayout(jPanel8);
        jPanel8.setLayout(jPanel8Layout);
        jPanel8Layout.setHorizontalGroup(
            jPanel8Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel8Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel8Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel8Layout.createSequentialGroup()
                        .addComponent(jLabel6)
                        .addGap(0, 8, Short.MAX_VALUE))
                    .addComponent(cbo_TTTT, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addContainerGap())
        );
        jPanel8Layout.setVerticalGroup(
            jPanel8Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel8Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel6, javax.swing.GroupLayout.PREFERRED_SIZE, 37, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(cbo_TTTT, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout jPanel3Layout = new javax.swing.GroupLayout(jPanel3);
        jPanel3.setLayout(jPanel3Layout);
        jPanel3Layout.setHorizontalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addGap(73, 73, 73)
                .addComponent(jPanel4, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(93, 93, 93)
                .addComponent(jPanel8, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(107, 107, 107)
                .addComponent(jPanel6, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(jPanel7, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(23, 23, 23))
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 1228, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 1, Short.MAX_VALUE))
        );
        jPanel3Layout.setVerticalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel3Layout.createSequentialGroup()
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(jPanel6, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jPanel7, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jPanel4, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jPanel8, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 277, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        jPanel2.setBorder(javax.swing.BorderFactory.createTitledBorder(null, "Hóa Đơn Chi Tiết", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Segoe UI", 0, 24))); // NOI18N

        tbl_HDCT.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null}
            },
            new String [] {
                "Mã HĐCT", "Mã Sản Phẩm", "Tên Sản Phẩm", "Số Lượng", "Đơn Giá", "Thành Tiền"
            }
        ));
        jScrollPane1.setViewportView(tbl_HDCT);

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel2Layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 1221, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(77, 77, 77))
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 214, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(jPanel3, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, 1239, Short.MAX_VALUE))
                .addGap(0, 49, Short.MAX_VALUE))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addComponent(jPanel3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
        );
    }// </editor-fold>//GEN-END:initComponents

    private void tbl_HoaDonMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tbl_HoaDonMouseClicked
        // TODO add your handling code here:
        int row = tbl_HoaDon.getSelectedRow();
        if(row >= 0){
            String maHD = tbl_HoaDon.getValueAt(row, 0).toString();
            List<HoaDonChiTiet> list = hoaDonChiTietDAO.getByMaHoaDon(maHD);
            fillTableHDCT(maHD);
        }
    }//GEN-LAST:event_tbl_HoaDonMouseClicked

    private void cbo_TTActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cbo_TTActionPerformed
        // TODO add your handling code here:
        fillTableHDLoc();
    }//GEN-LAST:event_cbo_TTActionPerformed

    private void cbo_ThangActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cbo_ThangActionPerformed
        // TODO add your handling code here:
        fillTableHDLoc();
    }//GEN-LAST:event_cbo_ThangActionPerformed

    private void cbo_NamActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cbo_NamActionPerformed
        // TODO add your handling code here:
        fillTableHDLoc();
    }//GEN-LAST:event_cbo_NamActionPerformed

    private void cbo_HTTTActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cbo_HTTTActionPerformed
        // TODO add your handling code here:
        fillTableHDLoc();
    }//GEN-LAST:event_cbo_HTTTActionPerformed

    private void cbo_TTTTActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cbo_TTTTActionPerformed
        // TODO add your handling code here:
        fillTableHDLoc();
    }//GEN-LAST:event_cbo_TTTTActionPerformed


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JComboBox<String> cbo_HTTT;
    private javax.swing.JComboBox<String> cbo_Nam;
    private javax.swing.JComboBox<String> cbo_TT;
    private javax.swing.JComboBox<String> cbo_TTTT;
    private javax.swing.JComboBox<String> cbo_Thang;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JPanel jPanel4;
    private javax.swing.JPanel jPanel6;
    private javax.swing.JPanel jPanel7;
    private javax.swing.JPanel jPanel8;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JTable tbl_HDCT;
    private javax.swing.JTable tbl_HoaDon;
    // End of variables declaration//GEN-END:variables
}
