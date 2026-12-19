package StratergyPatterns.service;

import StratergyPatterns.contract.payment;

public class UpiPayment implements payment {
    @Override
    public void pay() {
        System.out.println("Payment By UPI");
    }
}
