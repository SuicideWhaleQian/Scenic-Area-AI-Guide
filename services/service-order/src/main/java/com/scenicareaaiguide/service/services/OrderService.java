package com.scenicareaaiguide.service.services;

import com.scenicareaaiguide.service.model.Order;

public interface OrderService {

    Order createOder(Long productId, Long userId);
}