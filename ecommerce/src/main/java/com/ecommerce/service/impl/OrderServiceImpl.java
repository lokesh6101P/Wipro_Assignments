package com.ecommerce.service.impl;

import com.ecommerce.model.Order;
import com.ecommerce.service.CartValidator;
import com.ecommerce.service.InventoryService;
import com.ecommerce.service.OrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Arrays;
import java.util.List;

@Service
public class OrderServiceImpl implements OrderService {

    @Autowired
    private InventoryService inventoryService;

    @Autowired
    private CartValidator cartValidator;

    @Override
    public String checkout(String cartId) {
        if (!cartValidator.validateCart(cartId)) {
            return "Cart is invalid";
        }

        List<String> itemIds = Arrays.asList("ITEM001", "ITEM002");

        for (String itemId : itemIds) {
            if (!inventoryService.isAvailable(itemId)) {
                return "Item out of stock";
            }
        }

        Order order = new Order("ORD123", itemIds);
        return "Checkout successful for " + cartId;
    }
}
