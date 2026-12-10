package view;

 /*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */

import java.text.DecimalFormat;
import javax.swing.JOptionPane;


/**
 *
 * @author ACER
 */
public class form_TiketWisata extends javax.swing.JFrame {
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(form_TiketWisata.class.getName());

    private int persenDiskon = 0;

    public form_TiketWisata() {
        initComponents();
        setLocationRelativeTo(null);
    }

    private void hanyaAngka(java.awt.event.KeyEvent evt) {
        char c = evt.getKeyChar();
        if (!Character.isDigit(c) && c != java.awt.event.KeyEvent.VK_BACK_SPACE) {
            evt.consume();
        }
    }

    private int hargaTiket() {
        String kategori = String.valueOf(cmbKategori.getSelectedItem());
        if (kategori.equals("VIP (Rp.50.000)")) {
            return 50000;
        } else if (kategori.equals("Pelajar (Rp.15.000)")) {
            return 15000;
        }
        return 25000; 
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        pnlHeader = new javax.swing.JPanel();
        lblJudul = new javax.swing.JLabel();
        jPanel1 = new javax.swing.JPanel();
        jlabel = new javax.swing.JLabel();
        jlabel1 = new javax.swing.JLabel();
        jlabel2 = new javax.swing.JLabel();
        jlabel3 = new javax.swing.JLabel();
        txtNama = new javax.swing.JTextField();
        cmbKategori = new javax.swing.JComboBox<>();
        txtJumlah = new javax.swing.JTextField();
        txtBayar = new javax.swing.JTextField();
        pnlRingkasan = new javax.swing.JPanel();
        lblTotal1 = new javax.swing.JLabel();
        lblKembalian1 = new javax.swing.JLabel();
        lblTotal = new javax.swing.JLabel();
        lblKembalian = new javax.swing.JLabel();
        lblPromo = new javax.swing.JLabel();
        btnHitung = new javax.swing.JButton();
        btnPromo = new javax.swing.JButton();
        btnReset = new javax.swing.JButton();
        btnKeluar = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("Pemesanan Tiket Wisata");
        setResizable(false);

        pnlHeader.setBackground(new java.awt.Color(13, 43, 94));

        lblJudul.setFont(new java.awt.Font("Segoe UI", 1, 22)); // NOI18N
        lblJudul.setForeground(new java.awt.Color(255, 255, 255));
        lblJudul.setText("Pemesanan Tiket Wisata");

        javax.swing.GroupLayout pnlHeaderLayout = new javax.swing.GroupLayout(pnlHeader);
        pnlHeader.setLayout(pnlHeaderLayout);
        pnlHeaderLayout.setHorizontalGroup(
            pnlHeaderLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlHeaderLayout.createSequentialGroup()
                .addGap(24, 24, 24)
                .addComponent(lblJudul, javax.swing.GroupLayout.PREFERRED_SIZE, 264, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        pnlHeaderLayout.setVerticalGroup(
            pnlHeaderLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlHeaderLayout.createSequentialGroup()
                .addGap(18, 18, 18)
                .addComponent(lblJudul, javax.swing.GroupLayout.PREFERRED_SIZE, 49, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(21, Short.MAX_VALUE))
        );

        jPanel1.setBackground(new java.awt.Color(255, 255, 255));

        jlabel.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jlabel.setText("Nama Pengunjung");

        jlabel1.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jlabel1.setText("Kategori Tiket");

        jlabel2.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jlabel2.setText("Jumlah Tiket");

        jlabel3.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jlabel3.setText("Uang Bayar (Rp)");

        txtNama.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N

        cmbKategori.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        cmbKategori.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Reguler (Rp. 25.000)", "VIP (Rp.50.000)", "Pelajar (Rp.15.000)" }));

        txtJumlah.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        txtJumlah.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyTyped(java.awt.event.KeyEvent evt) {
                txtJumlahKeyTyped(evt);
            }
        });

        txtBayar.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        txtBayar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtBayarActionPerformed(evt);
            }
        });
        txtBayar.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyTyped(java.awt.event.KeyEvent evt) {
                txtBayarKeyTyped(evt);
            }
        });

        pnlRingkasan.setBackground(new java.awt.Color(243, 246, 251));

        lblTotal1.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        lblTotal1.setForeground(new java.awt.Color(90, 90, 90));
        lblTotal1.setText("Total Bayar");

        lblKembalian1.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        lblKembalian1.setForeground(new java.awt.Color(90, 90, 90));
        lblKembalian1.setText("Kembalian");

        lblTotal.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        lblTotal.setForeground(new java.awt.Color(0, 70, 200));
        lblTotal.setText("Rp. 0");

        lblKembalian.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        lblKembalian.setForeground(new java.awt.Color(0, 128, 60));
        lblKembalian.setText("Rp. 0");

        lblPromo.setFont(new java.awt.Font("Segoe UI", 2, 12)); // NOI18N
        lblPromo.setForeground(new java.awt.Color(90, 90, 90));
        lblPromo.setText("Promo: belum digunakan");

        javax.swing.GroupLayout pnlRingkasanLayout = new javax.swing.GroupLayout(pnlRingkasan);
        pnlRingkasan.setLayout(pnlRingkasanLayout);
        pnlRingkasanLayout.setHorizontalGroup(
            pnlRingkasanLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlRingkasanLayout.createSequentialGroup()
                .addGap(18, 18, 18)
                .addGroup(pnlRingkasanLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(pnlRingkasanLayout.createSequentialGroup()
                        .addGroup(pnlRingkasanLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(lblTotal1, javax.swing.GroupLayout.PREFERRED_SIZE, 180, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(lblTotal, javax.swing.GroupLayout.PREFERRED_SIZE, 180, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(12, 12, 12)
                        .addGroup(pnlRingkasanLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(lblKembalian1, javax.swing.GroupLayout.PREFERRED_SIZE, 180, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(lblKembalian, javax.swing.GroupLayout.PREFERRED_SIZE, 180, javax.swing.GroupLayout.PREFERRED_SIZE)))
                    .addComponent(lblPromo, javax.swing.GroupLayout.PREFERRED_SIZE, 372, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18))
        );
        pnlRingkasanLayout.setVerticalGroup(
            pnlRingkasanLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlRingkasanLayout.createSequentialGroup()
                .addGap(14, 14, 14)
                .addGroup(pnlRingkasanLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblTotal1)
                    .addComponent(lblKembalian1))
                .addGap(4, 4, 4)
                .addGroup(pnlRingkasanLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblTotal)
                    .addComponent(lblKembalian))
                .addGap(8, 8, 8)
                .addComponent(lblPromo)
                .addGap(14, 14, 14))
        );

        btnHitung.setBackground(new java.awt.Color(0, 0, 153));
        btnHitung.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        btnHitung.setForeground(new java.awt.Color(255, 255, 255));
        btnHitung.setText("Hitung Bayar");
        btnHitung.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnHitungActionPerformed(evt);
            }
        });

        btnPromo.setBackground(new java.awt.Color(255, 51, 0));
        btnPromo.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        btnPromo.setForeground(new java.awt.Color(20, 20, 20));
        btnPromo.setText("Masukkan Promo");
        btnPromo.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnPromoActionPerformed(evt);
            }
        });

        btnReset.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        btnReset.setText("Reset");
        btnReset.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnResetActionPerformed(evt);
            }
        });

        btnKeluar.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        btnKeluar.setText("Keluar");
        btnKeluar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnKeluarActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(24, 24, 24)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jlabel, javax.swing.GroupLayout.PREFERRED_SIZE, 130, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jlabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 130, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jlabel2, javax.swing.GroupLayout.PREFERRED_SIZE, 130, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jlabel3, javax.swing.GroupLayout.PREFERRED_SIZE, 130, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(12, 12, 12)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(txtNama, javax.swing.GroupLayout.PREFERRED_SIZE, 266, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(cmbKategori, javax.swing.GroupLayout.PREFERRED_SIZE, 266, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(txtJumlah, javax.swing.GroupLayout.PREFERRED_SIZE, 266, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(txtBayar, javax.swing.GroupLayout.PREFERRED_SIZE, 266, javax.swing.GroupLayout.PREFERRED_SIZE)))
                    .addComponent(pnlRingkasan, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addComponent(btnHitung, javax.swing.GroupLayout.PREFERRED_SIZE, 198, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(12, 12, 12)
                        .addComponent(btnPromo, javax.swing.GroupLayout.PREFERRED_SIZE, 198, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addComponent(btnReset, javax.swing.GroupLayout.PREFERRED_SIZE, 198, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(btnKeluar, javax.swing.GroupLayout.PREFERRED_SIZE, 198, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addGap(24, 24, 24))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(24, 24, 24)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.CENTER)
                    .addComponent(jlabel)
                    .addComponent(txtNama, javax.swing.GroupLayout.PREFERRED_SIZE, 36, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(12, 12, 12)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.CENTER)
                    .addComponent(jlabel1)
                    .addComponent(cmbKategori, javax.swing.GroupLayout.PREFERRED_SIZE, 36, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(12, 12, 12)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.CENTER)
                    .addComponent(jlabel2)
                    .addComponent(txtJumlah, javax.swing.GroupLayout.PREFERRED_SIZE, 36, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(12, 12, 12)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.CENTER)
                    .addComponent(jlabel3)
                    .addComponent(txtBayar, javax.swing.GroupLayout.PREFERRED_SIZE, 36, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(22, 22, 22)
                .addComponent(pnlRingkasan, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(22, 22, 22)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnHitung, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnPromo, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(10, 10, 10)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnReset, javax.swing.GroupLayout.PREFERRED_SIZE, 36, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnKeluar, javax.swing.GroupLayout.PREFERRED_SIZE, 36, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(24, 24, 24))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(pnlHeader, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(pnlHeader, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, 0)
                .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void txtJumlahKeyTyped(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txtJumlahKeyTyped
        hanyaAngka(evt);
    }//GEN-LAST:event_txtJumlahKeyTyped

    private void txtBayarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtBayarActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtBayarActionPerformed

    private void txtBayarKeyTyped(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txtBayarKeyTyped
        hanyaAngka(evt);
    }//GEN-LAST:event_txtBayarKeyTyped

    private void btnHitungActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnHitungActionPerformed
        // TODO add your handling code here:
  
    if (txtNama.getText().trim().isEmpty()) {
        JOptionPane.showMessageDialog(this, "Nama pengunjung wajib diisi!",
            "Peringatan", JOptionPane.WARNING_MESSAGE);
        txtNama.requestFocus();
        return;
    }

    try {
        // 2. Konversi angka dengan blok try-catch
        int jumlah = Integer.parseInt(txtJumlah.getText().trim());
        int bayar  = Integer.parseInt(txtBayar.getText().trim());

        if (jumlah <= 0) {
            JOptionPane.showMessageDialog(this, "Jumlah tiket minimal 1!",
                "Peringatan", JOptionPane.WARNING_MESSAGE);
            txtJumlah.requestFocus();
            return;
        }

        // 3. Tentukan tarif berdasarkan kategori terpilih
        String kategori = String.valueOf(cmbKategori.getSelectedItem());
        int hargaSatuan = 25000;
        if (kategori.equals("VIP (Rp.50.000)")) {
            hargaSatuan = 50000;
        } else if (kategori.equals("Pelajar (Rp.15.000)")) {
            hargaSatuan = 15000;
        }

        int total = hargaSatuan * jumlah;
        int diskon = total * persenDiskon / 100;
        total = total - diskon;
        DecimalFormat df = new DecimalFormat("#,###");
        lblTotal.setText("Rp. " + df.format(total));

        // 4. Validasi nominal uang bayar
        if (bayar < total) {
            lblKembalian.setText("Rp. 0");
            JOptionPane.showMessageDialog(this,
                "Uang bayar kurang Rp. " + df.format(total - bayar),
                "Pembayaran Kurang", JOptionPane.WARNING_MESSAGE);
            txtBayar.requestFocus();
        } else {
            int kembali = bayar - total;
            lblKembalian.setText("Rp. " + df.format(kembali));
            JOptionPane.showMessageDialog(this,
                "Transaksi atas nama " + txtNama.getText().trim() + " berhasil!",
                "Sukses", JOptionPane.INFORMATION_MESSAGE);
        }
    } catch (NumberFormatException e) {
        JOptionPane.showMessageDialog(this,
            "Pastikan kolom Jumlah Tiket dan Uang Bayar terisi angka bulat!",
            "Input Error", JOptionPane.ERROR_MESSAGE);
    }
    }//GEN-LAST:event_btnHitungActionPerformed

    private void btnPromoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnPromoActionPerformed
        
        int jumlah;
        try {
            jumlah = Integer.parseInt(txtJumlah.getText().trim());
        } catch (NumberFormatException e) {
            jumlah = 0;
        }

        if (jumlah <= 0) {
            JOptionPane.showMessageDialog(this,
                "Isi Jumlah Tiket terlebih dahulu sebelum menggunakan promo!",
                "Peringatan", JOptionPane.WARNING_MESSAGE);
            txtJumlah.requestFocus();
            return;
        }

        String kodePromo = JOptionPane.showInputDialog(this, "Masukkan Kode Promo:");
        if (kodePromo == null) {
            return; 
        }

        if (kodePromo.trim().equalsIgnoreCase("HEMAT10")) {
            persenDiskon = 10;

            int totalNormal = hargaTiket() * jumlah;
            int diskon = totalNormal * persenDiskon / 100;
            int totalSetelahDiskon = totalNormal - diskon;

            DecimalFormat df = new DecimalFormat("#,###");
            lblTotal.setText("Rp. " + df.format(totalSetelahDiskon));
            lblPromo.setText("Promo HEMAT10 aktif, hemat Rp. " + df.format(diskon));

            int bayar;
            try {
                bayar = Integer.parseInt(txtBayar.getText().trim());
            } catch (NumberFormatException e) {
                bayar = 0;
            }
            int kembali = Math.max(bayar - totalSetelahDiskon, 0);
            lblKembalian.setText("Rp. " + df.format(kembali));

            JOptionPane.showMessageDialog(this,
                "Kode promo berhasil digunakan!\nPotongan Diskon 10%: Rp. " + df.format(diskon)
                + "\nTotal Bayar Baru: Rp. " + df.format(totalSetelahDiskon),
                "Sukses", JOptionPane.INFORMATION_MESSAGE);
        } else {
            JOptionPane.showMessageDialog(this,
                "Kode promo salah atau tidak valid!",
                "Gagal", JOptionPane.ERROR_MESSAGE);
        }
    }//GEN-LAST:event_btnPromoActionPerformed

    private void btnResetActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnResetActionPerformed
        // TODO add your handling code here:
    int jawab = JOptionPane.showConfirmDialog(this,
        "Kosongkan seluruh data transaksi?", "Konfirmasi Reset",
        JOptionPane.YES_NO_OPTION, JOptionPane.QUESTION_MESSAGE);

    if (jawab == JOptionPane.YES_OPTION) {
        txtNama.setText("");
        cmbKategori.setSelectedIndex(0);
        txtJumlah.setText("1");
        txtBayar.setText("0");
        lblTotal.setText("Rp. 0");
        lblKembalian.setText("Rp. 0");
        persenDiskon = 0;
        lblPromo.setText("Promo: belum digunakan");
        txtNama.requestFocus();
    }
    }//GEN-LAST:event_btnResetActionPerformed

    private void btnKeluarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnKeluarActionPerformed
        // TODO add your handling code here:
        int jawab = JOptionPane.showConfirmDialog(this,
        "Anda yakin ingin menutup aplikasi?", "Konfirmasi Keluar",
        JOptionPane.YES_NO_OPTION, JOptionPane.QUESTION_MESSAGE);

    if (jawab == JOptionPane.YES_OPTION) {
        System.exit(0);
    }
    }//GEN-LAST:event_btnKeluarActionPerformed

    /**
     * @param args the command line arguments
     */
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
        } catch (ReflectiveOperationException | javax.swing.UnsupportedLookAndFeelException ex) {
            logger.log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(() -> new form_TiketWisata().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnHitung;
    private javax.swing.JButton btnKeluar;
    private javax.swing.JButton btnPromo;
    private javax.swing.JButton btnReset;
    private javax.swing.JComboBox<String> cmbKategori;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JLabel jlabel;
    private javax.swing.JLabel jlabel1;
    private javax.swing.JLabel jlabel2;
    private javax.swing.JLabel jlabel3;
    private javax.swing.JLabel lblJudul;
    private javax.swing.JLabel lblKembalian;
    private javax.swing.JLabel lblKembalian1;
    private javax.swing.JLabel lblPromo;
    private javax.swing.JLabel lblTotal;
    private javax.swing.JLabel lblTotal1;
    private javax.swing.JPanel pnlHeader;
    private javax.swing.JPanel pnlRingkasan;
    private javax.swing.JTextField txtBayar;
    private javax.swing.JTextField txtJumlah;
    private javax.swing.JTextField txtNama;
    // End of variables declaration//GEN-END:variables
}
