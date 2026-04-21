package com.scenicareaaiguide.service.services.impl;

import com.alibaba.nacos.shaded.com.google.common.collect.Lists;
import com.scenicareaaiguide.service.model.Order;
import com.scenicareaaiguide.service.services.OrderService;

public class OrderServiceImpl implements OrderService {

    @Override
    public Order createOder(Long productId, Long userId) {

        Order order = new Order();

        order.setId(0l);
        order.setUserId(userId);
        order.setNikName(null);
        order.setProductList(Lists.newArrayList());
        order.setTotalAmount(null);
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'createOder'");
    }

}
