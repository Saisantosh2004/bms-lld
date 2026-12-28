package org.factory;

import org.enums.PaymentType;
import org.strategy.payment.CardPaymentStrategy;
import org.strategy.payment.PaymentStrategy;
import org.strategy.payment.UpiPaymentStrategy;

public class PaymentStrategyFactory {
	public static PaymentStrategy getPaymentStrategy(PaymentType paymentType) {
		return switch (paymentType) {
			case PaymentType.CARD -> new CardPaymentStrategy();
			case PaymentType.UPI -> new UpiPaymentStrategy();
			case CASH -> null;
		};
	}
}
