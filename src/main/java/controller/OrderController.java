package controller;

import model.Order;
import view.OrderView;
import repository.OrderRepository;
import service.PriceCalculator;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
/**
 *
 * @author user
 */
public class OrderController {

    private OrderView view;
    private OrderRepository repository;
    private PriceCalculator calculator;

    public OrderController(OrderView view,
            OrderRepository repository,
            PriceCalculator calculator) {

        this.view = view;
        this.repository = repository;
        this.calculator = calculator;

        this.view.addPesanListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                prosesPesanan();
            }
        });
    }

    private void prosesPesanan() {

        try {
            String nama = view.getNama();
            String levelPedas = view.getLevelPedas();
            String topping = view.getTopping();

            if (nama.isEmpty() || topping.isEmpty()) {
                view.tampilkanPesan(
                        "Nama dan topping harus diisi!"
                );
                return;
            }

            int totalHarga = calculator.hitung(topping);

            Order order = new Order(
                    nama,
                    levelPedas,
                    topping,
                    totalHarga
            );

            repository.simpan(order);

            view.setTotalHarga(totalHarga);

            view.tampilkanPesan(
                    "Pesanan berhasil disimpan!"
            );

        } catch (Exception e) {
            view.tampilkanPesan(
                    "Gagal menyimpan pesanan: " + e.getMessage()
            );
        }
    }
}
