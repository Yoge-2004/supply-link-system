package com.edutech.progressive.entity;

import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;

import com.fasterxml.jackson.annotation.JsonIgnore;

/**
 * Product Entity
 */
@Entity
public class Product {

    // Instance variables
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int productId;

    @ManyToOne
    @JoinColumn(name = "warehouse_id")
    private Warehouse warehouse;

    private String productName;
    private String productDescription;
    private int quantity;
    private long price;

    // Default Constructor
    public Product() {}

    // Parameterised Constructor
    public Product(int productId, Warehouse warehouse, String productName, String productDescription, int quantity,
            long price) {
        this.productId = productId;
        this.warehouse = warehouse;
        this.productName = productName;
        this.productDescription = productDescription;
        this.quantity = quantity;
        this.price = price;
    }

    // Convenience constructor kept for the JDBC layer (works with plain warehouse ids)
    public Product(int productId, int warehouseId, String productName, String productDescription, int quantity,
            long price) {
        this.productId = productId;
        setWarehouseId(warehouseId);
        this.productName = productName;
        this.productDescription = productDescription;
        this.quantity = quantity;
        this.price = price;
    }

    /*
        Getters and Setters
    */

    public int getProductId() {
        return productId;
    }

    public void setProductId(int productId) {
        this.productId = productId;
    }

    public Warehouse getWarehouse() {
        return warehouse;
    }

    public void setWarehouse(Warehouse warehouse) {
        this.warehouse = warehouse;
    }

    @JsonIgnore
    public int getWarehouseId() {
        return warehouse == null ? 0 : warehouse.getWarehouseId();
    }

    @JsonIgnore
    public void setWarehouseId(int warehouseId) {
        Warehouse ref = new Warehouse();
        ref.setWarehouseId(warehouseId);
        this.warehouse = ref;
    }

    public String getProductName() {
        return productName;
    }

    public void setProductName(String productName) {
        this.productName = productName;
    }

    public String getProductDescription() {
        return productDescription;
    }

    public void setProductDescription(String productDescription) {
        this.productDescription = productDescription;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public long getPrice() {
        return price;
    }

    public void setPrice(long price) {
        this.price = price;
    }
}
