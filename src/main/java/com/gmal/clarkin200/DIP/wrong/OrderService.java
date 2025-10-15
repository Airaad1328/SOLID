package com.gmal.clarkin200.DIP.wrong;

import com.gmal.clarkin200.DIP.Order;

//Високорівнений модуль
public class OrderService {
    private final MySqlOrderRepository repo = new MySqlOrderRepository(); // ЗАЛЕЖНІСТЬ ВІД КОНКРЕТИКИ
    private final SmtpEmailSender email = new SmtpEmailSender();          // ЗАЛЕЖНІСТЬ ВІД КОНКРЕТИКИ

    void place(Order order) {
        repo.save(order);
        email.send(order.getCustomerEmail(), "Дякую за замовлення!");
    }
}
