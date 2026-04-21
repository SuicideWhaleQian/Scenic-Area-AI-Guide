package com.scenicareaaiguide.service.model;

import java.math.BigDecimal;

public class Product {
    private Long id;
    private BigDecimal price;
    private String productName;
    private int num;

    public Product() {
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public BigDecimal getPrice() {
        return price;
    }

    public void setPrice(BigDecimal price) {
        this.price = price;
    }

    public int getNum() {
        return num;
    }

    public void setNum(int num) {
        this.num = num;
    }

    public String getProductName() {
        return productName;
    }

    public void setProductName(String productName) {
        this.productName = productName;
    }

    public Product(Long id, BigDecimal price, String productName, int num) {
        this.id = id;
        this.price = price;
        this.productName = productName;
        this.num = num;
    }

}
