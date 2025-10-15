package com.gmal.clarkin200.opencloseprincipal.right;

import com.gmal.clarkin200.opencloseprincipal.Payment;
import com.gmal.clarkin200.opencloseprincipal.PaymentType;

@PaymentProcess(PaymentType.MONOBANK)
public class MonoBankPaymentProcessor implements PaymentProcessor {
    @Override
    public String processPay(Payment payment) {
        return "Pay from MonoBank " + payment;
    }
}
