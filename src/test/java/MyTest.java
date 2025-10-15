import com.gmal.clarkin200.DIP.Order;
import com.gmal.clarkin200.DIP.right.MySqlOrderRepository;
import com.gmal.clarkin200.DIP.right.OrderService;
import com.gmal.clarkin200.DIP.right.SmtpNotifier;
import com.gmal.clarkin200.opencloseprincipal.Payment;
import com.gmal.clarkin200.opencloseprincipal.PaymentType;
import com.gmal.clarkin200.opencloseprincipal.right.*;
import com.gmal.clarkin200.singleresponsibility.right.AgeValidationService;
import com.gmal.clarkin200.singleresponsibility.right.User;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import java.util.List;

public class MyTest {

    private static AgeValidationService ageValidationService;
    private static PaymentService paymentService;
    private static OrderService orderService;

    @BeforeAll
    static void init() {
        ageValidationService = new AgeValidationService();
        // Нажаль dependency injection з Spring нема тож так
        paymentService = new PaymentService(List.of(
                new ApplePayProcessor(),
                new GooglePayProcessor(),
                new MonoBankPaymentProcessor(),
                new PrivatBankProcessor()
        ));
        orderService = new OrderService(new MySqlOrderRepository(),new SmtpNotifier());
    }

    @Test
    public void checkUserAdult () {
        User adultUser = new User(1L,"Renat","clarkin200@gmail.com",20);
        Assertions.assertEquals("User is adult",ageValidationService.checkAge(adultUser));
    }

    @Test
    public void checkUserNotAdult () {
        User nonAdultUser = new User(2L,"Mark","mark200@gmail.com",14);
        Assertions.assertEquals("ACCESS DENIED",ageValidationService.checkAge(nonAdultUser));
    }

    @Test
    public void testingPaymentService () {
        Payment monoBankPayment = new Payment(PaymentType.MONOBANK,123.34f,"Hello from monobank");
        Payment privatBankPayment = new Payment(PaymentType.PRIVATBANK,542.32f,"Hello from Privat Bank");
        Payment googlePayPayment = new Payment(PaymentType.GOOGLE_PAY,777.53f,"Hello from GooglePay");
        Payment applePayPayment = new Payment(PaymentType.APPLE_PAY,666.67f,"Hello from Apple Pay");

        paymentService.processPay(monoBankPayment);
        paymentService.processPay(privatBankPayment);
        paymentService.processPay(googlePayPayment);
        paymentService.processPay(applePayPayment);
    }

    @Test
    public void testingOrderService () {
        orderService.place(new Order("clarkin200@gmail.com"));
    }
}
