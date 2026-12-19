package StratergyPatterns.service;

import StratergyPatterns.contract.refundAble;

public class RazorpayPayment implements refundAble {
    @Override
    public void pay() {
        System.out.println("Paid By Razorpay");
    }

    @Override
    public void refund() {
        System.out.println("Refund By Razorpay");
    }
}
