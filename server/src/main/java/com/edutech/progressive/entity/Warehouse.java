package com.edutech.progressive.entity;

import java.util.ArrayList;
import java.util.List;

import javax.persistence.CascadeType;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.OneToMany;

import com.fasterxml.jackson.annotation.JsonIgnore;

@Entity
public class Warehouse implements Comparable<Warehouse> {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int warehouseId;

    @ManyToOne
    @JoinColumn(name = "supplier_id")
    private Supplier supplier;

    private String warehouseName;
    private String location;
    private int capacity;

    @JsonIgnore
    @OneToMany(mappedBy = "warehouse", cascade = CascadeType.REMOVE)
    private List<Product> products = new ArrayList<>();

    public Warehouse() {
    }

    public Warehouse(int warehouseId, Supplier supplier, String warehouseName, String location, int capacity) {
        this.warehouseId = warehouseId;
        this.supplier = supplier;
        this.warehouseName = warehouseName;
        this.location = location;
        this.capacity = capacity;
    }

    // Convenience constructor kept for the JDBC layer (works with plain supplier ids)
    public Warehouse(int warehouseId, int supplierId, String warehouseName, String location, int capacity) {
        this.warehouseId = warehouseId;
        setSupplierId(supplierId);
        this.warehouseName = warehouseName;
        this.location = location;
        this.capacity = capacity;
    }

    public int getWarehouseId() {
        return warehouseId;
    }

    public void setWarehouseId(int warehouseId) {
        this.warehouseId = warehouseId;
    }

    public Supplier getSupplier() {
        return supplier;
    }

    public void setSupplier(Supplier supplier) {
        this.supplier = supplier;
    }

    @JsonIgnore
    public int getSupplierId() {
        return supplier == null ? 0 : supplier.getSupplierId();
    }

    @JsonIgnore
    public void setSupplierId(int supplierId) {
        Supplier ref = new Supplier();
        ref.setSupplierId(supplierId);
        this.supplier = ref;
    }

    public String getWarehouseName() {
        return warehouseName;
    }

    public void setWarehouseName(String warehouseName) {
        this.warehouseName = warehouseName;
    }

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    public int getCapacity() {
        return capacity;
    }

    public void setCapacity(int capacity) {
        this.capacity = capacity;
    }

    public List<Product> getProducts() {
        return products;
    }

    public void setProducts(List<Product> products) {
        this.products = products;
    }

    @Override
    public int compareTo(Warehouse o) {
        return Integer.compare(o.capacity, capacity);
    }
}
