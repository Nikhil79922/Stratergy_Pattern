package StratergyPatterns.service;

import StratergyPatterns.contract.refundAble;

public class StripePayment implements refundAble {

    @Override
    public void pay() {
        System.out.println("Pay By Stripe");
    }

    @Override
    public void refund() {
        System.out.println("Refund By Stripe");
    }
}
