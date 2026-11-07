package view;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionListener;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
/**
 *
 * @author user
 */
public class OrderView extends JFrame {

    private JTextField txtNama;
    private JComboBox<String> cmbLevelPedas;
    private JTextField txtTopping;
    private JButton btnPesan;
    private JLabel lblTotalHarga;

    public OrderView() {

        setTitle("Pemesanan Seblak Prasmanan");
        setSize(400, 350);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel panel = new JPanel(new GridLayout(6, 2, 10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        panel.add(new JLabel("Nama Pelanggan"));
        txtNama = new JTextField();
        panel.add(txtNama);

        panel.add(new JLabel("Level Pedas"));
        cmbLevelPedas = new JComboBox<>(
                new String[]{"Tidak Pedas", "Sedang", "Pedas", "Extra Pedas"}
        );
        panel.add(cmbLevelPedas);

        panel.add(new JLabel("Topping"));
        txtTopping = new JTextField();
        panel.add(txtTopping);

        panel.add(new JLabel("Total Harga"));
        lblTotalHarga = new JLabel("Rp0");
        panel.add(lblTotalHarga);

        panel.add(new JLabel(""));
        btnPesan = new JButton("Pesan Sekarang");
        panel.add(btnPesan);

        add(panel);
    }

    public String getNama() {
        return txtNama.getText();
    }

    public String getLevelPedas() {
        return cmbLevelPedas.getSelectedItem().toString();
    }

    public String getTopping() {
        return txtTopping.getText();
    }

    public void setTotalHarga(int harga) {
        lblTotalHarga.setText("Rp" + harga);
    }

    public void addPesanListener(ActionListener listener) {
        btnPesan.addActionListener(listener);
    }

    public void tampilkanPesan(String pesan) {
        JOptionPane.showMessageDialog(this, pesan);
    }
}
