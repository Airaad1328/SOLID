package com.gmal.clarkin200.DIP.right;

import com.gmal.clarkin200.DIP.Order;

//Високоврівневий модуль знає лише про абстракції
public class OrderService {
    private final OrderRepository repository;
    private final Notifier notifier;

    public OrderService(OrderRepository repository, Notifier notifier) {
        this.repository = repository;
        this.notifier = notifier;
    }

    public void place(Order order) {
        repository.save(order);
        notifier.send(order.getCustomerEmail(), "Дякую за замовлення!");
    }
}
