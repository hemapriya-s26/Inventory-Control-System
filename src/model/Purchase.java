package model;

import java.sql.Date;

public class Purchase {

    private int purchaseId;
    private int productId;
    private int supplierId;
    private int quantity;
    private Date purchaseDate;
    private double totalAmount;

    public Purchase(int purchaseId, int productId, int supplierId,
                    int quantity, Date purchaseDate, double totalAmount) {
        this.purchaseId = purchaseId;
        this.productId = productId;
        this.supplierId = supplierId;
        this.quantity = quantity;
        this.purchaseDate = purchaseDate;
        this.totalAmount = totalAmount;
    }

    public int getPurchaseId() { return purchaseId; }
    public int getProductId() { return productId; }
    public int getSupplierId() { return supplierId; }
    public int getQuantity() { return quantity; }
    public Date getPurchaseDate() { return purchaseDate; }
    public double getTotalAmount() { return totalAmount; }
}