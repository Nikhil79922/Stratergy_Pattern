package StratergyPatterns;

import StratergyPatterns.Resolver.PaymentService;
import StratergyPatterns.Resolver.PaymentStratergiesResolver;
import StratergyPatterns.contract.PaymentTypes;
import StratergyPatterns.service.RazorpayPayment;
import StratergyPatterns.service.StripePayment;
import StratergyPatterns.service.UpiPayment;

public class PaymentOps {

    static void main(String[] args) {
        PaymentStratergiesResolver resolver = new PaymentStratergiesResolver();

        resolver.register(PaymentTypes.RazorPay, new RazorpayPayment());
        resolver.register(PaymentTypes.StripePay, new StripePayment());
        resolver.register(PaymentTypes.UPIPay, new UpiPayment());

        PaymentService paymentService = new PaymentService(resolver);

        PaymentTypes upiPay = PaymentTypes.UPIPay;
        PaymentTypes razorPayPay = PaymentTypes.RazorPay;
        PaymentTypes stripePay = PaymentTypes.StripePay;

        //Payment Attempt
        try {
            paymentService.processPayment(upiPay);
            paymentService.processPayment(razorPayPay);
            paymentService.processPayment(stripePay);

            //Payment Refund Attempt
            paymentService.refund(razorPayPay);
            paymentService.refund(stripePay);
            paymentService.refund(upiPay);
        }catch (Exception e){
            System.out.println(e.getMessage());
        }

    }
}
