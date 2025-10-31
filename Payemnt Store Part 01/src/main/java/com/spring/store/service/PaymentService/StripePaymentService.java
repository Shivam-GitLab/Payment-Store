package com.spring.store.service.PaymentService;
import com.spring.store.repository.PaymentService;
import org.springframework.beans.factory.annotation.Value;

import java.util.List;

//@Service("stripe")
//@Primary
public class StripePaymentService implements PaymentService {

    //
    @Value("${stripe.apiUrl}")
    private String apiUrl;
    @Value("${stripe.enabled}")
    private boolean enabled;
    @Value("${stripe.timeout:30003` }")
    private int timeout;
    @Value("${${stripe.supportedCurrencies")
    private List<String> supportedCurrencies;
    @Override
    public void processPayment(double amount) {
/*        System.out.println("01. STRIPE");
        System.out.println("Amount: " + amount);*/
        System.out.println("01. STRIPE");
        System.out.println("API URL: " + apiUrl);
        System.out.println("Enabled: " + enabled);
        System.out.println("Timeout: " + timeout);
        System.out.println("Currencies: " + supportedCurrencies);
        System.out.println("Amount: " + amount);
    }
}
