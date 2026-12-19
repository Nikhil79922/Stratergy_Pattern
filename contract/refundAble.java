package StratergyPatterns.contract;

public interface refundAble extends payment{
    void pay();
    void refund();
}
