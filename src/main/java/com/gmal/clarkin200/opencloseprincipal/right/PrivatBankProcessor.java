package com.gmal.clarkin200.opencloseprincipal.right;

import com.gmal.clarkin200.opencloseprincipal.Payment;
import com.gmal.clarkin200.opencloseprincipal.PaymentType;

@PaymentProcess(PaymentType.PRIVATBANK)
public class PrivatBankProcessor implements PaymentProcessor{

    @Override
    public String processPay(Payment payment) {
        return "Pay from PrivatBank " + payment;
    }
}
