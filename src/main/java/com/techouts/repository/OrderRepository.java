package com.techouts.repository;

import com.techouts.model.Orders;
import com.techouts.model.User;

import java.util.List;

public interface OrderRepository {
    void save(Orders order);
    List<Orders> findByUser(User user);
}
