package com.techouts.service_implementation;

import com.techouts.model.CartItem;
import com.techouts.model.OrderItem;
import com.techouts.model.Orders;
import com.techouts.model.Product;
import com.techouts.model.User;
import com.techouts.repository.CartRepository;
import com.techouts.repository.OrderRepository;
import com.techouts.repository.ProductRepository;
import com.techouts.service.OrderService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Service
@Transactional
public class OrderServiceImpl implements OrderService {
    private final OrderRepository orderRepository;
    private final ProductRepository productRepository;
    private final CartRepository cartRepository;

    public OrderServiceImpl(OrderRepository orderRepository, ProductRepository productRepository, CartRepository cartRepository) {
        this.orderRepository = orderRepository;
        this.productRepository = productRepository;
        this.cartRepository = cartRepository;
    }

    @Override
    public void placeSingleProductOrder(User user, Product product, int quantity, String address, String paymentMethod) {
        if (user == null || product == null || quantity <= 0 || product.getStock() < quantity) {
            return;
        }

        Orders order = new Orders();
        order.setUsers(user);
        order.setAddress(address);
        order.setPaymentMethod(paymentMethod);
        order.setOrderDate(LocalDateTime.now());

        OrderItem item = new OrderItem();
        item.setOrder(order);
        item.setProduct(product);
        item.setQuantity(quantity);
        item.setPrice(product.getPrice());

        List<OrderItem> items = new ArrayList<>();
        items.add(item);
        order.setItems(items);
        order.setTotalAmount(product.getPrice() * quantity);

        product.setStock(product.getStock() - quantity);
        orderRepository.save(order);
    }

    @Override
    public void placeOrderFromCart(User user, String address, String paymentMethod, int[] productIds, int[] quantities) {
        if (user == null || productIds == null || quantities == null || productIds.length != quantities.length) {
            return;
        }

        Orders order = new Orders();
        order.setUsers(user);
        order.setAddress(address);
        order.setPaymentMethod(paymentMethod);
        order.setOrderDate(LocalDateTime.now());

        List<OrderItem> orderItems = new ArrayList<>();
        double totalAmount = 0.0;

        for (int i = 0; i < productIds.length; i++) {
            int quantity = quantities[i];
            if (quantity <= 0) {
                continue;
            }

            Product product = productRepository.findById(productIds[i]);
            if (product == null || product.getStock() < quantity) {
                continue;
            }

            OrderItem orderItem = new OrderItem();
            orderItem.setOrder(order);
            orderItem.setProduct(product);
            orderItem.setQuantity(quantity);
            orderItem.setPrice(product.getPrice());
            orderItems.add(orderItem);

            totalAmount += product.getPrice() * quantity;

            product.setStock(product.getStock() - quantity);

            CartItem cartItem = cartRepository.findCartItemByUserAndProductId(user, product.getProductId());
            if (cartItem != null) {
                cartRepository.delete(cartItem);
            }
        }

        if (orderItems.isEmpty()) {
            return;
        }
        order.setItems(orderItems);
        order.setTotalAmount(totalAmount);
        orderRepository.save(order);
    }

    @Override
    public List<Orders> getOrdersByUser(User user) {
        return orderRepository.findByUser(user);
    }
}
