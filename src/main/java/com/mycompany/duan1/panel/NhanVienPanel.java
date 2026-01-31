/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JPanel.java to edit this template
 */
package com.mycompany.duan1.panel;

import com.mycompany.duan1.DAO.NhanVienDao;
import com.mycompany.duan1.entity.NhanVien;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import javax.swing.JOptionPane;
import javax.swing.event.ChangeListener;
import javax.swing.table.DefaultTableModel;
import javax.swing.event.ChangeEvent; 

/**
 *
 * @author nvq08
 */
public class NhanVienPanel extends javax.swing.JPanel {
    private NhanVienDao nhanVienDao;
    private int index=-1;
    private DefaultTableModel modelDangLamViec; 
    private DefaultTableModel modelNghiViec;   
    public NhanVienPanel() {
        initComponents();
        nhanVienDao=new NhanVienDao();
    // Khởi tạo model cho bảng Đang Làm Việc
        modelDangLamViec = new DefaultTableModel();
        modelDangLamViec.addColumn("Mã NV");
        modelDangLamViec.addColumn("Tên NV");
        modelDangLamViec.addColumn("Số Điện Thoại");
        modelDangLamViec.addColumn("Email");
        modelDangLamViec.addColumn("Giới Tính");
        modelDangLamViec.addColumn("Tên Đăng Nhập"); 
        modelDangLamViec.addColumn("Mật Khẩu");
        modelDangLamViec.addColumn("Vai Trò");
        modelDangLamViec.addColumn("Trạng Thái");
        tbl_danglamviec.setModel(modelDangLamViec);
        // Khởi tạo model cho bảng Nghỉ Việc
        modelNghiViec = new DefaultTableModel();
        modelNghiViec.addColumn("Mã NV");
        modelNghiViec.addColumn("Tên NV");
        modelNghiViec.addColumn("Số Điện Thoại");
        modelNghiViec.addColumn("Email");
        modelNghiViec.addColumn("Giới Tính");
        modelNghiViec.addColumn("Tên Đăng Nhập"); 
        modelNghiViec.addColumn("Mật Khẩu");
        modelNghiViec.addColumn("Vai Trò");
        modelNghiViec.addColumn("Trạng Thái");
        tbl_nghiviec.setModel(modelNghiViec);
        fillComBoBoxes();
        fillTableDangLamViec();
        fillTableNghiViec();
        addTabChangeListener();
        
        //lọc
    cbo_gioitinh.addItemListener(new java.awt.event.ItemListener() {
        public void itemStateChanged(java.awt.event.ItemEvent evt) {
            if (evt.getStateChange() == java.awt.event.ItemEvent.SELECTED) {
                fillTableLoc();
            }
        }
    });

    cbo_vaitro.addItemListener(new java.awt.event.ItemListener() {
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
    
   // ComboBox
private void fillComBoBoxes() {
    // Điền dữ liệu cho cbo_gioitinh (lọc)
    cbo_gioitinh.removeAllItems();
    cbo_gioitinh.addItem("Tất cả");
    cbo_gioitinh.addItem("Nam");
    cbo_gioitinh.addItem("Nữ");
    // Lấy danh sách nhân viên để lấy các vai trò duy nhất
    List<NhanVien> nv = nhanVienDao.getAll();
    Set<String> distinctRoles = new HashSet<>();
    for (NhanVien nhanVien : nv) {
        if (nhanVien.getVaiTro() != null && !nhanVien.getVaiTro().trim().isEmpty()) { // Đảm bảo vai trò không rỗng/null
            distinctRoles.add(nhanVien.getVaiTro());
        }
    }
    // Điền dữ liệu cho cbo_vaitro (lọc)
    cbo_vaitro.removeAllItems();
    cbo_vaitro.addItem("Tất cả"); // Thêm "Tất cả" chỉ MỘT LẦN ở đây
    for (String role : distinctRoles) {
        cbo_vaitro.addItem(role); // Thêm các vai trò duy nhất từ DB
    }
    // Điền dữ liệu cho cbo_VaiTro (nhập liệu)
    cbo_VaiTro.removeAllItems();
    // (Tùy chọn: bạn có thể thêm một mục mặc định vào đây nếu muốn, ví dụ "Chọn vai trò")
    for (String role : distinctRoles) {
        cbo_VaiTro.addItem(role);
    }
}
private void fillTableDangLamViec() {
        modelDangLamViec.setRowCount(0);
        List<NhanVien> allNhanVien = nhanVienDao.getAll();
        for (NhanVien nhanVien : allNhanVien) {
            if (nhanVien.isTrangThai()) { // Nếu trạng thái là true (đang làm việc)
                modelDangLamViec.addRow(new Object[]{                   
                    nhanVien.getMaNV(),
                    nhanVien.getTen(),
                    nhanVien.getSoDienThoai(),
                    nhanVien.getEmail(),
                    nhanVien.isGioiTinh() ? "Nam" : "Nữ",
                    nhanVien.getTenDangNhap(),
                    nhanVien.getMatKhau(),
                    nhanVien.getVaiTro(),
                    "Đang Làm Việc"
                });
            }
        }
    }

    private void fillTableNghiViec() {
        modelNghiViec.setRowCount(0);
        List<NhanVien> allNhanVien = nhanVienDao.getAll();
        for (NhanVien nhanVien : allNhanVien) {
            if (!nhanVien.isTrangThai()) { // Nếu trạng thái là false (đã nghỉ việc)
                modelNghiViec.addRow(new Object[]{              
                    nhanVien.getMaNV(),
                    nhanVien.getTen(),
                    nhanVien.getSoDienThoai(),
                    nhanVien.getEmail(),
                    nhanVien.isGioiTinh() ? "Nam" : "Nữ",
                    nhanVien.getTenDangNhap(),
                    nhanVien.getMatKhau(),
                    nhanVien.getVaiTro(),
                    "Nghỉ Việc"
                });
            }
        }
    }

private void addTabChangeListener() {
    jTabbedPane1.addChangeListener(new ChangeListener() {
        @Override
        public void stateChanged(ChangeEvent e) {
            int selectedIndex = jTabbedPane1.getSelectedIndex();
            if (selectedIndex == 0) { // Tab "Đang Làm Việc"
                fillTableDangLamViec();
            } else if (selectedIndex == 1) { // Tab "Nghỉ Việc"
                fillTableNghiViec();
                fillTableLoc();
            }
        }
    });
}
    private NhanVien getObjectFromForm() {      
        String maNV = txt_MaNV.getText().trim();
        String ten = txt_Ten.getText().trim();
        String soDienThoai = txt_sdt.getText().trim();
        String email = txt_email.getText().trim();
        boolean gioiTinh = rdo_nam.isSelected(); 
        String tendn = txt_tendn.getText().trim();
        String matKhau = txt_mk.getText().trim();
        String vaiTro = (String) cbo_VaiTro.getSelectedItem();  
        boolean trangThai = rdo_hd.isSelected(); 
    return new NhanVien(maNV, ten, soDienThoai, email, gioiTinh, tendn, matKhau, vaiTro, trangThai);
}        
    
    // Ví dụ về phương thức clearForm:
    private void clearForm() {
    txt_Ten.setText("");
    txt_MaNV.setText("");
    txt_sdt.setText("");
    txt_email.setText("");
    txt_tendn.setText("");
    txt_mk.setText("");
    cbo_VaiTro.setSelectedIndex(-1);
    buttonGroup1.clearSelection();
    buttonGroup2.clearSelection();
    index = -1;
}
    private void fillTableLoc() {
    String selectedGender = (String) cbo_gioitinh.getSelectedItem();
    String selectedRole = (String) cbo_vaitro.getSelectedItem();
    // Xóa dữ liệu bảng hiện có
    modelDangLamViec.setRowCount(0);
    modelNghiViec.setRowCount(0);
    List<NhanVien> allNhanVien = nhanVienDao.getAll();
    for (NhanVien nhanVien : allNhanVien) {
        boolean matchesGender = true;
        boolean matchesRole = true;
        // Lọc theo Giới tính
        if (!"Tất cả".equals(selectedGender)) {
            if ("Nam".equals(selectedGender) && !nhanVien.isGioiTinh()) {
                matchesGender = false;
            } else if ("Nữ".equals(selectedGender) && nhanVien.isGioiTinh()) {
                matchesGender = false;
            }
        }
        // Lọc theo Vai trò
        if (!"Tất cả".equals(selectedRole) && !selectedRole.equals(nhanVien.getVaiTro())) {
            matchesRole = false;
        }
        if (matchesGender && matchesRole) {
            Object[] rowData = {
                nhanVien.getMaNV(),
                nhanVien.getTen(),
                nhanVien.getSoDienThoai(),
                nhanVien.getEmail(),
                nhanVien.isGioiTinh() ? "Nam" : "Nữ",
                nhanVien.getTenDangNhap(),
                nhanVien.getMatKhau(),
                nhanVien.getVaiTro(),
                nhanVien.isTrangThai() ? "Đang Làm Việc" : "Nghỉ Việc"
            };
            if (nhanVien.isTrangThai()) {
                modelDangLamViec.addRow(rowData);
            } else {
                modelNghiViec.addRow(rowData);
            }
        }
    }
}
    private void txt_timkiemKeyReleased(java.awt.event.KeyEvent evt) {
    String searchTerm = txt_timkiem.getText().trim(); // Lấy văn bản từ ô tìm kiếm
    // Chuyển đổi sang chữ thường để tìm kiếm không phân biệt chữ hoa chữ thường
    String lowerCaseSearchTerm = searchTerm.toLowerCase();
    // Xóa sạch dữ liệu hiện có trong cả hai bảng
    modelDangLamViec.setRowCount(0);
    modelNghiViec.setRowCount(0);
    List<NhanVien> allNhanVien = nhanVienDao.getAll();
    // Lặp qua từng nhân viên để lọc
    for (NhanVien nv : allNhanVien) {
        // Kiểm tra xem số điện thoại của nhân viên có chứa cụm từ tìm kiếm không
        // Sử dụng toLowerCase() cho cả hai để so sánh không phân biệt chữ hoa chữ thường
        if (nv.getSoDienThoai() != null && nv.getSoDienThoai().toLowerCase().contains(lowerCaseSearchTerm)) {
            // Nếu tìm thấy, thêm nhân viên vào bảng phù hợp (Đang Làm Việc hoặc Nghỉ Việc)
            Object[] rowData = {
                nv.getMaNV(),
                nv.getTen(),
                nv.getSoDienThoai(),
                nv.getEmail(),
                nv.isGioiTinh() ? "Nam" : "Nữ",
                nv.getTenDangNhap(),
                nv.getMatKhau(),
                nv.getVaiTro(),
                nv.isTrangThai() ? "Đang Làm Việc" : "Nghỉ Việc"
            };
            if (nv.isTrangThai()) {
                modelDangLamViec.addRow(rowData);
            } else {
                modelNghiViec.addRow(rowData);
            }
        }
    }
}
    //Check trùng
    private boolean isMaNVExist(String maNV) {
    List<NhanVien> allNhanVien = nhanVienDao.getAll();
    for (NhanVien nv : allNhanVien) {
        if (nv.getMaNV().equalsIgnoreCase(maNV)) {
            return true;
        }
    }
    return false;
}
    private boolean isTenDangNhapExist(String tenDangNhap) {
    List<NhanVien> allNhanVien = nhanVienDao.getAll();
    for (NhanVien nv : allNhanVien) {
        if (nv.getTenDangNhap().equalsIgnoreCase(tenDangNhap)) {
            return true;
        }
    }
    return false;
}
    //Validate
    private boolean validateForm() {
    if (txt_MaNV.getText().trim().isEmpty()) {
        JOptionPane.showMessageDialog(this, "Mã nhân viên không được để trống.");
        txt_MaNV.requestFocus();
        return false;
    }
    if (txt_Ten.getText().trim().isEmpty()) {
        JOptionPane.showMessageDialog(this, "Tên nhân viên không được để trống.");
        txt_Ten.requestFocus();
        return false;
    }
    if (txt_sdt.getText().trim().isEmpty()) {
        JOptionPane.showMessageDialog(this, "Số điện thoại không được để trống.");
        txt_sdt.requestFocus();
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
    if (txt_tendn.getText().trim().isEmpty()) {
        JOptionPane.showMessageDialog(this, "Tên đăng nhập không được để trống.");
        txt_tendn.requestFocus();
        return false;
    }
    if (txt_mk.getText().trim().isEmpty()) {
        JOptionPane.showMessageDialog(this, "Mật khẩu không được để trống.");
        txt_mk.requestFocus();
        return false;
    }
    if (cbo_VaiTro.getSelectedItem() == null || cbo_VaiTro.getSelectedItem().toString().isEmpty()) {
        JOptionPane.showMessageDialog(this, "Vui lòng chọn vai trò.");
        cbo_VaiTro.requestFocus();
        return false;
    }
    return true;
}
    //Nút Thêm
    private void addNhanVien() {
    if (!validateForm()) {
        return; // Dừng lại nếu xác thực thất bại
    }
    String maNV = txt_MaNV.getText().trim();
    String tenDangNhap = txt_tendn.getText().trim();
    // Kiểm tra trùng lặp Mã NV
    if (isMaNVExist(maNV)) {
        JOptionPane.showMessageDialog(this, "Mã nhân viên đã tồn tại.");
        txt_MaNV.requestFocus();
        return;
    }
    // Kiểm tra trùng lặp Tên Đăng Nhập
    if (isTenDangNhapExist(tenDangNhap)) {
        JOptionPane.showMessageDialog(this, "Tên đăng nhập đã tồn tại.");
        txt_tendn.requestFocus();
        return;
    }
    try {
        NhanVien newNV = getObjectFromForm();
        nhanVienDao.add(newNV);
        JOptionPane.showMessageDialog(this, "Thêm nhân viên thành công!");
        fillTableDangLamViec();
        fillTableNghiViec();
        clearForm();
    } catch (Exception e) {
        JOptionPane.showMessageDialog(this, "Lỗi khi thêm nhân viên: " + e.getMessage());
    }
}
    //Nút Update
    private void updateNV() {
    if (index == -1) {
        JOptionPane.showMessageDialog(this, "Vui lòng chọn nhân viên để cập nhật.");
        return;
    }
    if (!validateForm()) {
        return; // Dừng lại nếu xác thực thất bại
    }
    try {
        NhanVien updatedNV = getObjectFromForm();
        String maNV_selected_from_table = null;
        String tenDangNhap_selected_from_table = null;
        if (jTabbedPane1.getSelectedIndex() == 0) {
            maNV_selected_from_table = tbl_danglamviec.getValueAt(index, 0).toString();
            tenDangNhap_selected_from_table = tbl_danglamviec.getValueAt(index, 5).toString();
        } else if (jTabbedPane1.getSelectedIndex() == 1) {
            maNV_selected_from_table = tbl_nghiviec.getValueAt(index, 0).toString();
            tenDangNhap_selected_from_table = tbl_nghiviec.getValueAt(index, 5).toString();
        }
        if (maNV_selected_from_table == null || maNV_selected_from_table.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Không thể lấy mã nhân viên từ bảng.", "Lỗi", JOptionPane.ERROR_MESSAGE);
            return;
        }
        // Kiểm tra nếu Mã NV mới khác Mã NV cũ và đã tồn tại
        if (!updatedNV.getMaNV().equalsIgnoreCase(maNV_selected_from_table) && isMaNVExist(updatedNV.getMaNV())) {
             JOptionPane.showMessageDialog(this, "Mã nhân viên mới đã tồn tại.");
             txt_MaNV.requestFocus();
             return;
        }
        // Kiểm tra nếu Tên Đăng Nhập mới khác Tên Đăng Nhập cũ và đã tồn tại
        if (!updatedNV.getTenDangNhap().equalsIgnoreCase(tenDangNhap_selected_from_table) && isTenDangNhapExist(updatedNV.getTenDangNhap())) {
             JOptionPane.showMessageDialog(this, "Tên đăng nhập mới đã tồn tại.");
             txt_tendn.requestFocus();
             return;
        }
        List<NhanVien> allNhanVien = nhanVienDao.getAll();
        int idtoUpdate = -1;
        for (NhanVien nv : allNhanVien) {
            if (nv.getMaNV().equals(maNV_selected_from_table)) {
                idtoUpdate = nv.getID();
                break;
            }
        }
        if (idtoUpdate != -1) {
            updatedNV.setID(idtoUpdate);
            nhanVienDao.update(updatedNV);
            JOptionPane.showMessageDialog(this, "Cập nhật nhân viên thành công");
            fillTableDangLamViec();
            fillTableNghiViec();
            clearForm();
        } else {
            JOptionPane.showMessageDialog(this, "Không tìm thấy nhân viên để cập nhật.");
        }
    } catch (Exception e) {
        JOptionPane.showMessageDialog(this, "Lỗi khi cập nhật nhân viên: " + e.getMessage());
    }
}
    private void deleteNhanVien() {
    // Xác định bảng đang được chọn (Đang Làm Việc hoặc Nghỉ Việc)
    DefaultTableModel currentModel = null;
    if (jTabbedPane1.getSelectedIndex() == 0) {
        currentModel = modelDangLamViec;
    } else {
        currentModel = modelNghiViec;
    }

    // Lấy chỉ mục hàng đã chọn
    int selectedRow = -1;
    if (jTabbedPane1.getSelectedIndex() == 0) {
        selectedRow = tbl_danglamviec.getSelectedRow();
    } else {
        selectedRow = tbl_nghiviec.getSelectedRow();
    }

    if (selectedRow == -1) {
        JOptionPane.showMessageDialog(this, "Vui lòng chọn nhân viên cần xóa.");
        return;
    }

    // Lấy ID của nhân viên từ cơ sở dữ liệu
    String maNV = currentModel.getValueAt(selectedRow, 0).toString();
    NhanVien nvToDelete = null;
    for (NhanVien nv : nhanVienDao.getAll()) {
        if (nv.getMaNV().equals(maNV)) {
            nvToDelete = nv;
            break;
        }
    }

    if (nvToDelete == null) {
        JOptionPane.showMessageDialog(this, "Không tìm thấy nhân viên này trong cơ sở dữ liệu.");
        return;
    }

    int confirm = JOptionPane.showConfirmDialog(this, "Bạn có chắc chắn muốn xóa nhân viên này?", "Xác nhận xóa", JOptionPane.YES_NO_OPTION);
    if (confirm == JOptionPane.YES_OPTION) {
        try {
            nhanVienDao.delete(nvToDelete.getID());
            JOptionPane.showMessageDialog(this, "Xóa nhân viên thành công!");
            fillTableDangLamViec();
            fillTableNghiViec();
            clearForm();
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Lỗi khi xóa nhân viên: " + e.getMessage());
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
        pnlNhanVien = new javax.swing.JPanel();
        jPanel1 = new javax.swing.JPanel();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        jLabel6 = new javax.swing.JLabel();
        cbo_VaiTro = new javax.swing.JComboBox<>();
        txt_Ten = new javax.swing.JTextField();
        txt_MaNV = new javax.swing.JTextField();
        txt_tendn = new javax.swing.JTextField();
        txt_mk = new javax.swing.JTextField();
        btn_them = new javax.swing.JButton();
        btn_sua = new javax.swing.JButton();
        rdo_khonghd = new javax.swing.JRadioButton();
        rdo_hd = new javax.swing.JRadioButton();
        jLabel7 = new javax.swing.JLabel();
        btn_reset = new javax.swing.JButton();
        jLabel8 = new javax.swing.JLabel();
        txt_email = new javax.swing.JTextField();
        jLabel9 = new javax.swing.JLabel();
        txt_sdt = new javax.swing.JTextField();
        jLabel10 = new javax.swing.JLabel();
        rdo_nam = new javax.swing.JRadioButton();
        rdo_nu = new javax.swing.JRadioButton();
        btn_xoa = new javax.swing.JButton();
        jTabbedPane1 = new javax.swing.JTabbedPane();
        jPanel3 = new javax.swing.JPanel();
        jScrollPane3 = new javax.swing.JScrollPane();
        tbl_danglamviec = new javax.swing.JTable();
        jPanel4 = new javax.swing.JPanel();
        jScrollPane2 = new javax.swing.JScrollPane();
        tbl_nghiviec = new javax.swing.JTable();
        jPanel2 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        cbo_gioitinh = new javax.swing.JComboBox<>();
        jLabel11 = new javax.swing.JLabel();
        cbo_vaitro = new javax.swing.JComboBox<>();
        jPanel5 = new javax.swing.JPanel();
        txt_timkiem = new javax.swing.JTextField();

        jPanel1.setBorder(javax.swing.BorderFactory.createTitledBorder(null, "Thông Tin Nhân Viên", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Raleway SemiBold", 0, 24))); // NOI18N

        jLabel2.setFont(new java.awt.Font("Raleway SemiBold", 0, 14)); // NOI18N
        jLabel2.setText("Tên NV");

        jLabel3.setFont(new java.awt.Font("Raleway SemiBold", 0, 14)); // NOI18N
        jLabel3.setText("Mã NV");

        jLabel4.setFont(new java.awt.Font("Raleway SemiBold", 0, 14)); // NOI18N
        jLabel4.setText("Tên Đăng Nhập");

        jLabel5.setFont(new java.awt.Font("Raleway SemiBold", 0, 14)); // NOI18N
        jLabel5.setText("Mật Khẩu");

        jLabel6.setFont(new java.awt.Font("Raleway SemiBold", 0, 14)); // NOI18N
        jLabel6.setText("Vai Trò");

        btn_them.setBackground(new java.awt.Color(204, 255, 255));
        btn_them.setText("Thêm");
        btn_them.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn_themActionPerformed(evt);
            }
        });

        btn_sua.setBackground(new java.awt.Color(204, 255, 255));
        btn_sua.setText("Sửa ");
        btn_sua.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn_suaActionPerformed(evt);
            }
        });

        buttonGroup1.add(rdo_khonghd);
        rdo_khonghd.setFont(new java.awt.Font("Raleway SemiBold", 0, 12)); // NOI18N
        rdo_khonghd.setText("Nghỉ Việc");
        rdo_khonghd.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                rdo_khonghdActionPerformed(evt);
            }
        });

