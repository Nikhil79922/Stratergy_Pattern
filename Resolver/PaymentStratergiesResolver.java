package StratergyPatterns.Resolver;

import StratergyPatterns.contract.PaymentTypes;
import StratergyPatterns.contract.payment;
import StratergyPatterns.contract.refundAble;

import java.util.EnumMap;
import java.util.HashMap;
import java.util.Map;

public class PaymentStratergiesResolver {

    private final HashMap<PaymentTypes, payment> strategies = new HashMap<>();

    public void register(PaymentTypes type, payment strategy) {
        if (type == null || strategy == null) {
            throw new IllegalArgumentException(
                    "Payment type and strategy cannot be null"
            );
        }

        strategies.put(type, strategy);
    }

    public payment getPaymentInstance(PaymentTypes type) {
        payment strategy = strategies.get(type);

        if (strategy == null) {
            throw new IllegalArgumentException(
                    "Unsupported payment type: " + type
            );
        }

        return strategy;
    }

    public refundAble getPaymentWithRefundInstance(PaymentTypes type) {
        payment strategy = getPaymentInstance(type);

        if (strategy instanceof refundAble refundable) {
            return refundable;
        }

        throw new UnsupportedOperationException(
                "Refund not supported for: " + type
        );
    }
}