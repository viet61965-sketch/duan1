/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JPanel.java to edit this template
 */
package com.mycompany.duan1.panel;


import com.mycompany.duan1.DAO.KhachHangDao;
import com.mycompany.duan1.entity.KhachHang;
import java.util.List;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;

/**
 *
 * @author viet0
 */
public class KhachHangPanel extends javax.swing.JPanel {
    private KhachHangDao khachHangDao;
    private int index = -1;
    private DefaultTableModel model;
    public KhachHangPanel() {
        initComponents();
        khachHangDao = new KhachHangDao();
        model = new DefaultTableModel();
        model.addColumn("Mã KH");
        model.addColumn("Tên KH");
        model.addColumn("Số Điện Thoại");
        model.addColumn("Email");
        model.addColumn("Giới Tính");
        model.addColumn("Địa Chỉ");
        model.addColumn("Trạng Thái");
        tbl_khachhang.setModel(model);
        fillComBoBoxes();
        fillTable();              
        
        //Lọc
    cbo_gt1.addItemListener(new java.awt.event.ItemListener() {
        public void itemStateChanged(java.awt.event.ItemEvent evt) {
            if (evt.getStateChange() == java.awt.event.ItemEvent.SELECTED) {
                fillTableLoc();
            }
        }
    });
    cbo_tt.addItemListener(new java.awt.event.ItemListener() {
        public void itemStateChanged(java.awt.event.ItemEvent evt) {
            if (evt.getStateChange() == java.awt.event.ItemEvent.SELECTED) {
                fillTableLoc();
            }
        }
    });
    // Tìm Kiếm
    txt_timkiem.addKeyListener(new java.awt.event.KeyAdapter() {
    public void keyReleased(java.awt.event.KeyEvent evt) {
        txt_timkiemKeyReleased(evt);
    }
});
    }
    private void fillComBoBoxes() {
        // Điền dữ liệu cho cbo_gt1 (lọc giới tính)
        cbo_gt1.removeAllItems();
        cbo_gt1.addItem("Tất cả");
        cbo_gt1.addItem("Nam");
        cbo_gt1.addItem("Nữ");

        // Điền dữ liệu cho cbo_tt (lọc trạng thái)
        cbo_tt.removeAllItems();
        cbo_tt.addItem("Tất cả");
        cbo_tt.addItem("Còn Hoạt Động");
        cbo_tt.addItem("Ngừng Hoạt Động");
    }
    private void fillTable() {
    model.setRowCount(0);
    List<KhachHang> allKhachHang = khachHangDao.getall();
    for (KhachHang khachHang : allKhachHang) {     
            model.addRow(new Object[]{
                khachHang.getMaKH(),
                khachHang.getTen(),
                khachHang.getSdt(),
                khachHang.getEmail(),
                khachHang.isGioiTinh() ? "Nam" : "Nữ",
                khachHang.getDiaChi(),
                khachHang.isTrangThai() ? "Còn Hoạt Động" : "Ngừng Hoạt Động"
            });
    }
}
    private KhachHang getObjectFromForm() {
        String maKH = txt_ma.getText().trim();
        String tenKH = txt_ten.getText().trim();
        String soDienThoai = txtsdt.getText().trim();
        String email = txt_email.getText().trim();
        boolean gioiTinh = rdo_nam.isSelected();
        String diaChi = txt_diachi.getText().trim(); 
        boolean trangThai = rdo_hd.isSelected();
        return new KhachHang(maKH, tenKH, soDienThoai, email, diaChi, gioiTinh, trangThai);
    }
    private void clearForm() {
        txt_ma.setText("");
        txt_ten.setText("");
        txtsdt.setText("");
        txt_email.setText("");
        txt_diachi.setText("");
        buttonGroup1.clearSelection();
        buttonGroup2.clearSelection();
        index = -1;
    }
    private void fillTableLoc() {
        String selectedGender = (String) cbo_gt1.getSelectedItem();
        String selectedStatus = (String) cbo_tt.getSelectedItem();
        model.setRowCount(0);
        List<KhachHang> allKhachHang = khachHangDao.getall();
        for (KhachHang khachHang : allKhachHang) {
            boolean matchesGender = true;
            boolean matchesStatus = true; // Added a separate flag for status matching
            // Lọc theo Giới tính
            if (!"Tất cả".equals(selectedGender)) {
                if ("Nam".equals(selectedGender) && !khachHang.isGioiTinh()) {
                    matchesGender = false;
                } else if ("Nữ".equals(selectedGender) && khachHang.isGioiTinh()) {
                    matchesGender = false;
                }
            }
            // Lọc theo Trạng thái
            if (!"Tất cả".equals(selectedStatus)) {
                if ("Còn Hoạt Động".equals(selectedStatus) && !khachHang.isTrangThai()) {
                    matchesStatus = false;
                } else if ("Ngừng Hoạt Động".equals(selectedStatus) && khachHang.isTrangThai()) {
                    matchesStatus = false;
                }
            }           
            if (matchesGender && matchesStatus) {
                Object[] rowData = {
                    khachHang.getMaKH(),
                    khachHang.getTen(),
                    khachHang.getSdt(),
                    khachHang.getEmail(),
                    khachHang.isGioiTinh() ? "Nam" : "Nữ",
                    khachHang.getDiaChi(),
                    khachHang.isTrangThai() ? "Còn Hoạt Động" : "Ngừng Hoạt Động" 
                };
                model.addRow(rowData);
            }
        }
    }
    private void txt_timkiemKeyReleased(java.awt.event.KeyEvent evt) {
        String searchTerm = txt_timkiem.getText().trim();
        String lowerCaseSearchTerm = searchTerm.toLowerCase();
        model.setRowCount(0);
        List<KhachHang> allKhachHang = khachHangDao.getall();
        for (KhachHang kh : allKhachHang) {
            if ( (kh.getSdt() != null && kh.getSdt().toLowerCase().contains(lowerCaseSearchTerm)) ||
                 (kh.getTen() != null && kh.getTen().toLowerCase().contains(lowerCaseSearchTerm)) ||
                 (kh.getMaKH() != null && kh.getMaKH().toLowerCase().contains(lowerCaseSearchTerm)) ) {
                Object[] rowData = {
                    kh.getMaKH(),
                    kh.getTen(),
                    kh.getSdt(),
                    kh.getEmail(),
                    kh.isGioiTinh() ? "Nam" : "Nữ",
                    kh.getDiaChi(),
                    kh.isTrangThai() ? "Còn Hoạt Động" : "Ngừng Hoạt Động"
                };
                model.addRow(rowData);
            }
        }
    }
    private boolean isMaKHExist(String maKH) {
    List<KhachHang> allKhachHang = khachHangDao.getall();
    for (KhachHang kh : allKhachHang) {
        if (kh.getMaKH().equalsIgnoreCase(maKH)) {
            return true;
        }
    }
    return false;
}

private boolean isSdtExist(String sdt) {
    List<KhachHang> allKhachHang = khachHangDao.getall();
    for (KhachHang kh : allKhachHang) {
        if (kh.getSdt() != null && kh.getSdt().equalsIgnoreCase(sdt)) {
            return true;
        }
    }
    return false;
}

private boolean isEmailExist(String email) {
    List<KhachHang> allKhachHang = khachHangDao.getall();
    for (KhachHang kh : allKhachHang) {
        if (kh.getEmail() != null && kh.getEmail().equalsIgnoreCase(email)) {
            return true;
        }
    }
    return false;
}
    private boolean validateForm() {
    if (txt_ma.getText().trim().isEmpty()) {
        JOptionPane.showMessageDialog(this, "Mã khách hàng không được để trống.");
        txt_ma.requestFocus();
        return false;
    }
    if (txt_ten.getText().trim().isEmpty()) {
        JOptionPane.showMessageDialog(this, "Tên khách hàng không được để trống.");
        txt_ten.requestFocus();
        return false;
    }
    if (txtsdt.getText().trim().isEmpty()) {
        JOptionPane.showMessageDialog(this, "Số điện thoại không được để trống.");
        txtsdt.requestFocus();
        return false;
    }
    if (txt_email.getText().trim().isEmpty()) {
        JOptionPane.showMessageDialog(this, "Email không được để trống.");
        txt_email.requestFocus();
        return false;
    }
    if (!rdo_nam.isSelected() && !rdo_nu.isSelected()) {
        JOptionPane.showMessageDialog(this, "Vui lòng chọn giới tính.");
        return false;
    }
    if (txt_diachi.getText().trim().isEmpty()) {
        JOptionPane.showMessageDialog(this, "Địa chỉ không được để trống.");
        txt_diachi.requestFocus();
        return false;
    }
    if (!rdo_hd.isSelected() && !rdo_ngunghd.isSelected()) {
        JOptionPane.showMessageDialog(this, "Vui lòng chọn trạng thái.");
        return false;
    }
    return true;
}
    //Nút Thêm
   private void addKhachHang() {
    if (!validateForm()) {
        return; // Dừng lại nếu xác thực thất bại
    }
    String maKH = txt_ma.getText().trim();
    String sdt = txtsdt.getText().trim();
    String email = txt_email.getText().trim();
    // Kiểm tra trùng lặp Mã KH
    if (isMaKHExist(maKH)) {
        JOptionPane.showMessageDialog(this, "Mã khách hàng đã tồn tại.");
        txt_ma.requestFocus();
        return;
    }
    // Kiểm tra trùng lặp Số Điện Thoại
    if (isSdtExist(sdt)) {
        JOptionPane.showMessageDialog(this, "Số điện thoại đã tồn tại.");
        txtsdt.requestFocus();
        return;
    }
    // Kiểm tra trùng lặp Email
    if (isEmailExist(email)) {
        JOptionPane.showMessageDialog(this, "Email đã tồn tại.");
        txt_email.requestFocus();
        return;
    }
    try {
        KhachHang newKH = getObjectFromForm();
        khachHangDao.add(newKH);
        JOptionPane.showMessageDialog(this, "Thêm khách hàng thành công!");
        fillTable();
        clearForm();
    } catch (Exception e) {
        JOptionPane.showMessageDialog(this, "Lỗi khi thêm khách hàng: " + e.getMessage());
    }
}
    //Nút Update
    private void updateKhachHang() {
    if (index == -1) {
        JOptionPane.showMessageDialog(this, "Vui lòng chọn khách hàng để cập nhật.");
        return;
    }
    if (!validateForm()) {
        return; // Dừng lại nếu xác thực thất bại
    }
    try {
        KhachHang updatedKH = getObjectFromForm();
        String maKH_selected_from_table = (String) tbl_khachhang.getValueAt(index, 0);
        String sdt_selected_from_table = (String) tbl_khachhang.getValueAt(index, 2);
        String email_selected_from_table = (String) tbl_khachhang.getValueAt(index, 3);
        // Kiểm tra nếu Mã KH mới khác Mã KH cũ và đã tồn tại
        if (!updatedKH.getMaKH().equalsIgnoreCase(maKH_selected_from_table) && isMaKHExist(updatedKH.getMaKH())) {
             JOptionPane.showMessageDialog(this, "Mã khách hàng mới đã tồn tại.");
             txt_ma.requestFocus();
             return;
        }
        // Kiểm tra nếu SĐT mới khác SĐT cũ và đã tồn tại
        if (!updatedKH.getSdt().equalsIgnoreCase(sdt_selected_from_table) && isSdtExist(updatedKH.getSdt())) {
             JOptionPane.showMessageDialog(this, "Số điện thoại mới đã tồn tại.");
             txtsdt.requestFocus();
             return;
        }
        // Kiểm tra nếu Email mới khác Email cũ và đã tồn tại
        if (!updatedKH.getEmail().equalsIgnoreCase(email_selected_from_table) && isEmailExist(updatedKH.getEmail())) {
             JOptionPane.showMessageDialog(this, "Email mới đã tồn tại.");
             txt_email.requestFocus();
             return;
        }
        List<KhachHang> allKhachHang = khachHangDao.getall();
        int idToUpdate = -1;
        for(KhachHang kh : allKhachHang) {
            if (kh.getMaKH().equals(maKH_selected_from_table)) {
                idToUpdate = kh.getId();
                break;
            }
        }
        if (idToUpdate != -1) {
            updatedKH.setId(idToUpdate); // Set ID cho đối tượng cần cập nhật
            khachHangDao.update(updatedKH);
            JOptionPane.showMessageDialog(this, "Cập nhật khách hàng thành công!");
            fillTable(); 
            clearForm();
        } else {
             JOptionPane.showMessageDialog(this, "Không tìm thấy khách hàng để cập nhật.");
        }
    } catch (Exception e) {
        JOptionPane.showMessageDialog(this, "Lỗi khi cập nhật khách hàng: " + e.getMessage());
    }
}
    // Thêm phương thức này vào lớp KhachHangPanel
private void deleteKhachHang() {
    if (index == -1) {
        JOptionPane.showMessageDialog(this, "Vui lòng chọn khách hàng để xóa.");
        return;
    }

    int confirm = JOptionPane.showConfirmDialog(this, "Bạn có chắc chắn muốn xóa khách hàng này không?", "Xác nhận xóa", JOptionPane.YES_NO_OPTION);
    if (confirm == JOptionPane.YES_OPTION) {
        try {
            // Lấy MaKH từ hàng được chọn
            String maKH_selected = (String) tbl_khachhang.getValueAt(index, 0);

            // Tìm ID của khách hàng dựa trên MaKH
            List<KhachHang> allKhachHang = khachHangDao.getall();
            int idToDelete = -1;
            for(KhachHang kh : allKhachHang) {
                if (kh.getMaKH().equals(maKH_selected)) {
                    idToDelete = kh.getId();
                    break;
                }
            }

            if (idToDelete != -1) {
                khachHangDao.delete(idToDelete);
                JOptionPane.showMessageDialog(this, "Xóa khách hàng thành công!");
                fillTable();
                clearForm();
            } else {
                JOptionPane.showMessageDialog(this, "Không tìm thấy khách hàng để xóa.");
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Lỗi khi xóa khách hàng: " + e.getMessage());
        }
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
        pnl_kh = new javax.swing.JPanel();
        jPanel1 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        txt_ma = new javax.swing.JTextField();
        txtsdt = new javax.swing.JTextField();
        txt_ten = new javax.swing.JTextField();
        rdo_nam = new javax.swing.JRadioButton();
        rdo_nu = new javax.swing.JRadioButton();
        jLabel5 = new javax.swing.JLabel();
        jLabel6 = new javax.swing.JLabel();
        jLabel7 = new javax.swing.JLabel();
        txt_diachi = new javax.swing.JTextField();
        txt_email = new javax.swing.JTextField();
        rdo_ngunghd = new javax.swing.JRadioButton();
        rdo_hd = new javax.swing.JRadioButton();
        btn_them = new javax.swing.JButton();
        btn_sua = new javax.swing.JButton();
        btn_lammoi = new javax.swing.JButton();
        btn_xoa = new javax.swing.JButton();
        jPanel2 = new javax.swing.JPanel();
        jScrollPane1 = new javax.swing.JScrollPane();
        tbl_khachhang = new javax.swing.JTable();
        jPanel3 = new javax.swing.JPanel();
        txt_timkiem = new javax.swing.JTextField();
        jPanel4 = new javax.swing.JPanel();
        jLabel8 = new javax.swing.JLabel();
        jLabel9 = new javax.swing.JLabel();
        cbo_tt = new javax.swing.JComboBox<>();
        cbo_gt1 = new javax.swing.JComboBox<>();

        jPanel1.setBorder(javax.swing.BorderFactory.createTitledBorder(null, "Thiết Lập Thông Tin Khách Hàng", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Raleway SemiBold", 0, 18))); // NOI18N

        jLabel1.setFont(new java.awt.Font("Raleway SemiBold", 0, 14)); // NOI18N
        jLabel1.setText("Mã KH");

        jLabel2.setFont(new java.awt.Font("Raleway SemiBold", 0, 14)); // NOI18N
        jLabel2.setText("Tên KH");

        jLabel3.setFont(new java.awt.Font("Raleway SemiBold", 0, 14)); // NOI18N
        jLabel3.setText("Giới Tính");

        jLabel4.setFont(new java.awt.Font("Raleway SemiBold", 0, 14)); // NOI18N
        jLabel4.setText("Số Điện Thoại");

        buttonGroup1.add(rdo_nam);
        rdo_nam.setFont(new java.awt.Font("Raleway SemiBold", 0, 14)); // NOI18N
        rdo_nam.setText("Nam");

        buttonGroup1.add(rdo_nu);
        rdo_nu.setFont(new java.awt.Font("Raleway SemiBold", 0, 14)); // NOI18N
        rdo_nu.setText("Nữ");

        jLabel5.setFont(new java.awt.Font("Raleway SemiBold", 0, 14)); // NOI18N
        jLabel5.setText("Email");

        jLabel6.setFont(new java.awt.Font("Raleway SemiBold", 0, 14)); // NOI18N
        jLabel6.setText("Trạng Thái");

        jLabel7.setFont(new java.awt.Font("Raleway SemiBold", 0, 14)); // NOI18N
        jLabel7.setText("Địa Chỉ");

        buttonGroup2.add(rdo_ngunghd);
        rdo_ngunghd.setFont(new java.awt.Font("Raleway SemiBold", 0, 14)); // NOI18N
        rdo_ngunghd.setText("Ngừng Hoạt Động");

        buttonGroup2.add(rdo_hd);
        rdo_hd.setFont(new java.awt.Font("Raleway SemiBold", 0, 14)); // NOI18N
        rdo_hd.setText("Còn Hoạt Động");

        btn_them.setText("Thêm");
        btn_them.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn_themActionPerformed(evt);
            }
        });

        btn_sua.setText("Sửa");
        btn_sua.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn_suaActionPerformed(evt);
            }
        });

        btn_lammoi.setText("Làm Mới");
        btn_lammoi.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn_lammoiActionPerformed(evt);
            }
        });

        btn_xoa.setText("Xóa");
        btn_xoa.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn_xoaActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 130, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(txt_ma, javax.swing.GroupLayout.PREFERRED_SIZE, 256, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addComponent(jLabel2, javax.swing.GroupLayout.PREFERRED_SIZE, 130, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(txt_ten, javax.swing.GroupLayout.PREFERRED_SIZE, 256, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                            .addComponent(jLabel4, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(jLabel3, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, 130, Short.MAX_VALUE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(txtsdt, javax.swing.GroupLayout.PREFERRED_SIZE, 256, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addComponent(rdo_nam)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                .addComponent(rdo_nu)))))
                .addGap(148, 148, 148)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addComponent(jLabel5, javax.swing.GroupLayout.PREFERRED_SIZE, 130, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(txt_email, javax.swing.GroupLayout.PREFERRED_SIZE, 266, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel6, javax.swing.GroupLayout.PREFERRED_SIZE, 130, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel7, javax.swing.GroupLayout.PREFERRED_SIZE, 130, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(20, 20, 20)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addComponent(rdo_hd)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(rdo_ngunghd))
                            .addComponent(txt_diachi))))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 71, Short.MAX_VALUE)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(btn_lammoi, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(btn_sua, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(btn_them, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(btn_xoa, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addGap(70, 70, 70))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(19, 19, 19)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel1)
                            .addComponent(txt_ma, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel5)
                            .addComponent(txt_email, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addContainerGap()
                        .addComponent(btn_them, javax.swing.GroupLayout.PREFERRED_SIZE, 34, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(30, 30, 30)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel2)
                            .addComponent(txt_ten)
                            .addComponent(jLabel6)
                            .addComponent(rdo_hd)
                            .addComponent(rdo_ngunghd))
                        .addGap(34, 34, 34)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addComponent(jLabel3)
                            .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                .addComponent(rdo_nam)
                                .addComponent(rdo_nu)
                                .addComponent(jLabel7)
                                .addComponent(txt_diachi, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)))
                        .addGap(22, 22, 22)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel4)
                            .addComponent(txtsdt, javax.swing.GroupLayout.DEFAULT_SIZE, 28, Short.MAX_VALUE))
                        .addGap(21, 21, 21))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(17, 17, 17)
                        .addComponent(btn_sua, javax.swing.GroupLayout.PREFERRED_SIZE, 34, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(27, 27, 27)
                        .addComponent(btn_lammoi, javax.swing.GroupLayout.PREFERRED_SIZE, 34, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(btn_xoa, javax.swing.GroupLayout.PREFERRED_SIZE, 34, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))))
        );

        jPanel2.setBorder(javax.swing.BorderFactory.createTitledBorder(null, "Thông Tin Khách Hàng", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Raleway SemiBold", 0, 18))); // NOI18N

        tbl_khachhang.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null}
            },
            new String [] {
                "Title 1", "Title 2", "Title 3", "Title 4"
            }
        ));
        tbl_khachhang.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tbl_khachhangMouseClicked(evt);
            }
        });
        jScrollPane1.setViewportView(tbl_khachhang);

        jPanel3.setBorder(javax.swing.BorderFactory.createTitledBorder(null, "Tìm Kiếm", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Raleway SemiBold", 0, 14))); // NOI18N

        javax.swing.GroupLayout jPanel3Layout = new javax.swing.GroupLayout(jPanel3);
        jPanel3.setLayout(jPanel3Layout);
        jPanel3Layout.setHorizontalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(txt_timkiem, javax.swing.GroupLayout.DEFAULT_SIZE, 894, Short.MAX_VALUE)
                .addContainerGap())
        );
        jPanel3Layout.setVerticalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(txt_timkiem, javax.swing.GroupLayout.DEFAULT_SIZE, 35, Short.MAX_VALUE)
                .addContainerGap())
        );

        jPanel4.setBorder(javax.swing.BorderFactory.createTitledBorder(null, "Lọc", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Raleway SemiBold", 0, 14))); // NOI18N

        jLabel8.setFont(new java.awt.Font("Raleway SemiBold", 0, 14)); // NOI18N
        jLabel8.setText("Giới Tính:");

        jLabel9.setFont(new java.awt.Font("Raleway SemiBold", 0, 14)); // NOI18N
        jLabel9.setText("Trạng Thái:");

        javax.swing.GroupLayout jPanel4Layout = new javax.swing.GroupLayout(jPanel4);
        jPanel4.setLayout(jPanel4Layout);
        jPanel4Layout.setHorizontalGroup(
            jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel4Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(cbo_tt, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addGroup(jPanel4Layout.createSequentialGroup()
                        .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel8)
                            .addComponent(jLabel9))
                        .addGap(0, 113, Short.MAX_VALUE))
                    .addComponent(cbo_gt1, javax.swing.GroupLayout.Alignment.TRAILING, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addContainerGap())
        );
        jPanel4Layout.setVerticalGroup(
            jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel4Layout.createSequentialGroup()
                .addGap(24, 24, 24)
                .addComponent(jLabel8)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(cbo_gt1, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(83, 83, 83)
                .addComponent(jLabel9)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(cbo_tt, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(56, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(jPanel3, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jScrollPane1))
                .addGap(52, 52, 52)
                .addComponent(jPanel4, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addContainerGap())
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jPanel4, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addContainerGap(63, Short.MAX_VALUE))
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addComponent(jPanel3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 0, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout pnl_khLayout = new javax.swing.GroupLayout(pnl_kh);
        pnl_kh.setLayout(pnl_khLayout);
        pnl_khLayout.setHorizontalGroup(
            pnl_khLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addComponent(jPanel2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        pnl_khLayout.setVerticalGroup(
            pnl_khLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnl_khLayout.createSequentialGroup()
                .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jPanel2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(pnl_kh, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(pnl_kh, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
    }// </editor-fold>//GEN-END:initComponents

    private void btn_themActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_themActionPerformed
        addKhachHang();
    }//GEN-LAST:event_btn_themActionPerformed

    private void btn_suaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_suaActionPerformed
        updateKhachHang();
    }//GEN-LAST:event_btn_suaActionPerformed

    private void btn_lammoiActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_lammoiActionPerformed
       clearForm();
    }//GEN-LAST:event_btn_lammoiActionPerformed

    private void tbl_khachhangMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tbl_khachhangMouseClicked
        index = tbl_khachhang.getSelectedRow();
        if (index != -1) {
            txt_ma.setText(tbl_khachhang.getValueAt(index, 0).toString());
            txt_ten.setText(tbl_khachhang.getValueAt(index, 1).toString());
            txtsdt.setText(tbl_khachhang.getValueAt(index, 2).toString());
            txt_email.setText(tbl_khachhang.getValueAt(index, 3).toString());
            String gioiTinhStr = tbl_khachhang.getValueAt(index, 4).toString();
            if (gioiTinhStr.equals("Nam")) {
                rdo_nam.setSelected(true);
            } else if (gioiTinhStr.equals("Nữ")) {
                rdo_nu.setSelected(true);
            }
            txt_diachi.setText(tbl_khachhang.getValueAt(index, 5).toString());
            String trangThai = tbl_khachhang.getValueAt(index, 6).toString();
            if (trangThai.equals("Còn Hoạt Động")) {
                rdo_hd.setSelected(true);
            } else {
                rdo_ngunghd.setSelected(true);
            }
        }       
    }//GEN-LAST:event_tbl_khachhangMouseClicked

    private void btn_xoaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_xoaActionPerformed
        deleteKhachHang();
    }//GEN-LAST:event_btn_xoaActionPerformed


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btn_lammoi;
    private javax.swing.JButton btn_sua;
    private javax.swing.JButton btn_them;
    private javax.swing.JButton btn_xoa;
    private javax.swing.ButtonGroup buttonGroup1;
    private javax.swing.ButtonGroup buttonGroup2;
    private javax.swing.JComboBox<String> cbo_gt1;
    private javax.swing.JComboBox<String> cbo_tt;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JPanel jPanel4;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JPanel pnl_kh;
    private javax.swing.JRadioButton rdo_hd;
    private javax.swing.JRadioButton rdo_nam;
    private javax.swing.JRadioButton rdo_ngunghd;
    private javax.swing.JRadioButton rdo_nu;
    private javax.swing.JTable tbl_khachhang;
    private javax.swing.JTextField txt_diachi;
    private javax.swing.JTextField txt_email;
    private javax.swing.JTextField txt_ma;
    private javax.swing.JTextField txt_ten;
    private javax.swing.JTextField txt_timkiem;
    private javax.swing.JTextField txtsdt;
    // End of variables declaration//GEN-END:variables
}
