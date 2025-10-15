package com.gmal.clarkin200.DIP;

import java.util.Objects;

public class Order {
    private String customerEmail;

    public Order(String customerEmail) {
        this.customerEmail = customerEmail;
    }

    public String getCustomerEmail() {
        return customerEmail;
    }

    public void setCustomerEmail(String customerEmail) {
        this.customerEmail = customerEmail;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Order order = (Order) o;
        return Objects.equals(customerEmail, order.customerEmail);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(customerEmail);
    }

    @Override
    public String toString() {
        return "Order{" +
                "customerEmail='" + customerEmail + '\'' +
                '}';
    }
}
