
import service.PriceCalculator;
import view.OrderView;
import repository.OrderRepository;
import repository.JdbcOrderRepository;
import controller.OrderController;
import javax.swing.SwingUtilities;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */
/**
 *
 * @author user
 */
public class Proyek {

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {

            // Membuat perhitungan harga topping
            PriceCalculator calculator = topping -> {
                int jumlahTopping = topping.split(",").length;
                return jumlahTopping * 3000;
            };

            // Membuat repository
            OrderRepository repository = new JdbcOrderRepository();

            // Membuat tampilan
            OrderView view = new OrderView();

            // Menghubungkan semua bagian aplikasi
            new OrderController(view, repository, calculator);

            // Menampilkan aplikasi
            view.setVisible(true);
        });
    }
}
