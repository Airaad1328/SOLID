package com.gmal.clarkin200.DIP.wrong;

import com.gmal.clarkin200.DIP.Order;

//Низькорівнений модуль
public class MySqlOrderRepository {
    void save(Order order) {
        System.out.println("Save to MySql " + order);
    }
}
