
package dao;

import database.DBConnection;
import model.Purchase;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class PurchaseDAO {

    // ADD PURCHASE
    public boolean addPurchase(Purchase purchase) {

        String sql = "INSERT INTO purchases(product_id, supplier_id, quantity, purchase_date, total_amount) VALUES (?, ?, ?, ?, ?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, purchase.getProductId());
            ps.setInt(2, purchase.getSupplierId());
            ps.setInt(3, purchase.getQuantity());
            ps.setDate(4, purchase.getPurchaseDate());
            ps.setDouble(5, purchase.getTotalAmount());

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    // GET ALL PURCHASES
    public List<Purchase> getAllPurchases() {

        List<Purchase> purchases = new ArrayList<>();

        String sql = "SELECT * FROM purchases";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {

                Purchase purchase = new Purchase(
                    rs.getInt("purchase_id"),
                    rs.getInt("product_id"),
                    rs.getInt("supplier_id"),
                    rs.getInt("quantity"),
                    rs.getDate("purchase_date"),
                    rs.getDouble("total_amount")
                );

                purchases.add(purchase);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return purchases;
    }

    // UPDATE PURCHASE
    public boolean updatePurchase(Purchase purchase) {

        String sql = "UPDATE purchases SET product_id=?, supplier_id=?, quantity=?, purchase_date=?, total_amount=? WHERE purchase_id=?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, purchase.getProductId());
            ps.setInt(2, purchase.getSupplierId());
            ps.setInt(3, purchase.getQuantity());
            ps.setDate(4, purchase.getPurchaseDate());
            ps.setDouble(5, purchase.getTotalAmount());
            ps.setInt(6, purchase.getPurchaseId());

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    // DELETE PURCHASE
    public boolean deletePurchase(int purchaseId) {

        String sql = "DELETE FROM purchases WHERE purchase_id=?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, purchaseId);

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }
}
