package com.mycompany.duan1.panel;

import com.mycompany.duan1.DAO.HoaDonChiTietDAO;
import com.mycompany.duan1.DAO.HoaDonDAO;
import com.mycompany.duan1.DAO.KhachHangDao;
import com.mycompany.duan1.DAO.KichThuocDAO;
import com.mycompany.duan1.DAO.NhanVienDao;
import com.mycompany.duan1.DAO.SPChiTietDAO;
import com.mycompany.duan1.DAO.SanPhamDAO;
import com.mycompany.duan1.entity.HoaDon;
import com.mycompany.duan1.entity.HoaDonChiTiet;
import com.mycompany.duan1.entity.KhachHang;
import com.mycompany.duan1.entity.KichThuoc;
import com.mycompany.duan1.entity.NhanVien;
import com.mycompany.duan1.entity.SPChiTiet;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.math.BigDecimal;
import java.sql.Connection;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import javax.swing.DefaultComboBoxModel;
import javax.swing.JComboBox;
import javax.swing.JOptionPane;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;
//import util.XQuery;

public class BanHangJPanel extends javax.swing.JPanel {

    private NhanVienDao nhanVienDAO = new NhanVienDao();
    private KhachHangDao khachHangDAO = new KhachHangDao();
    private HoaDonDAO hoaDonDAO = new HoaDonDAO();
    private Map<String, NhanVien> nhanVienMap = new HashMap<>();
    private Map<String, KhachHang> khachHangMap = new HashMap<>();
    private DefaultTableModel modelGioHang;
    private SanPhamDAO spDAO = new SanPhamDAO();
    private SPChiTietDAO spCTDAO = new SPChiTietDAO();
    private Map<String, KichThuoc> kichThuocMap = new HashMap<>();

    private int idHoaDonDuocChon = -1;
    private HoaDonChiTietDAO hoaDonChiTietDAO = new HoaDonChiTietDAO();

    public BanHangJPanel() {
        initComponents();

        fillSPCT();
        fillCboNhanVien();
        fillCboKhachHang();
        fillCboKichCo();
        String[] columnNames = {"Mã SP", "Tên SP", "Số lượng", "Đơn giá", "Giảm giá (%)", "Thành tiền"};
        DefaultTableModel modelGioHang = new DefaultTableModel(columnNames, 0);
        tblGioHang.setModel(modelGioHang);

    }

    private void capNhatTongTien() {
        double tongTien = 0;
        for (int i = 0; i < tblGioHang.getRowCount(); i++) {
            tongTien += Double.parseDouble(tblGioHang.getValueAt(i, 5).toString());
        }
        // Giả sử bạn có 1 JLabel lblTongTien hoặc JTextField txtTongTien
        lblTongTien.setText(String.format("%.0f", tongTien));
    }

