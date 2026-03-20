package service;

import model.Order;

public class OrderService {

    public void processOrder(Order order) {
        System.out.println("Processing order ID: " + order.getOrderId());
    }
}