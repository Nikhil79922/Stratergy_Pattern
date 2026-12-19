package StratergyPatterns.Resolver;

import StratergyPatterns.contract.PaymentTypes;
import StratergyPatterns.contract.payment;
import StratergyPatterns.contract.refundAble;

public class PaymentService {
    public final PaymentStratergiesResolver resolver;

    public PaymentService(PaymentStratergiesResolver resolver){
        this.resolver = resolver;
    }
    public void processPayment(PaymentTypes paymentType){
        payment payService = resolver.getPaymentInstance(paymentType);
        payService.pay();
    }

    public void refund(PaymentTypes paymentType){
        refundAble payService = resolver.getPaymentWithRefundInstance(paymentType);
        payService.refund();
    }
}
