package com.mycompany.duan1.panel;

import com.mycompany.duan1.util.DBConnection;
import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import javax.swing.JFrame;
import javax.swing.JOptionPane;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;

public class KhuyenMai extends javax.swing.JPanel {

    DBConnection db = new DBConnection();

    /**
     * Creates new form SanPham
     */
    public KhuyenMai() {
        initComponents();
        DefaultTableModel model = new DefaultTableModel();
        model.setColumnIdentifiers(new String[]{
            "ID", "Tên KM", "Mô tả", "Phần trăm giảm", "Ngày bắt đầu", "Ngày kết thúc", "Trạng thái"
        });
        tblview.setModel(model);
        loadDataToTable();
        loadDataToTableKM();
    }

    private void loadDataToTable() {
        DefaultTableModel model = (DefaultTableModel) tblview.getModel();
        model.setRowCount(0); // clear table

        String sql = "SELECT * FROM KhuyenMai";
        try (Connection conn = db.getConnection(); PreparedStatement ps = conn.prepareStatement(sql); ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                Object[] row = {
                    rs.getInt("ID"),
                    rs.getString("TenKM"),
                    rs.getString("MoTa"),
                    rs.getInt("PhanTramGiam"),
                    rs.getDate("NgayBatDau"),
                    rs.getDate("NgayKetThuc"),
                    rs.getBoolean("TrangThai") ? "Đang áp dụng" : "Ngừng"
                };
                model.addRow(row);
                System.out.println("Có dữ liệu: " + rs.getString("TenKM"));

            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        System.out.println("Đang load dữ liệu...");
    }

    private void loadDataToTableKM() {
        DefaultTableModel model = (DefaultTableModel) tbl_SPCT.getModel();
        model.setRowCount(0); // clear table

        String sql = "SELECT SPChiTiet.ID, SanPham.Ten AS TenSPChiTiet, SPChiTiet.IdKhuyenMai "
                + "FROM SPChiTiet JOIN SanPham ON SPChiTiet.IdSanPham = SanPham.ID";
        try (Connection conn = db.getConnection(); PreparedStatement ps = conn.prepareStatement(sql); ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                Object[] row = {
                    rs.getInt("ID"),
                    rs.getString("TenSPChiTiet"),
                    rs.getInt("IdKhuyenMai")
                };
                model.addRow(row);
                System.out.println("Có dữ liệu: " + rs.getString("ID"));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        System.out.println("Đang load dữ liệu...");
    }

    private void themKhuyenMai() {
        String tenKM = txt_TenCT.getText();
        String moTa = txtMoTa.getText();
        String phanTramGiamStr = txt_Phantramgiam.getText();
        String ngayBD = txt_TGBatDau.getText();
        String ngayKT = txt_TGKetThuc.getText();
        boolean trangThai = rdo_HĐ.isSelected();

        if (tenKM.isBlank() || phanTramGiamStr.isBlank()) {
            JOptionPane.showMessageDialog(this, "Không được để trống Tên hoặc % giảm");
            return;
        }

        try {
            int phanTram = Integer.parseInt(phanTramGiamStr);
            String sql = "INSERT INTO KhuyenMai (TenKM, MoTa, PhanTramGiam, NgayBatDau, NgayKetThuc, TrangThai) VALUES (?, ?, ?, ?, ?, ?)";
            try (Connection conn = db.getConnection(); PreparedStatement ps = conn.prepareStatement(sql)) {

                ps.setString(1, tenKM);
                ps.setString(2, moTa);
                ps.setInt(3, phanTram);
                ps.setDate(4, Date.valueOf(ngayBD));
                ps.setDate(5, Date.valueOf(ngayKT));
                ps.setBoolean(6, trangThai);

                int kq = ps.executeUpdate();
                if (kq > 0) {
                    JOptionPane.showMessageDialog(this, "Thêm thành công");
                    loadDataToTable();
                } else {
                    JOptionPane.showMessageDialog(this, "Thêm thất bại");
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(this, "Lỗi: " + e.getMessage());
        }
    }

    private void capNhatKhuyenMai() {
        int row = tblview.getSelectedRow();
        if (row == -1) {
            JOptionPane.showMessageDialog(this, "Bạn phải chọn dòng để cập nhật.");
            return;
        }

        String tenKM = txt_TenCT.getText();
        String moTa = txtMoTa.getText();
        String phanTramStr = txt_Phantramgiam.getText();
        String ngayBD = txt_TGBatDau.getText();
        String ngayKT = txt_TGKetThuc.getText();

        boolean trangThai = rdo_HĐ.isSelected();

        if (tenKM.isBlank() || phanTramStr.isBlank() || ngayBD.isBlank() || ngayKT.isBlank()) {
            JOptionPane.showMessageDialog(this, "Không được để trống các trường bắt buộc.");
            return;
        }

        try {
            int phanTram = Integer.parseInt(phanTramStr);

            // Lấy ID từ bảng (giả sử cột 0 là ID)
            int id = (int) tblview.getValueAt(row, 0);

            String sql = "UPDATE KhuyenMai SET TenKM = ?, MoTa = ?, PhanTramGiam = ?, NgayBatDau = ?, NgayKetThuc = ?, TrangThai = ? WHERE ID = ?";
            try (Connection conn = db.getConnection(); PreparedStatement ps = conn.prepareStatement(sql)) {

                ps.setString(1, tenKM);
                ps.setString(2, moTa);
                ps.setInt(3, phanTram);
                ps.setDate(4, Date.valueOf(ngayBD));
                ps.setDate(5, Date.valueOf(ngayKT));
                ps.setBoolean(6, trangThai);
                ps.setInt(7, id);

                int result = ps.executeUpdate();
                if (result > 0) {
                    JOptionPane.showMessageDialog(this, "Cập nhật thành công");
                    loadDataToTable(); // Làm mới bảng
                } else {
                    JOptionPane.showMessageDialog(this, "Cập nhật thất bại");
                }
            }

        } catch (NumberFormatException nfe) {
            JOptionPane.showMessageDialog(this, "Phần trăm giảm phải là số nguyên.");
        } catch (IllegalArgumentException ie) {
            JOptionPane.showMessageDialog(this, "Ngày không đúng định dạng yyyy-MM-dd.");
        } catch (Exception e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(this, "Lỗi: " + e.getMessage());
        }
    }

    private void xoaKhuyenMai() {
        int row = tblview.getSelectedRow();
        if (row == -1) {
            JOptionPane.showMessageDialog(this, "Bạn phải chọn dòng cần xóa.");
            return;
        }

        int confirm = JOptionPane.showConfirmDialog(this, "Bạn có chắc chắn muốn xóa?", "Xác nhận", JOptionPane.YES_NO_OPTION);
        if (confirm != JOptionPane.YES_OPTION) {
            return;
        }

        try {
            int id = (int) tblview.getValueAt(row, 0); // Lấy ID từ cột đầu tiên

            String sql = "DELETE FROM KhuyenMai WHERE ID = ?";
            try (Connection conn = db.getConnection(); PreparedStatement ps = conn.prepareStatement(sql)) {

                ps.setInt(1, id);

                int result = ps.executeUpdate();
                if (result > 0) {
                    JOptionPane.showMessageDialog(this, "Xóa thành công");
                    loadDataToTable(); // Làm mới bảng sau khi xóa
                } else {
                    JOptionPane.showMessageDialog(this, "Xóa thất bại");
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(this, "Lỗi: " + e.getMessage());
        }
    }

    private void timKhuyenMaiTheoTen() {
        String tuKhoa = txt_TimKiem.getText().trim();
        if (tuKhoa.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Vui lòng nhập từ khóa tìm kiếm");
            return;
        }

        DefaultTableModel model = (DefaultTableModel) tblview.getModel();
        model.setRowCount(0); // Xóa bảng cũ

        String sql = "SELECT * FROM KhuyenMai WHERE TenKM LIKE ?";
        try (Connection conn = db.getConnection(); PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, "%" + tuKhoa + "%"); // tìm chứa từ khoá
            ResultSet rs = ps.executeQuery();

            boolean found = false;
            while (rs.next()) {
                Object[] rowData = {
                    rs.getInt("ID"),
                    rs.getString("TenKM"),
                    rs.getString("MoTa"),
                    rs.getInt("PhanTramGiam"),
                    rs.getDate("NgayBatDau"),
                    rs.getDate("NgayKetThuc"),
                    rs.getBoolean("TrangThai") ? "Đang hoạt động" : "Ngưng"
                };
                model.addRow(rowData);
                found = true;
            }

            if (!found) {
                JOptionPane.showMessageDialog(this, "Không tìm thấy kết quả phù hợp");
            }

            rs.close();
        } catch (Exception e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(this, "Lỗi khi tìm kiếm: " + e.getMessage());
        }
    }

    private void fillFormTuTable() {
        int row = tblview.getSelectedRow();
        if (row == -1) {
            return;
        }

        // Lấy dữ liệu từ bảng
        String ten = tblview.getValueAt(row, 1).toString();
        String moTa = tblview.getValueAt(row, 2).toString();
        String phanTram = tblview.getValueAt(row, 3).toString();

        Object objNgayBD = tblview.getValueAt(row, 4);
        Object objNgayKT = tblview.getValueAt(row, 5);

        String trangThaiStr = tblview.getValueAt(row, 6).toString();
        int trangThai = trangThaiStr.equals("Đang áp dụng") ? 1 : 0;

        // Set trạng thái radio
        if (trangThai == 1) {
            rdo_HĐ.setSelected(true);
        } else {
            rdo_NgungHĐ.setSelected(true);
        }

        // Set vào form textfield
        txt_TenCT.setText(ten);
        txtMoTa.setText(moTa);
        txt_Phantramgiam.setText(phanTram);

        // Định dạng ngày
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");

        // Xử lý ngày bắt đầu
        if (objNgayBD instanceof Date) {
            Date d1 = (Date) objNgayBD;
            txt_TGBatDau.setText(sdf.format(d1));
        } else {
            try {
                Date d1 = (Date) sdf.parse(objNgayBD.toString());
                txt_TGBatDau.setText(sdf.format(d1));
            } catch (ParseException e) {
                e.printStackTrace();
            }
        }

        // Xử lý ngày kết thúc
        if (objNgayKT instanceof Date) {
            Date d2 = (Date) objNgayKT;
            txt_TGKetThuc.setText(sdf.format(d2));
        } else {
            try {
                Date d2 = (Date) sdf.parse(objNgayKT.toString());
                txt_TGKetThuc.setText(sdf.format(d2));
            } catch (ParseException e) {
                e.printStackTrace();
            }
        }
    }

    private void lamMoi() {
        // Làm trống các ô nhập liệu văn bản
        txt_TenCT.setText("");
        txtMoTa.setText("");
        txt_Phantramgiam.setText("");

        // Reset ngày về null nếu xài JDateChooser
        txt_TGBatDau.setText("");
        txt_TGKetThuc.setText("");

        // Reset radio button (giả sử có 2 radio: rdo_HD và rdo_KHD)
        buttonGroup1.clearSelection();

    }

    private boolean updateIdKhuyenMai(int idSPCT, int idKM) {
    String sql = "UPDATE SPChiTiet SET IdKhuyenMai = ? WHERE ID = ?";
    try (Connection conn = db.getConnection();
         PreparedStatement stmt = conn.prepareStatement(sql)) {
        stmt.setInt(1, idKM);
        stmt.setInt(2, idSPCT);

        int rows = stmt.executeUpdate();
        System.out.println("DEBUG: rowsAffected = " + rows);
        return rows > 0;
    } catch (SQLException e) {
        e.printStackTrace();
        return false;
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
        jPanel2 = new javax.swing.JPanel();
        jLabel5 = new javax.swing.JLabel();
        jScrollPane2 = new javax.swing.JScrollPane();
        tblview = new javax.swing.JTable();
        jLabel6 = new javax.swing.JLabel();
        txt_TimKiem = new javax.swing.JTextField();
        btn_TimKiem = new javax.swing.JButton();
        jScrollPane3 = new javax.swing.JScrollPane();
        tbl_SPCT = new javax.swing.JTable();
        jLabel13 = new javax.swing.JLabel();
        jPanel3 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        jLabel7 = new javax.swing.JLabel();
        jLabel8 = new javax.swing.JLabel();
        jLabel9 = new javax.swing.JLabel();
        jLabel10 = new javax.swing.JLabel();
        jLabel11 = new javax.swing.JLabel();
        txt_TenCT = new javax.swing.JTextField();
        txt_Phantramgiam = new javax.swing.JTextField();
        txt_TGBatDau = new javax.swing.JTextField();
        txt_TGKetThuc = new javax.swing.JTextField();
        rdo_HĐ = new javax.swing.JRadioButton();
        rdo_NgungHĐ = new javax.swing.JRadioButton();
        btn_Luu = new javax.swing.JButton();
        btn_CapNhat = new javax.swing.JButton();
        btn_Xoa = new javax.swing.JButton();
        btn_Moi = new javax.swing.JButton();
        jLabel12 = new javax.swing.JLabel();
        txtMoTa = new javax.swing.JTextField();
        btnAddKM = new javax.swing.JButton();

        jPanel2.setBorder(javax.swing.BorderFactory.createEtchedBorder(null, java.awt.Color.gray));

        jLabel5.setText("Danh sách khuyến mãi");

        tblview.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null}
            },
            new String [] {
                "Mã KM", "Tên KM", "Mô tả", "Phần trăm giảm", "Ngày Bắt Đầu", "Ngày Kết Thúc", "Loại SP", "Trạng Thái"
            }
        ));
        tblview.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tblviewMouseClicked(evt);
            }
        });
        jScrollPane2.setViewportView(tblview);

