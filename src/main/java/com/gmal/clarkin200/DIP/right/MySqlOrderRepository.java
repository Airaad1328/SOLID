package com.gmal.clarkin200.DIP.right;

import com.gmal.clarkin200.DIP.Order;

// Низькорівневі деталі реалізують абстракції
public class MySqlOrderRepository implements OrderRepository{
    @Override
    public void save(Order order) {
        System.out.println("Save to MySql " + order);
    }
}
