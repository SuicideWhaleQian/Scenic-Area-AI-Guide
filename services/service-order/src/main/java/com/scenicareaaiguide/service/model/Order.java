package com.scenicareaaiguide.service.model;

import java.math.BigDecimal;
import java.util.List;

public class Order {

    private Long id;
    private BigDecimal totalAmount;
    private Long userId;
    private String nikName;
    private List<Object> productList;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public BigDecimal getTotalAmount() {
        return totalAmount;
    }

    public void setTotalAmount(BigDecimal totalAmount) {
        this.totalAmount = totalAmount;
    }

    public Long getUserId() {
        return userId;
    }

    public void setUserId(Long userId) {
        this.userId = userId;
    }

    public String getNikName() {
        return nikName;
    }

    public void setNikName(String nikName) {
        this.nikName = nikName;
    }

    public List<Object> getProductList() {
        return productList;
    }

    public void setProductList(List<Object> productList) {
        this.productList = productList;
    }

    public Order(Long id, BigDecimal totalAmount, Long userId, String nikName, List<Object> productList) {
        this.id = id;
        this.totalAmount = totalAmount;
        this.userId = userId;
        this.nikName = nikName;
        this.productList = productList;
    }

    public Order() {
    }

}
