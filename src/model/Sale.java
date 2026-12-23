package model;

import java.sql.Date;

public class Sale {

    private int saleId;
    private int productId;
    private int quantity;
    private Date saleDate;
    private double totalAmount;

    public Sale(int saleId, int productId, int quantity,
                Date saleDate, double totalAmount) {
        this.saleId = saleId;
        this.productId = productId;
        this.quantity = quantity;
        this.saleDate = saleDate;
        this.totalAmount = totalAmount;
    }

    public int getSaleId() { return saleId; }
    public int getProductId() { return productId; }
    public int getQuantity() { return quantity; }
    public Date getSaleDate() { return saleDate; }
    public double getTotalAmount() { return totalAmount; }
}