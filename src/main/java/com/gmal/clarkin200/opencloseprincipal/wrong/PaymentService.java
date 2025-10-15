package com.gmal.clarkin200.opencloseprincipal.wrong;

import com.gmal.clarkin200.opencloseprincipal.Payment;

public class PaymentService {

    // Порушення Open/Close Principal чим більше буде способів оплат тим більше буде case
    public void processPay (Payment payment) {
        switch (payment.getPaymentType()) {
            case MONOBANK -> System.out.println("Pay fron MONOBANK " + payment);
            case APPLE_PAY -> System.out.println("Pay fron APPLE_PAY " + payment);
            case GOOGLE_PAY -> System.out.println("Pay fron GOOGLE_PAY " + payment);
            case PRIVATBANK -> System.out.println("Pay fron PRIVATBANK " + payment);
        }
    }
}
