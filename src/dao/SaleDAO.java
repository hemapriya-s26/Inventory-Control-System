
package dao;

import database.DBConnection;
import model.Sale;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class SaleDAO {

    // ADD SALE
    public boolean addSale(Sale sale) {

        String sql = "INSERT INTO sales(product_id, quantity, sale_date, total_amount) VALUES (?, ?, ?, ?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, sale.getProductId());
            ps.setInt(2, sale.getQuantity());
            ps.setDate(3, sale.getSaleDate());
            ps.setDouble(4, sale.getTotalAmount());

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    // GET ALL SALES
    public List<Sale> getAllSales() {

        List<Sale> sales = new ArrayList<>();

        String sql = "SELECT * FROM sales";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {

                Sale sale = new Sale(
                    rs.getInt("sale_id"),
                    rs.getInt("product_id"),
                    rs.getInt("quantity"),
                    rs.getDate("sale_date"),
                    rs.getDouble("total_amount")
                );

                sales.add(sale);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return sales;
    }

    // UPDATE SALE
    public boolean updateSale(Sale sale) {

        String sql = "UPDATE sales SET product_id=?, quantity=?, sale_date=?, total_amount=? WHERE sale_id=?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, sale.getProductId());
            ps.setInt(2, sale.getQuantity());
            ps.setDate(3, sale.getSaleDate());
            ps.setDouble(4, sale.getTotalAmount());
            ps.setInt(5, sale.getSaleId());

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    // DELETE SALE
    public boolean deleteSale(int saleId) {

        String sql = "DELETE FROM sales WHERE sale_id=?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, saleId);

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }
}
