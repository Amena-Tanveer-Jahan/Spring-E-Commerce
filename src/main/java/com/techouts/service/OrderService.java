package com.techouts.service;

import com.techouts.model.Orders;
import com.techouts.model.Product;
import com.techouts.model.User;

import java.util.List;

public interface OrderService {
    void placeSingleProductOrder(User user, Product product, int quantity, String address, String paymentMethod);
    void placeOrderFromCart(User user, String address, String paymentMethod, int[] productIds, int[] quantities);
    List<Orders> getOrdersByUser(User user);
}
