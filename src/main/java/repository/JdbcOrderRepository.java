package repository;

import database.Database;
import model.Order;
import java.sql.Connection;
import java.sql.PreparedStatement;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
/**
 *
 * @author user
 */
public class JdbcOrderRepository implements OrderRepository {

    @Override
    public void simpan(Order order) throws Exception {

        String sql = "INSERT INTO pesanan "
                + "(nama, level_pedas, topping, total_harga) "
                + "VALUES (?, ?, ?, ?)";

        try (Connection conn = Database.connect(); PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, order.getNama());
            pstmt.setString(2, order.getLevelPedas());
            pstmt.setString(3, order.getTopping());
            pstmt.setInt(4, order.getTotalHarga());

            pstmt.executeUpdate();
        }
    }
}