    private HoaDon taoHoaDon() {
        try {
            String tenNV = (String) cboNhanVien.getSelectedItem();
            String tenKH = (String) cboKhachHang.getSelectedItem();

            NhanVien nv = nhanVienMap.get(tenNV);
            KhachHang kh = khachHangMap.get(tenKH);

            if (nv == null || kh == null) {
                JOptionPane.showMessageDialog(this, "Không tìm thấy nhân viên hoặc khách hàng!");
                return null;
            }

            HoaDon hd = new HoaDon();
            hd.setIdKhachHang(kh.getId());
            hd.setIdNhanVien(nv.getID());
            hd.setNgayMuaHang(new Date());
            hd.setIdHTTT(1);
            hd.setTrangThai(false);
            hd.setTongTien(BigDecimal.ZERO);

//            hoaDonDAO.insert(hd); // Lưu vào DB
            // Sau khi insert, bạn cần lấy lại ID hóa đơn vừa tạo nếu có auto-increment (nếu chưa có thì sửa DAO)
            int idVuaTao = hoaDonDAO.insertReturnId(hd); // cần thêm hàm này
            hd.setId(idVuaTao);

            JOptionPane.showMessageDialog(this, "Tạo hóa đơn thành công!");
            return hd;

        } catch (Exception e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(this, "Lỗi tạo hóa đơn!");
            return null;
        }
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        jScrollPane1 = new javax.swing.JScrollPane();
        tblHoaDon = new javax.swing.JTable();
        jPanel2 = new javax.swing.JPanel();
        btnXoaKhoiGio = new javax.swing.JButton();
        jScrollPane2 = new javax.swing.JScrollPane();
        tblGioHang = new javax.swing.JTable();
        btnCapNhatSoLuong = new javax.swing.JButton();
        jPanel3 = new javax.swing.JPanel();
        jScrollPane3 = new javax.swing.JScrollPane();
        tblSanPhamChiTiet = new javax.swing.JTable();
        jPanel4 = new javax.swing.JPanel();
        lblMaHoaDon = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        jLabel6 = new javax.swing.JLabel();
        btnThanhToan = new javax.swing.JButton();
        txtNgayTao = new javax.swing.JTextField();
        txtMaHoaDon = new javax.swing.JTextField();
        txtTenNV = new javax.swing.JTextField();
        txtTienKhachDua = new javax.swing.JTextField();
        jLabel8 = new javax.swing.JLabel();
        txtGiamGia = new javax.swing.JTextField();
        lblTongTien = new javax.swing.JLabel();
        jLabel9 = new javax.swing.JLabel();
        btnTaoHoaDon = new javax.swing.JButton();
        btnTimTheoTenSP = new javax.swing.JButton();
        txtTimTenSanPham = new javax.swing.JTextField();
        btnThemVaoGio = new javax.swing.JButton();
        jLabel2 = new javax.swing.JLabel();
        cboKichCo = new javax.swing.JComboBox<>();
        cboKhachHang = new javax.swing.JComboBox<>();
        cboNhanVien = new javax.swing.JComboBox<>();
        jLabel1 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        btnHuyHoaDon = new javax.swing.JButton();

        setMinimumSize(new java.awt.Dimension(800, 600));

        jPanel1.setBorder(javax.swing.BorderFactory.createTitledBorder(null, "HÓA ĐƠN CHỜ", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Segoe UI", 1, 14))); // NOI18N

        tblHoaDon.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Mã hóa đơn", "Ngày tạo", "Nhân viên", "Khách hàng"
            }
        ));
        tblHoaDon.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tblHoaDonMouseClicked(evt);
            }
        });
        jScrollPane1.setViewportView(tblHoaDon);

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(20, 20, 20)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 377, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jScrollPane1, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, 113, Short.MAX_VALUE)
        );

        jPanel2.setBorder(javax.swing.BorderFactory.createTitledBorder(null, "Giỏ Hàng", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Segoe UI", 1, 18))); // NOI18N

        btnXoaKhoiGio.setText("Xóa sản phẩm");
        btnXoaKhoiGio.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnXoaKhoiGioActionPerformed(evt);
            }
        });

        tblGioHang.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null}
            },
            new String [] {
                "Mã sản phẩm ", "Tên sản phẩm", "Số lượng", "Đơn giá", "Giảm giá", "Thành tiền"
            }
        ));
        jScrollPane2.setViewportView(tblGioHang);

        btnCapNhatSoLuong.setText("Cập nhật SL");
        btnCapNhatSoLuong.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnCapNhatSoLuongActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel2Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jScrollPane2)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(btnCapNhatSoLuong, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(btnXoaKhoiGio, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addContainerGap())
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGap(4, 4, 4)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addGap(24, 24, 24)
                        .addComponent(btnXoaKhoiGio)
                        .addGap(18, 18, 18)
                        .addComponent(btnCapNhatSoLuong))
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 137, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        jPanel3.setBorder(javax.swing.BorderFactory.createTitledBorder(null, "Danh sách sản phẩm", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Segoe UI", 1, 18))); // NOI18N

        tblSanPhamChiTiet.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null}
            },
            new String [] {
                "ID", "Mã Sản Phẩm", "Tên sản phẩm", "Màu sắc", "Kích cỡ", "Số lượng tồn", "Đơn giá", "Giảm giá (%)"
            }
        ));
        jScrollPane3.setViewportView(tblSanPhamChiTiet);

        javax.swing.GroupLayout jPanel3Layout = new javax.swing.GroupLayout(jPanel3);
        jPanel3.setLayout(jPanel3Layout);
        jPanel3Layout.setHorizontalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jScrollPane3, javax.swing.GroupLayout.PREFERRED_SIZE, 952, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        jPanel3Layout.setVerticalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addComponent(jScrollPane3, javax.swing.GroupLayout.DEFAULT_SIZE, 146, Short.MAX_VALUE)
                .addContainerGap())
        );

        jPanel4.setBorder(javax.swing.BorderFactory.createTitledBorder(null, "Thanh Toán", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Segoe UI", 1, 14))); // NOI18N

        lblMaHoaDon.setText("Mã hóa đơn: ");

        jLabel4.setText("Ngày tạo: ");

        jLabel5.setText("Tên nhân viên:");

        jLabel6.setText("Tiền khách đưa:");

        btnThanhToan.setText("Thanh toán");
        btnThanhToan.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnThanhToanActionPerformed(evt);
            }
        });

        txtTenNV.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtTenNVActionPerformed(evt);
            }
        });

        txtTienKhachDua.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtTienKhachDuaActionPerformed(evt);
            }
        });

        jLabel8.setText("Giảm giá");

        lblTongTien.setText("vnd");

        jLabel9.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jLabel9.setText("Tổng tiền");

        javax.swing.GroupLayout jPanel4Layout = new javax.swing.GroupLayout(jPanel4);
        jPanel4.setLayout(jPanel4Layout);
        jPanel4Layout.setHorizontalGroup(
            jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel4Layout.createSequentialGroup()
                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                    .addGroup(javax.swing.GroupLayout.Alignment.LEADING, jPanel4Layout.createSequentialGroup()
                        .addContainerGap()
                        .addComponent(jLabel8)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(txtGiamGia, javax.swing.GroupLayout.PREFERRED_SIZE, 180, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(jPanel4Layout.createSequentialGroup()
                        .addComponent(jLabel6)
                        .addGap(16, 16, 16)
                        .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(btnThanhToan, javax.swing.GroupLayout.PREFERRED_SIZE, 165, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(txtTienKhachDua, javax.swing.GroupLayout.PREFERRED_SIZE, 217, javax.swing.GroupLayout.PREFERRED_SIZE))))
                .addGap(0, 32, Short.MAX_VALUE))
            .addGroup(jPanel4Layout.createSequentialGroup()
                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel4Layout.createSequentialGroup()
                        .addContainerGap()
                        .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel4, javax.swing.GroupLayout.PREFERRED_SIZE, 71, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(lblMaHoaDon))
                        .addGap(22, 22, 22)
                        .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(txtNgayTao, javax.swing.GroupLayout.PREFERRED_SIZE, 180, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(txtMaHoaDon, javax.swing.GroupLayout.PREFERRED_SIZE, 180, javax.swing.GroupLayout.PREFERRED_SIZE)))
                    .addGroup(jPanel4Layout.createSequentialGroup()
                        .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel4Layout.createSequentialGroup()
                                .addContainerGap()
                                .addComponent(jLabel5))
                            .addGroup(jPanel4Layout.createSequentialGroup()
                                .addGap(17, 17, 17)
                                .addComponent(jLabel9, javax.swing.GroupLayout.PREFERRED_SIZE, 61, javax.swing.GroupLayout.PREFERRED_SIZE)))
                        .addGap(18, 18, 18)
                        .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(lblTongTien, javax.swing.GroupLayout.PREFERRED_SIZE, 216, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(txtTenNV, javax.swing.GroupLayout.PREFERRED_SIZE, 180, javax.swing.GroupLayout.PREFERRED_SIZE))))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        jPanel4Layout.linkSize(javax.swing.SwingConstants.HORIZONTAL, new java.awt.Component[] {txtGiamGia, txtMaHoaDon, txtNgayTao, txtTenNV, txtTienKhachDua});

        jPanel4Layout.setVerticalGroup(
            jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel4Layout.createSequentialGroup()
                .addGap(21, 21, 21)
                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txtMaHoaDon, javax.swing.GroupLayout.DEFAULT_SIZE, 30, Short.MAX_VALUE)
                    .addComponent(lblMaHoaDon, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addGap(18, 18, 18)
                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txtNgayTao)
                    .addComponent(jLabel4, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addGap(20, 20, 20)
                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txtTenNV, javax.swing.GroupLayout.PREFERRED_SIZE, 34, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel5))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblTongTien, javax.swing.GroupLayout.PREFERRED_SIZE, 26, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel9))
                .addGap(14, 14, 14)
                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txtGiamGia, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel8, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txtTienKhachDua, javax.swing.GroupLayout.PREFERRED_SIZE, 34, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel6))
                .addGap(25, 25, 25)
                .addComponent(btnThanhToan, javax.swing.GroupLayout.PREFERRED_SIZE, 41, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
        );

        jPanel4Layout.linkSize(javax.swing.SwingConstants.VERTICAL, new java.awt.Component[] {jLabel4, jLabel5, jLabel6, lblMaHoaDon, txtMaHoaDon, txtNgayTao, txtTenNV});

        btnTaoHoaDon.setText("Tạo hóa đơn");
        btnTaoHoaDon.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnTaoHoaDonActionPerformed(evt);
            }
        });

        btnTimTheoTenSP.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        btnTimTheoTenSP.setText("Tìm theo tên sản phẩm");
        btnTimTheoTenSP.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnTimTheoTenSPActionPerformed(evt);
            }
        });

        btnThemVaoGio.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        btnThemVaoGio.setText("Thêm sản phẩm");
        btnThemVaoGio.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnThemVaoGioActionPerformed(evt);
            }
        });

        jLabel2.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel2.setText("Kích cỡ");

        cboKichCo.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));
        cboKichCo.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cboKichCoActionPerformed(evt);
            }
        });

        cboKhachHang.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));

        cboNhanVien.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));

        jLabel1.setText("Khách hàng:");

        jLabel3.setText("Nhân viên:");

        btnHuyHoaDon.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        btnHuyHoaDon.setForeground(new java.awt.Color(255, 0, 51));
        btnHuyHoaDon.setText("Hủy hóa đơn");
        btnHuyHoaDon.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnHuyHoaDonActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addGroup(layout.createSequentialGroup()
                        .addContainerGap()
                        .addComponent(jPanel3, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(jLabel1)
                                    .addComponent(jLabel3, javax.swing.GroupLayout.PREFERRED_SIZE, 64, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                    .addComponent(cboNhanVien, javax.swing.GroupLayout.PREFERRED_SIZE, 143, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(cboKhachHang, javax.swing.GroupLayout.PREFERRED_SIZE, 143, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(btnTaoHoaDon, javax.swing.GroupLayout.PREFERRED_SIZE, 108, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(btnHuyHoaDon)))
                            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                                .addComponent(jPanel2, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addGroup(javax.swing.GroupLayout.Alignment.LEADING, layout.createSequentialGroup()
                                    .addGap(12, 12, 12)
                                    .addComponent(btnTimTheoTenSP)
                                    .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                    .addComponent(txtTimTenSanPham, javax.swing.GroupLayout.PREFERRED_SIZE, 161, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                    .addComponent(btnThemVaoGio, javax.swing.GroupLayout.PREFERRED_SIZE, 136, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                    .addComponent(jLabel2)
                                    .addGap(18, 18, 18)
                                    .addComponent(cboKichCo, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(jPanel4, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addGap(136, 136, 136))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(10, 10, 10)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(btnTaoHoaDon, javax.swing.GroupLayout.PREFERRED_SIZE, 42, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(18, 18, 18)
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                    .addComponent(cboKhachHang, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(jLabel1))
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                    .addComponent(cboNhanVien, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(jLabel3))
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                .addComponent(btnHuyHoaDon, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(jPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(btnTimTheoTenSP, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(txtTimTenSanPham, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(btnThemVaoGio, javax.swing.GroupLayout.PREFERRED_SIZE, 36, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel2)
                            .addComponent(cboKichCo, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)))
                    .addComponent(jPanel4, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jPanel3, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGap(18, 18, 18))
        );
    }// </editor-fold>//GEN-END:initComponents

    private void txtTenNVActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtTenNVActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtTenNVActionPerformed

    private void txtTienKhachDuaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtTienKhachDuaActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtTienKhachDuaActionPerformed


    private void btnThemVaoGioActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnThemVaoGioActionPerformed
        // TODO add your handling code here:

        int selectedRow = tblSanPhamChiTiet.getSelectedRow();

        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(null, "Vui lòng chọn một sản phẩm trong bảng!");
            return;
        }

        // Lấy dữ liệu từ bảng sản phẩm
        String maSP = tblSanPhamChiTiet.getValueAt(selectedRow, 1).toString();
        String tenSP = tblSanPhamChiTiet.getValueAt(selectedRow, 2).toString();
        int soLuongTon = Integer.parseInt(tblSanPhamChiTiet.getValueAt(selectedRow, 5).toString());
        double donGia = Double.parseDouble(tblSanPhamChiTiet.getValueAt(selectedRow, 6).toString());
        double giamGia = Double.parseDouble(tblSanPhamChiTiet.getValueAt(selectedRow, 7).toString()); // ví dụ: 10 cho 10%
        // Hỏi số lượng muốn thêm
        String input = JOptionPane.showInputDialog(null, "Nhập số lượng muốn thêm:", "Thêm sản phẩm", JOptionPane.PLAIN_MESSAGE);

        if (input == null || input.trim().isEmpty()) {
            return; // người dùng bấm Cancel hoặc không nhập
        }

        int soLuongMuonThem;
        try {
            soLuongMuonThem = Integer.parseInt(input);
            if (soLuongMuonThem <= 0) {
                JOptionPane.showMessageDialog(null, "Số lượng phải lớn hơn 0");
                return;
            }
            if (soLuongMuonThem > soLuongTon) {
                JOptionPane.showMessageDialog(null, "Số lượng vượt quá số lượng tồn (" + soLuongTon + ")");
                return;
            }
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(null, "Vui lòng nhập số!");
            return;
        }

        // Kiểm tra nếu sản phẩm đã có trong giỏ thì cộng dồn
        DefaultTableModel gioHangModel = (DefaultTableModel) tblGioHang.getModel();
        boolean daTonTai = false;

        for (int i = 0; i < gioHangModel.getRowCount(); i++) {
            String maSPTrongGio = gioHangModel.getValueAt(i, 0).toString();
            if (maSP.equals(maSPTrongGio)) {
                int soLuongCu = Integer.parseInt(gioHangModel.getValueAt(i, 2).toString());
                int soLuongMoi = soLuongCu + soLuongMuonThem;

                if (soLuongMoi > soLuongTon) {
                    JOptionPane.showMessageDialog(null, "Tổng số lượng trong giỏ vượt quá tồn kho!");
                    return;
                }

                gioHangModel.setValueAt(soLuongMoi, i, 2);
                gioHangModel.setValueAt(giamGia, i, 4); // ✅ Cập nhật giảm giá nếu cần
                gioHangModel.setValueAt(soLuongMoi * donGia * (1 - giamGia / 100), i, 5); // Cập nhật thành tiền (cột cuối)
                daTonTai = true;
                break;
            }
        }

        if (!daTonTai) {
            double thanhTien = donGia * soLuongMuonThem * (1 - giamGia / 100);
            Object[] row = new Object[]{
                maSP,
                tenSP,
                soLuongMuonThem,
                donGia,
                giamGia,
                thanhTien
            };
            gioHangModel.addRow(row);
        }

        // ✅ Cập nhật số lượng tồn trong bảng danh sách sản phẩm
        int soLuongConLai = soLuongTon - soLuongMuonThem;
        tblSanPhamChiTiet.setValueAt(soLuongConLai, selectedRow, 5);
        capNhatTongTien();
        // sau khi thêm vào giỏ
        capNhatTongTienGiam(); // 👉 Thêm dòng này
    }//GEN-LAST:event_btnThemVaoGioActionPerformed

    public void loadGioHangTheoHoaDon(int idHoaDon) {

        modelGioHang = (DefaultTableModel) tblGioHang.getModel();
// Xóa dữ liệu cũ
        modelGioHang.setRowCount(0);

        modelGioHang.setRowCount(0);
        List<HoaDonChiTiet> list = hoaDonChiTietDAO.selectByHoaDon(idHoaDon);
        for (HoaDonChiTiet hdct : list) {
            modelGioHang.addRow(new Object[]{
                hdct.getIdSPCT(),
                hdct.getTenSP(),
                hdct.getSoLuong(),
                hdct.getDonGia()
            });
        }
    }


    private void btnTaoHoaDonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnTaoHoaDonActionPerformed
        // TODO add your handling code here:
        HoaDon newHD = taoHoaDon(); // Tạo hóa đơn mới và trả về hóa đơn vừa tạo
        if (newHD != null) {
            themDongVaoBang(newHD); // chỉ thêm 1 dòng
        }

    }//GEN-LAST:event_btnTaoHoaDonActionPerformed

    private void tblHoaDonMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tblHoaDonMouseClicked
        // TODO add your handling code here:
        int row = tblHoaDon.getSelectedRow();
        if (row != -1) {
            String maHD = tblHoaDon.getValueAt(row, 0).toString();     // Cột 0: Mã HD
            String ngayTao = tblHoaDon.getValueAt(row, 1).toString();  // Cột 1: Ngày tạo
            String tenNV = tblHoaDon.getValueAt(row, 2).toString();    // Cột 2: Tên nhân viên

            txtMaHoaDon.setText(maHD);
            txtNgayTao.setText(ngayTao);
            txtTenNV.setText(tenNV);
        }
    }//GEN-LAST:event_tblHoaDonMouseClicked

    private void btnThanhToanActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnThanhToanActionPerformed
        // TODO add your handling code here:
        int confirm = JOptionPane.showConfirmDialog(null, "Xác nhận thanh toán?", "Xác nhận", JOptionPane.YES_NO_OPTION);
        if (confirm != JOptionPane.YES_OPTION) {
            return;
        }
        DefaultTableModel modelGioHang = (DefaultTableModel) tblGioHang.getModel();
        if (modelGioHang.getRowCount() == 0) {
            JOptionPane.showMessageDialog(null, "Giỏ hàng trống!");
            return;
        }

        double tongTien = 0;
        for (int i = 0; i < modelGioHang.getRowCount(); i++) {
            tongTien += Double.parseDouble(modelGioHang.getValueAt(i, 5).toString());
        }

        double tienKhachDua;
        try {
            tienKhachDua = Double.parseDouble(txtTienKhachDua.getText().trim());
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(null, "Vui lòng nhập số tiền hợp lệ!");
            return;
        }

        if (tienKhachDua < tongTien) {
            JOptionPane.showMessageDialog(null, "Tiền khách đưa không đủ!");
            return;
        }

        double tienThua = tienKhachDua - tongTien;

        // ✅ 1. Tạo hóa đơn trong DB
        // ✅ 1. Lấy mã hóa đơn đã có từ giao diện
        String maHD = txtMaHoaDon.getText().trim();
        if (maHD.isEmpty()) {
            JOptionPane.showMessageDialog(null, "Vui lòng nhập hoặc chọn mã hóa đơn trước khi thanh toán!");
            return;
        }

        // ✅ 2. Lưu chi tiết hóa đơn + cập nhật số lượng sản phẩm
        for (int i = 0; i < modelGioHang.getRowCount(); i++) {
            String maSP = modelGioHang.getValueAt(i, 0).toString();
            int soLuong = Integer.parseInt(modelGioHang.getValueAt(i, 2).toString());
            double donGia = Double.parseDouble(modelGioHang.getValueAt(i, 3).toString());
            int idHoaDon = hoaDonChiTietDAO.layIDHoaDonMoiNhat();

            hoaDonChiTietDAO.themChiTiet(idHoaDon, maSP, soLuong, donGia);
//            spDAO.capNhatSoLuongSauKhiBan(maSP, soLuong);
        }
        int idHoaDon = hoaDonChiTietDAO.layIDHoaDonMoiNhat();
        hoaDonDAO.capNhatTongTien(idHoaDon, tongTien);
        hoaDonDAO.capNhatTrangThaiHoaDon(idHoaDon, 1); // 1 = đã thanh toán

        int rowCount = tblGioHang.getRowCount();

        for (int i = 0; i < rowCount; i++) {
            String maSPCT = tblGioHang.getValueAt(i, 0).toString(); // Giả sử cột 0 là MaSPCT
            int soLuongMua = Integer.parseInt(tblGioHang.getValueAt(i, 2).toString()); // Giả sử cột 2 là SoLuong

            // Gọi DAO để trừ số lượng
            spCTDAO.truSoLuongSPCT(maSPCT, soLuongMua);
        }

        // ✅ 3. Hiển thị thông báo
        JOptionPane.showMessageDialog(null, "Thanh toán thành công!\nTiền thừa: " + tienThua + " VND");

        // ✅ 4. Reset giao diện
        modelGioHang.setRowCount(0);
        txtTienKhachDua.setText("");
        lblTongTien.setText("0");
        capNhatLaiBangSanPham(); // Load lại dữ liệu SP sau khi cập nhật tồn kho
        DefaultTableModel modelHoaDonCho = (DefaultTableModel) tblHoaDon.getModel();
        modelHoaDonCho.setRowCount(0);
        txtMaHoaDon.setText("");
        txtGiamGia.setText("");
        txtNgayTao.setText("");
        txtTenNV.setText("");
        txtTienKhachDua.setText("");


    }//GEN-LAST:event_btnThanhToanActionPerformed

    private void btnXoaKhoiGioActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnXoaKhoiGioActionPerformed
        // TODO add your handling code here:
        int selectedRow = tblGioHang.getSelectedRow();

        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(null, "Vui lòng chọn sản phẩm cần xóa trong giỏ hàng!");
            return;
        }

        DefaultTableModel model = (DefaultTableModel) tblGioHang.getModel();
        model.removeRow(selectedRow);

        // Sau khi xóa, cập nhật lại tổng tiền
        double tongTienMoi = 0;
        for (int i = 0; i < model.getRowCount(); i++) {
            tongTienMoi += Double.parseDouble(model.getValueAt(i, 4).toString()); // cột 4: Thành tiền
        }

        lblTongTien.setText(String.valueOf(tongTienMoi));
        capNhatLaiBangSanPham();
        txtGiamGia.setText("");

    }//GEN-LAST:event_btnXoaKhoiGioActionPerformed

    private void btnTimTheoTenSPActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnTimTheoTenSPActionPerformed
        // TODO add your handling code here:
        String tuKhoa = txtTimTenSanPham.getText().trim();
        SPChiTietDAO dao = new SPChiTietDAO();
        List<SPChiTiet> list = dao.timKiemTheoTen(tuKhoa);

        DefaultTableModel model = (DefaultTableModel) tblSanPhamChiTiet.getModel();
        model.setRowCount(0); // Xóa dữ liệu cũ

        for (SPChiTiet spct : list) {
            model.addRow(new Object[]{
                spct.getIdSPCT(),
                spct.getMaSPCT(),
                spct.getTenSanPham(),
                spct.getMauSac(),
                spct.getKichThuoc(),
                spct.getSoLuong(),
                spct.getDonGia(),
                spct.getGiamGia()
            });
        }

        if (list.isEmpty()) {
            JOptionPane.showMessageDialog(null, "Không tìm thấy sản phẩm nào!");
        }
    }//GEN-LAST:event_btnTimTheoTenSPActionPerformed

    private void btnCapNhatSoLuongActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCapNhatSoLuongActionPerformed
        // TODO add your handling code here:
        capNhatLaiBangSanPham();
        DefaultTableModel modelGioHang = (DefaultTableModel) tblGioHang.getModel();
        modelGioHang.setRowCount(0);
    }//GEN-LAST:event_btnCapNhatSoLuongActionPerformed

    private void cboKichCoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cboKichCoActionPerformed
        // TODO add your handling code here:
        String tenKichCo = (String) cboKichCo.getSelectedItem();
        if (tenKichCo == null) {
            return;
        }

        KichThuoc kichCo = kichThuocMap.get(tenKichCo);
        if (kichCo != null) {
            int idKichCo = kichCo.getId();
            locSanPhamTheoKichCo(idKichCo);
        }
    }//GEN-LAST:event_cboKichCoActionPerformed

    private void btnHuyHoaDonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnHuyHoaDonActionPerformed
        // TODO add your handling code here:
        int row = tblHoaDon.getSelectedRow();
        if (row < 0) {
            JOptionPane.showMessageDialog(
                    this,
                    "Vui lòng chọn 1 hóa đơn trong danh sách!",
                    "Thông báo",
                    JOptionPane.INFORMATION_MESSAGE
            );
            return; // Dừng lại, không thực hiện tiếp
        }
        int confirm = JOptionPane.showConfirmDialog(
                this,
                "Bạn có chắc muốn hủy hóa đơn này?",
                "Xác nhận hủy",
                JOptionPane.YES_NO_OPTION,
                JOptionPane.WARNING_MESSAGE
        );

        if (confirm == JOptionPane.YES_OPTION) {
            DefaultTableModel modelHoaDonCho = (DefaultTableModel) tblHoaDon.getModel();
            modelHoaDonCho.setRowCount(row);
            txtMaHoaDon.setText("");
            txtGiamGia.setText("");
            txtNgayTao.setText("");
            txtTenNV.setText("");
            txtTienKhachDua.setText("");
        }

    }//GEN-LAST:event_btnHuyHoaDonActionPerformed


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnCapNhatSoLuong;
    private javax.swing.JButton btnHuyHoaDon;
    private javax.swing.JButton btnTaoHoaDon;
    private javax.swing.JButton btnThanhToan;
    private javax.swing.JButton btnThemVaoGio;
    private javax.swing.JButton btnTimTheoTenSP;
    private javax.swing.JButton btnXoaKhoiGio;
    private javax.swing.JComboBox<String> cboKhachHang;
    private javax.swing.JComboBox<String> cboKichCo;
    private javax.swing.JComboBox<String> cboNhanVien;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JPanel jPanel4;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JScrollPane jScrollPane3;
    private javax.swing.JLabel lblMaHoaDon;
    private javax.swing.JLabel lblTongTien;
    private javax.swing.JTable tblGioHang;
    private javax.swing.JTable tblHoaDon;
    private javax.swing.JTable tblSanPhamChiTiet;
    private javax.swing.JTextField txtGiamGia;
    private javax.swing.JTextField txtMaHoaDon;
    private javax.swing.JTextField txtNgayTao;
    private javax.swing.JTextField txtTenNV;
    private javax.swing.JTextField txtTienKhachDua;
    private javax.swing.JTextField txtTimTenSanPham;
    // End of variables declaration//GEN-END:variables

    private void fillSPCT() {
        SPChiTietDAO dao = new SPChiTietDAO();
        List<SPChiTiet> list = dao.getAll();

        DefaultTableModel model = (DefaultTableModel) tblSanPhamChiTiet.getModel();
        model.setRowCount(0);
        for (SPChiTiet spct : list) {
            model.addRow(new Object[]{
                spct.getIdSPCT(),
                spct.getMaSPCT(),
                spct.getTenSanPham(),
                spct.getMauSac(),
                spct.getKichThuoc(),
                spct.getSoLuong(),
                spct.getDonGia(),
                spct.getGiamGia()
            });
        }

// throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    private void fillCboKichCo() {
        DefaultComboBoxModel<String> model = new DefaultComboBoxModel<>();
        kichThuocMap.clear(); // Xóa map cũ nếu có

        for (KichThuoc kt : new KichThuocDAO().getAll()) {
            model.addElement(kt.getTen());
            kichThuocMap.put(kt.getTen(), kt); // Ánh xạ tên → object
        }

        cboKichCo.setModel(model);
    }

    private void fillCboNhanVien() {
        DefaultComboBoxModel<String> modelNV = new DefaultComboBoxModel<>();
        for (NhanVien nv : nhanVienDAO.getAll()) {
            modelNV.addElement(nv.getTen());
            nhanVienMap.put(nv.getTen(), nv); // Lưu ánh xạ
        }
        cboNhanVien.setModel(modelNV);
    }

    private void fillCboKhachHang() {
        DefaultComboBoxModel<String> modelKH = new DefaultComboBoxModel<>();
        for (KhachHang kh : khachHangDAO.getall()) {
            modelKH.addElement(kh.getTen());
            khachHangMap.put(kh.getTen(), kh); // Lưu ánh xạ
        }
        cboKhachHang.setModel(modelKH);
    }

    private void loadTableHoaDon() {
        DefaultTableModel model = (DefaultTableModel) tblHoaDon.getModel();
        model.setRowCount(0);

        List<HoaDon> list = hoaDonDAO.getHoaDonViewList();
        for (HoaDon hd : list) {
            model.addRow(new Object[]{
                "HD" + hd.getId(), // Tạo Mã Hóa Đơn từ ID
                hd.getNgayMuaHang(),
                hd.getTenNhanVien(),
                hd.getTenKhachHang()
            });
        }
    }

    private void themDongVaoBang(HoaDon hd) {
        DefaultTableModel model = (DefaultTableModel) tblHoaDon.getModel();

        String tenNV = cboNhanVien.getSelectedItem().toString();
        String tenKH = cboKhachHang.getSelectedItem().toString();

        model.addRow(new Object[]{
            "HD" + hd.getId(),
            hd.getNgayMuaHang(),
            tenNV,
            tenKH
        });
    }

    public void capNhatLaiBangSanPham() {
        SPChiTietDAO dao = new SPChiTietDAO();
        List<SPChiTiet> list = dao.getAll();

        DefaultTableModel model = (DefaultTableModel) tblSanPhamChiTiet.getModel();
        model.setRowCount(0);
        for (SPChiTiet spct : list) {
            model.addRow(new Object[]{
                spct.getIdSPCT(),
                spct.getMaSPCT(),
                spct.getTenSanPham(),
                spct.getMauSac(),
                spct.getKichThuoc(),
                spct.getSoLuong(),
                spct.getDonGia(),
                spct.getGiamGia()
            });
        }
    }

    private void locSanPhamTheoKichCo(int idKichCo) {
        DefaultTableModel model = (DefaultTableModel) tblSanPhamChiTiet.getModel();
        model.setRowCount(0); // Xóa bảng

        List<SPChiTiet> list = new SPChiTietDAO().selectByKichCo(idKichCo);

        for (SPChiTiet spct : list) {
            model.addRow(new Object[]{
                spct.getIdSPCT(),
                spct.getMaSPCT(),
                spct.getTenSanPham(),
                spct.getMauSac(),
                spct.getKichThuoc(),
                spct.getSoLuong(),
                spct.getDonGia(),
                spct.getGiamGia()
            });
        }
    }

    private void capNhatTongTienGiam() {
        DefaultTableModel gioHangModel = (DefaultTableModel) tblGioHang.getModel();
        double tongTienGiam = 0.0;

        for (int i = 0; i < gioHangModel.getRowCount(); i++) {
            int soLuong = Integer.parseInt(gioHangModel.getValueAt(i, 2).toString());   // cột số lượng
            double donGia = Double.parseDouble(gioHangModel.getValueAt(i, 3).toString()); // cột đơn giá
            String maSP = gioHangModel.getValueAt(i, 0).toString(); // dùng để tra giảm giá theo mã

            // 👉 Lấy giảm giá từ bảng tblSanPhamChiTiet
            double giamGia = 0.0;
            for (int j = 0; j < tblSanPhamChiTiet.getRowCount(); j++) {
                String maSPChiTiet = tblSanPhamChiTiet.getValueAt(j, 1).toString(); // cột mã sản phẩm
                if (maSP.equals(maSPChiTiet)) {
                    giamGia = Double.parseDouble(tblSanPhamChiTiet.getValueAt(j, 7).toString()); // cột giảm giá
                    break;
                }
            }

            double tienGiam = soLuong * donGia * (giamGia / 100);
            tongTienGiam += tienGiam;
        }

        // ✅ Gán vào ô txtGiamGia
        txtGiamGia.setText(String.format("%.0f", tongTienGiam));
    }

}
