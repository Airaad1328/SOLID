package com.gmal.clarkin200.opencloseprincipal.right;

import com.gmal.clarkin200.opencloseprincipal.Payment;
import com.gmal.clarkin200.opencloseprincipal.PaymentType;

@PaymentProcess(PaymentType.GOOGLE_PAY)
public class GooglePayProcessor implements PaymentProcessor{
    @Override
    public String processPay(Payment payment) {
       return "Pay from GOOGLEPAY " + payment;
    }
}
