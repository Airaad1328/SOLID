package com.gmal.clarkin200.opencloseprincipal;

import java.util.Objects;

public class Payment {
    private PaymentType paymentType;
    private float value;
    private String description;

    public Payment(PaymentType paymentType, float value, String description) {
        this.paymentType = paymentType;
        this.value = value;
        this.description = description;
    }

    public PaymentType getPaymentType() {
        return paymentType;
    }

    public void setPaymentType(PaymentType paymentType) {
        this.paymentType = paymentType;
    }

    public float getValue() {
        return value;
    }

    public void setValue(float value) {
        this.value = value;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Payment payment = (Payment) o;
        return Float.compare(value, payment.value) == 0 && paymentType == payment.paymentType && Objects.equals(description, payment.description);
    }

    @Override
    public int hashCode() {
        return Objects.hash(paymentType, value, description);
    }

    @Override
    public String toString() {
        return "Payment{" +
                "paymentType=" + paymentType +
                ", value=" + value +
                ", description='" + description + '\'' +
                '}';
    }
}