        buttonGroup1.add(rdo_hd);
        rdo_hd.setFont(new java.awt.Font("Raleway SemiBold", 0, 12)); // NOI18N
        rdo_hd.setText("Đang Làm Việc");
        rdo_hd.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                rdo_hdActionPerformed(evt);
            }
        });

        jLabel7.setFont(new java.awt.Font("Raleway SemiBold", 0, 14)); // NOI18N
        jLabel7.setText("Trạng Thái");

        btn_reset.setBackground(new java.awt.Color(204, 255, 255));
        btn_reset.setText("Làm Mới");
        btn_reset.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn_resetActionPerformed(evt);
            }
        });

        jLabel8.setFont(new java.awt.Font("Raleway SemiBold", 0, 14)); // NOI18N
        jLabel8.setText("Email");

        jLabel9.setFont(new java.awt.Font("Raleway SemiBold", 0, 14)); // NOI18N
        jLabel9.setText("Điện Thoại");

        jLabel10.setFont(new java.awt.Font("Raleway SemiBold", 0, 14)); // NOI18N
        jLabel10.setText("Giới Tính");

        buttonGroup2.add(rdo_nam);
        rdo_nam.setFont(new java.awt.Font("Raleway SemiBold", 0, 12)); // NOI18N
        rdo_nam.setText("Nam");
        rdo_nam.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                rdo_namActionPerformed(evt);
            }
        });

        buttonGroup2.add(rdo_nu);
        rdo_nu.setFont(new java.awt.Font("Raleway SemiBold", 0, 12)); // NOI18N
        rdo_nu.setText("Nữ");
        rdo_nu.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                rdo_nuActionPerformed(evt);
            }
        });

        btn_xoa.setBackground(new java.awt.Color(204, 255, 255));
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
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(jLabel2, javax.swing.GroupLayout.DEFAULT_SIZE, 90, Short.MAX_VALUE)
                    .addComponent(jLabel3, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jLabel8, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jLabel9, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(txt_Ten, javax.swing.GroupLayout.DEFAULT_SIZE, 260, Short.MAX_VALUE)
                    .addComponent(txt_MaNV)
                    .addComponent(txt_email)
                    .addComponent(txt_sdt))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(jLabel7, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jLabel10, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jLabel6, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jLabel4, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jLabel5, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                        .addGap(19, 19, 19)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addComponent(rdo_hd)
                                .addGap(18, 18, 18)
                                .addComponent(rdo_khonghd, javax.swing.GroupLayout.PREFERRED_SIZE, 101, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addComponent(txt_mk, javax.swing.GroupLayout.PREFERRED_SIZE, 257, javax.swing.GroupLayout.PREFERRED_SIZE)))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(18, 18, 18)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                .addComponent(txt_tendn)
                                .addComponent(cbo_VaiTro, 0, 258, Short.MAX_VALUE))
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addComponent(rdo_nam)
                                .addGap(32, 32, 32)
                                .addComponent(rdo_nu)))))
                .addGap(102, 102, 102))
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(446, 446, 446)
                .addComponent(btn_them)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(btn_sua)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(btn_reset)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(btn_xoa)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(16, 16, 16)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                    .addComponent(jLabel6)
                                    .addComponent(cbo_VaiTro, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addGap(18, 18, 18)
                                .addComponent(txt_tendn, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addComponent(jLabel4, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 22, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(18, 18, 18)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addComponent(txt_mk, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel5)))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(21, 21, 21)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(txt_MaNV, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel3))
                        .addGap(18, 18, 18)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(txt_Ten, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel2))
                        .addGap(18, 18, 18)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel8)
                            .addComponent(txt_email, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(18, 18, 18)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel9)
                            .addComponent(txt_sdt, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel10)
                            .addComponent(rdo_nam)
                            .addComponent(rdo_nu))))
                .addGap(19, 19, 19)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(rdo_khonghd, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(rdo_hd)
                    .addComponent(jLabel7))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(btn_sua)
                        .addComponent(btn_reset)
                        .addComponent(btn_xoa))
                    .addComponent(btn_them, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addContainerGap())
        );

        tbl_danglamviec.setModel(new javax.swing.table.DefaultTableModel(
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
        tbl_danglamviec.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tbl_danglamviecMouseClicked(evt);
            }
        });
        jScrollPane3.setViewportView(tbl_danglamviec);

        javax.swing.GroupLayout jPanel3Layout = new javax.swing.GroupLayout(jPanel3);
        jPanel3.setLayout(jPanel3Layout);
        jPanel3Layout.setHorizontalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jScrollPane3, javax.swing.GroupLayout.DEFAULT_SIZE, 1200, Short.MAX_VALUE)
        );
        jPanel3Layout.setVerticalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addComponent(jScrollPane3, javax.swing.GroupLayout.PREFERRED_SIZE, 273, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, Short.MAX_VALUE))
        );

        jTabbedPane1.addTab("Đang Làm Việc", jPanel3);

        tbl_nghiviec.setModel(new javax.swing.table.DefaultTableModel(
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
        tbl_nghiviec.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tbl_nghiviecMouseClicked(evt);
            }
        });
        jScrollPane2.setViewportView(tbl_nghiviec);

        javax.swing.GroupLayout jPanel4Layout = new javax.swing.GroupLayout(jPanel4);
        jPanel4.setLayout(jPanel4Layout);
        jPanel4Layout.setHorizontalGroup(
            jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jScrollPane2, javax.swing.GroupLayout.DEFAULT_SIZE, 1200, Short.MAX_VALUE)
        );
        jPanel4Layout.setVerticalGroup(
            jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel4Layout.createSequentialGroup()
                .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 195, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 59, Short.MAX_VALUE))
        );

        jTabbedPane1.addTab("Nghỉ Việc", jPanel4);

        jPanel2.setBorder(javax.swing.BorderFactory.createTitledBorder(null, "Lọc", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Raleway SemiBold", 0, 12))); // NOI18N

        jLabel1.setFont(new java.awt.Font("Raleway SemiBold", 0, 14)); // NOI18N
        jLabel1.setText("Lọc Theo Giới Tính");

        jLabel11.setFont(new java.awt.Font("Raleway SemiBold", 0, 14)); // NOI18N
        jLabel11.setText("Lọc Theo Vai Trò");

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addComponent(jLabel1)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(cbo_gioitinh, javax.swing.GroupLayout.PREFERRED_SIZE, 170, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(82, 82, 82)
                .addComponent(jLabel11)
                .addGap(18, 18, 18)
                .addComponent(cbo_vaitro, javax.swing.GroupLayout.PREFERRED_SIZE, 170, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 38, Short.MAX_VALUE))
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel1)
                    .addComponent(cbo_gioitinh, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel11)
                    .addComponent(cbo_vaitro, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
        );

        jPanel5.setBorder(javax.swing.BorderFactory.createTitledBorder(null, "Tìm Kiếm", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Raleway SemiBold", 0, 12))); // NOI18N

        javax.swing.GroupLayout jPanel5Layout = new javax.swing.GroupLayout(jPanel5);
        jPanel5.setLayout(jPanel5Layout);
        jPanel5Layout.setHorizontalGroup(
            jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel5Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(txt_timkiem)
                .addContainerGap())
        );
        jPanel5Layout.setVerticalGroup(
            jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel5Layout.createSequentialGroup()
                .addComponent(txt_timkiem, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout pnlNhanVienLayout = new javax.swing.GroupLayout(pnlNhanVien);
        pnlNhanVien.setLayout(pnlNhanVienLayout);
        pnlNhanVienLayout.setHorizontalGroup(
            pnlNhanVienLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addComponent(jTabbedPane1)
            .addGroup(pnlNhanVienLayout.createSequentialGroup()
                .addComponent(jPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(42, 42, 42)
                .addComponent(jPanel5, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addContainerGap())
        );
        pnlNhanVienLayout.setVerticalGroup(
            pnlNhanVienLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlNhanVienLayout.createSequentialGroup()
                .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(26, 26, 26)
                .addGroup(pnlNhanVienLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(jPanel2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jPanel5, javax.swing.GroupLayout.DEFAULT_SIZE, 0, Short.MAX_VALUE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jTabbedPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 289, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(18, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(pnlNhanVien, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(pnlNhanVien, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
    }// </editor-fold>//GEN-END:initComponents

    private void rdo_hdActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_rdo_hdActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_rdo_hdActionPerformed

    private void rdo_khonghdActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_rdo_khonghdActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_rdo_khonghdActionPerformed

    private void btn_themActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_themActionPerformed
       addNhanVien();
    }//GEN-LAST:event_btn_themActionPerformed

    private void btn_suaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_suaActionPerformed
        updateNV();
    }//GEN-LAST:event_btn_suaActionPerformed

    private void tbl_danglamviecMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tbl_danglamviecMouseClicked
    index = tbl_danglamviec.getSelectedRow();
    if (index != -1) { // KIỂM TRA: Nếu có hàng nào đó được chọn (index không phải -1)
    txt_MaNV.setText(tbl_danglamviec.getValueAt(index, 0).toString()); 
    txt_Ten.setText(tbl_danglamviec.getValueAt(index, 1).toString()); 
    txt_sdt.setText(tbl_danglamviec.getValueAt(index, 2).toString()); 
    txt_email.setText(tbl_danglamviec.getValueAt(index, 3).toString()); 
    String gioiTinhStr = tbl_danglamviec.getValueAt(index, 4).toString();
    if (gioiTinhStr.equals("Nam")) {
        rdo_nam.setSelected(true);
    } else if (gioiTinhStr.equals("Nữ")) {
        rdo_nu.setSelected(true);
    }
    txt_tendn.setText(tbl_danglamviec.getValueAt(index, 5).toString());
    txt_mk.setText(tbl_danglamviec.getValueAt(index, 6).toString()); 
    cbo_VaiTro.setSelectedItem(tbl_danglamviec.getValueAt(index, 7).toString()); 
    String trangThai = tbl_danglamviec.getValueAt(index, 8).toString();
    if (trangThai.equals("Đang Làm Việc")) {
        rdo_hd.setSelected(true);
    } else {
        rdo_khonghd.setSelected(true);
    }
}
    }//GEN-LAST:event_tbl_danglamviecMouseClicked

    private void tbl_nghiviecMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tbl_nghiviecMouseClicked
    index = tbl_nghiviec.getSelectedRow();
    if (index != -1) {
    txt_MaNV.setText(tbl_nghiviec.getValueAt(index, 0).toString()); 
    txt_Ten.setText(tbl_nghiviec.getValueAt(index, 1).toString()); 
    txt_sdt.setText(tbl_nghiviec.getValueAt(index, 2).toString()); 
    txt_email.setText(tbl_nghiviec.getValueAt(index, 3).toString()); 
    String gioiTinhStr = tbl_nghiviec.getValueAt(index, 4).toString();
    if (gioiTinhStr.equals("Nam")) {
        rdo_nam.setSelected(true);
    } else if (gioiTinhStr.equals("Nữ")) {
        rdo_nu.setSelected(true);
    }
    txt_tendn.setText(tbl_nghiviec.getValueAt(index, 5).toString()); 
    txt_mk.setText(tbl_nghiviec.getValueAt(index, 6).toString()); 
    cbo_VaiTro.setSelectedItem(tbl_nghiviec.getValueAt(index, 7).toString()); 
    String trangThai = tbl_nghiviec.getValueAt(index, 8).toString();
    if (trangThai.equals("Đang Làm Việc")) {
        rdo_hd.setSelected(true);
    } else { 
        rdo_khonghd.setSelected(true);
    }
}
    }//GEN-LAST:event_tbl_nghiviecMouseClicked

    private void btn_resetActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_resetActionPerformed
        clearForm();
    }//GEN-LAST:event_btn_resetActionPerformed

    private void rdo_namActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_rdo_namActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_rdo_namActionPerformed

    private void rdo_nuActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_rdo_nuActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_rdo_nuActionPerformed

    private void btn_xoaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_xoaActionPerformed
        deleteNhanVien();
    }//GEN-LAST:event_btn_xoaActionPerformed


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btn_reset;
    private javax.swing.JButton btn_sua;
    private javax.swing.JButton btn_them;
    private javax.swing.JButton btn_xoa;
    private javax.swing.ButtonGroup buttonGroup1;
    private javax.swing.ButtonGroup buttonGroup2;
    private javax.swing.JComboBox<String> cbo_VaiTro;
    private javax.swing.JComboBox<String> cbo_gioitinh;
    private javax.swing.JComboBox<String> cbo_vaitro;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel10;
    private javax.swing.JLabel jLabel11;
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
    private javax.swing.JPanel jPanel5;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JScrollPane jScrollPane3;
    private javax.swing.JTabbedPane jTabbedPane1;
    private javax.swing.JPanel pnlNhanVien;
    private javax.swing.JRadioButton rdo_hd;
    private javax.swing.JRadioButton rdo_khonghd;
    private javax.swing.JRadioButton rdo_nam;
    private javax.swing.JRadioButton rdo_nu;
    private javax.swing.JTable tbl_danglamviec;
    private javax.swing.JTable tbl_nghiviec;
    private javax.swing.JTextField txt_MaNV;
    private javax.swing.JTextField txt_Ten;
    private javax.swing.JTextField txt_email;
    private javax.swing.JTextField txt_mk;
    private javax.swing.JTextField txt_sdt;
    private javax.swing.JTextField txt_tendn;
    private javax.swing.JTextField txt_timkiem;
    // End of variables declaration//GEN-END:variables
}
