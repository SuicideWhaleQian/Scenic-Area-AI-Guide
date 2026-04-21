package com.scenicareaaiguide.service.services.impl;

import java.math.BigDecimal;

import org.springframework.stereotype.Service;

import com.scenicareaaiguide.service.model.Product;
import com.scenicareaaiguide.service.services.ProductService;

@Service
public class ProductServiceImpl implements ProductService {

    @Override
    public Product getProduct(Long productId) {
        Product product = new Product();
        product.setId(productId);
        product.setNum(100);
        product.setPrice(new BigDecimal(100));
        product.setProductName("华为手机");

        return product;
    }

}
