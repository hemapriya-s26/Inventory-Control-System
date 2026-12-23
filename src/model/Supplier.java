package model;

public class Supplier {

    private int supplierId;
    private String supplierName;
    private String contact;
    private String email;
    private String address;

    public Supplier(int supplierId, String supplierName,
                    String contact, String email, String address) {
        this.supplierId = supplierId;
        this.supplierName = supplierName;
        this.contact = contact;
        this.email = email;
        this.address = address;
    }

    public int getSupplierId() {
        return supplierId;
    }

    public String getSupplierName() {
        return supplierName;
    }

    public String getContact() {
        return contact;
    }

    public String getEmail() {
        return email;
    }

    public String getAddress() {
        return address;
    }
}