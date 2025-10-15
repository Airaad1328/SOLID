package com.gmal.clarkin200.opencloseprincipal.right;

import com.gmal.clarkin200.opencloseprincipal.Payment;
import com.gmal.clarkin200.opencloseprincipal.PaymentType;

import java.util.Collection;
import java.util.HashMap;
import java.util.Map;
//Кода наче стало більше але якщо використовувати Spring все було б простіше
public class PaymentService {

    private Map<PaymentType,PaymentProcessor> registry;

    public PaymentService (Collection<PaymentProcessor> processors) {
        this.registry = new HashMap<>();
        for (PaymentProcessor p : processors) {
            PaymentType key = p.getClass().getAnnotation(PaymentProcess.class).value();
            registry.put(key,p);
        }
    }

    public void processPay (Payment payment) {
        PaymentProcessor paymentProcess = registry.get(payment.getPaymentType());
        System.out.println(paymentProcess.processPay(payment));
    }
}
