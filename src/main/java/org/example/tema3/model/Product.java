package org.example.tema3.model;

import javafx.beans.property.*;

/**
 * This class represents a product with id, name, price and stock quantity properties.
 */

public class Product {
    private IntegerProperty productId = new SimpleIntegerProperty();
    private StringProperty productName = new SimpleStringProperty();
    private DoubleProperty price = new SimpleDoubleProperty();
    private IntegerProperty stockQuantity = new SimpleIntegerProperty();

    public Product() {
    }

    public Product(int productId, String productName, double price, int stockQuantity) {
        this.productId.set(productId);
        this.productName.set(productName);
        this.price.set(price);
        this.stockQuantity.set(stockQuantity);
    }

    public int getProductId() {
        return productId.get();
    }

    public void setProductId(int productId) {
        this.productId.set(productId);
    }

    public IntegerProperty productIdProperty() {
        return productId;
    }

    public String getProductName() {
        return productName.get();
    }

    public void setProductName(String productName) {
        this.productName.set(productName);
    }

    public StringProperty productNameProperty() {
        return productName;
    }

    public double getPrice() {
        return price.get();
    }

    public void setPrice(double price) {
        this.price.set(price);
    }

    public DoubleProperty priceProperty() {
        return price;
    }

    public int getStockQuantity() {
        return stockQuantity.get();
    }

    public void setStockQuantity(int stockQuantity) {
        this.stockQuantity.set(stockQuantity);
    }

    public IntegerProperty stockQuantityProperty() {
        return stockQuantity;
    }

    @Override
    public String toString() {
        return "Product{" +
                "productId=" + productId +
                ", productName='" + productName + '\'' +
                ", price=" + price +
                ", stockQuantity=" + stockQuantity +
                '}';
    }
}
