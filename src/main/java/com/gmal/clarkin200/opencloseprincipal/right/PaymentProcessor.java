package com.gmal.clarkin200.opencloseprincipal.right;

import com.gmal.clarkin200.opencloseprincipal.Payment;

public interface PaymentProcessor {
    String processPay(Payment payment);
}