        jLabel6.setText("Tìm kiếm");

        txt_TimKiem.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txt_TimKiemActionPerformed(evt);
            }
        });

        btn_TimKiem.setText("Tìm");
        btn_TimKiem.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn_TimKiemActionPerformed(evt);
            }
        });

        tbl_SPCT.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null},
                {null, null, null},
                {null, null, null},
                {null, null, null}
            },
            new String [] {
                "ID", "Tên Sản Phẩm", "Mã KM"
            }
        ));
        tbl_SPCT.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tbl_SPCTMouseClicked(evt);
            }
        });
        jScrollPane3.setViewportView(tbl_SPCT);

        jLabel13.setText("Danh sách tên sản phẩm");

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jScrollPane2)
                    .addComponent(jScrollPane3)
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addComponent(jLabel5)
                        .addGap(115, 115, 115)
                        .addComponent(jLabel6)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(txt_TimKiem, javax.swing.GroupLayout.PREFERRED_SIZE, 221, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(btn_TimKiem)
                        .addGap(0, 146, Short.MAX_VALUE)))
                .addContainerGap())
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addComponent(jLabel13)
                .addGap(0, 0, Short.MAX_VALUE))
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel5)
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addContainerGap()
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel6)
                            .addComponent(txt_TimKiem, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(btn_TimKiem))))
                .addGap(27, 27, 27)
                .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 182, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 53, Short.MAX_VALUE)
                .addComponent(jLabel13)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jScrollPane3, javax.swing.GroupLayout.PREFERRED_SIZE, 281, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
        );

        jPanel3.setBackground(new java.awt.Color(204, 204, 204));
        jPanel3.setBorder(javax.swing.BorderFactory.createEtchedBorder(null, java.awt.Color.gray));

        jLabel1.setText("Danh Sách Khuyến Mại");

        jLabel7.setText("Tên chương trình");

        jLabel8.setText("Phần Trăm");

        jLabel9.setText("Trạng Thái");

        jLabel10.setText("TG Kết Thúc");

        jLabel11.setText("TG Bắt Đầu");

        buttonGroup1.add(rdo_HĐ);
        rdo_HĐ.setSelected(true);
        rdo_HĐ.setText("Đang Hoạt Động");

        buttonGroup1.add(rdo_NgungHĐ);
        rdo_NgungHĐ.setText("Ngưng Hoạt Động");

        btn_Luu.setFont(new java.awt.Font("Segoe UI", 0, 15)); // NOI18N
        btn_Luu.setText("Lưu");
        btn_Luu.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn_LuuActionPerformed(evt);
            }
        });

        btn_CapNhat.setFont(new java.awt.Font("Segoe UI", 0, 15)); // NOI18N
        btn_CapNhat.setText("Cập Nhật");
        btn_CapNhat.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn_CapNhatActionPerformed(evt);
            }
        });

        btn_Xoa.setFont(new java.awt.Font("Segoe UI", 0, 15)); // NOI18N
        btn_Xoa.setText("Xóa");
        btn_Xoa.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn_XoaActionPerformed(evt);
            }
        });

        btn_Moi.setFont(new java.awt.Font("Segoe UI", 0, 15)); // NOI18N
        btn_Moi.setText("Mới");
        btn_Moi.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn_MoiActionPerformed(evt);
            }
        });

        jLabel12.setText("Mô tả");

        btnAddKM.setFont(new java.awt.Font("Segoe UI", 0, 15)); // NOI18N
        btnAddKM.setText("Thêm KM");
        btnAddKM.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnAddKMActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel3Layout = new javax.swing.GroupLayout(jPanel3);
        jPanel3.setLayout(jPanel3Layout);
        jPanel3Layout.setHorizontalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addContainerGap()
                        .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel1)
                            .addComponent(jLabel9)
                            .addGroup(jPanel3Layout.createSequentialGroup()
                                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(jLabel7)
                                    .addComponent(jLabel8)
                                    .addComponent(jLabel11)
                                    .addComponent(jLabel10))
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(txt_TGKetThuc, javax.swing.GroupLayout.PREFERRED_SIZE, 134, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(txt_TGBatDau, javax.swing.GroupLayout.PREFERRED_SIZE, 134, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(txt_Phantramgiam, javax.swing.GroupLayout.PREFERRED_SIZE, 134, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(txt_TenCT, javax.swing.GroupLayout.PREFERRED_SIZE, 134, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(txtMoTa, javax.swing.GroupLayout.PREFERRED_SIZE, 134, javax.swing.GroupLayout.PREFERRED_SIZE)))))
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addGap(31, 31, 31)
                        .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(btn_Luu, javax.swing.GroupLayout.PREFERRED_SIZE, 220, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGroup(jPanel3Layout.createSequentialGroup()
                                .addComponent(rdo_HĐ)
                                .addGap(18, 18, 18)
                                .addComponent(rdo_NgungHĐ))
                            .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                                .addComponent(btnAddKM, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addGroup(javax.swing.GroupLayout.Alignment.LEADING, jPanel3Layout.createSequentialGroup()
                                    .addComponent(btn_CapNhat, javax.swing.GroupLayout.PREFERRED_SIZE, 107, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                    .addComponent(btn_Xoa, javax.swing.GroupLayout.PREFERRED_SIZE, 107, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addComponent(btn_Moi, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))))
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addContainerGap()
                        .addComponent(jLabel12)))
                .addContainerGap(19, Short.MAX_VALUE))
        );
        jPanel3Layout.setVerticalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addGap(18, 18, 18)
                .addComponent(jLabel1)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel7)
                    .addComponent(txt_TenCT, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel8)
                    .addComponent(txt_Phantramgiam, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(29, 29, 29)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel11)
                    .addComponent(txt_TGBatDau, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(24, 24, 24)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel10)
                    .addComponent(txt_TGKetThuc, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel12)
                    .addComponent(txtMoTa, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addComponent(jLabel9)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(rdo_HĐ)
                    .addComponent(rdo_NgungHĐ))
                .addGap(18, 18, 18)
                .addComponent(btn_Luu, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btn_CapNhat, javax.swing.GroupLayout.PREFERRED_SIZE, 39, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btn_Xoa, javax.swing.GroupLayout.PREFERRED_SIZE, 39, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(btn_Moi, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(btnAddKM, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jPanel3, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addContainerGap())
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jPanel3, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jPanel2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addContainerGap())
        );
    }// </editor-fold>//GEN-END:initComponents

    private void btn_CapNhatActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_CapNhatActionPerformed
        capNhatKhuyenMai();
    }//GEN-LAST:event_btn_CapNhatActionPerformed

    private void btn_LuuActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_LuuActionPerformed
        themKhuyenMai();
    }//GEN-LAST:event_btn_LuuActionPerformed

    private void btn_XoaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_XoaActionPerformed
        xoaKhuyenMai();
    }//GEN-LAST:event_btn_XoaActionPerformed

    private void txt_TimKiemActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txt_TimKiemActionPerformed
        timKhuyenMaiTheoTen();
    }//GEN-LAST:event_txt_TimKiemActionPerformed

    private void tblviewMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tblviewMouseClicked
        fillFormTuTable();
    }//GEN-LAST:event_tblviewMouseClicked

    private void btn_MoiActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_MoiActionPerformed
        lamMoi();
    }//GEN-LAST:event_btn_MoiActionPerformed

    private void btn_TimKiemActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_TimKiemActionPerformed
        timKhuyenMaiTheoTen();
    }//GEN-LAST:event_btn_TimKiemActionPerformed

    private void tbl_SPCTMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tbl_SPCTMouseClicked
        int row = tbl_SPCT.getSelectedRow();

        // Kiểm tra nếu có hàng được chọn
        if (row != -1) {
            // Lấy IdKhuyenMai từ cột (giả sử cột 2 là IdKhuyenMai)
            int idKhuyenMai = (int) tbl_SPCT.getValueAt(row, 2);

            // Hiển thị IdKhuyenMai lên ô txtMaKM
        }
    }//GEN-LAST:event_tbl_SPCTMouseClicked

    private void btnAddKMActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAddKMActionPerformed
        int rowSP = tbl_SPCT.getSelectedRow();
        if (rowSP == -1) {
            JOptionPane.showMessageDialog(this, "Vui lòng chọn sản phẩm trong bảng dưới.");
            return;
        }

        int rowKM = tblview.getSelectedRow();
        if (rowKM == -1) {
            JOptionPane.showMessageDialog(this, "Vui lòng chọn khuyến mãi trong bảng trên.");
            return;
        }

        // Lấy ID SPCT từ bảng sản phẩm (giả sử cột 0 là ID thật trong DB)
        int idSPCT = Integer.parseInt(tbl_SPCT.getValueAt(rowSP, 0).toString());

        // Lấy ID khuyến mãi từ bảng KM (cột 0 là ID KM)
        int idKM = Integer.parseInt(tblview.getValueAt(rowKM, 0).toString());

        // Debug
        System.out.println("DEBUG: idSPCT = " + idSPCT + ", idKM = " + idKM);

        if (updateIdKhuyenMai(idSPCT, idKM)) {
            JOptionPane.showMessageDialog(this, "Cập nhật khuyến mãi thành công!");
            loadDataToTableKM();
        } else {
            JOptionPane.showMessageDialog(this, "Cập nhật thất bại! Kiểm tra ID trong DB.");
        }
    }//GEN-LAST:event_btnAddKMActionPerformed
    public static void main(String[] args) {

        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ClassNotFoundException ex) {
            java.util.logging.Logger.getLogger(KhuyenMai.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(KhuyenMai.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(KhuyenMai.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(KhuyenMai.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        JFrame frame = new JFrame("Quản lý khuyến mãi");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setContentPane(new KhuyenMai());
        frame.pack();
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);

    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnAddKM;
    private javax.swing.JButton btn_CapNhat;
    private javax.swing.JButton btn_Luu;
    private javax.swing.JButton btn_Moi;
    private javax.swing.JButton btn_TimKiem;
    private javax.swing.JButton btn_Xoa;
    private javax.swing.ButtonGroup buttonGroup1;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel10;
    private javax.swing.JLabel jLabel11;
    private javax.swing.JLabel jLabel12;
    private javax.swing.JLabel jLabel13;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JScrollPane jScrollPane3;
    private javax.swing.JRadioButton rdo_HĐ;
    private javax.swing.JRadioButton rdo_NgungHĐ;
    private javax.swing.JTable tbl_SPCT;
    private javax.swing.JTable tblview;
    private javax.swing.JTextField txtMoTa;
    private javax.swing.JTextField txt_Phantramgiam;
    private javax.swing.JTextField txt_TGBatDau;
    private javax.swing.JTextField txt_TGKetThuc;
    private javax.swing.JTextField txt_TenCT;
    private javax.swing.JTextField txt_TimKiem;
    // End of variables declaration//GEN-END:variables
}
