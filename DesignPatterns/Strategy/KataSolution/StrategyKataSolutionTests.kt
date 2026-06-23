package com.mphocodes.katas.strategy.solution

import com.mphocodes.katas.testing.expectEquals

fun strategySolutionTests() {
    expectEquals(PaymentResult.Success(StrategySuccess.APPLE_PAY_PAYMENT_SUCCESS), Checkout(ApplePayPaymentStrategy("test@icloud.com")).processPayment(999.0))
    expectEquals(PaymentResult.Success(StrategySuccess.CREDIT_CARD_PAYMENT_SUCCESS), Checkout(CreditCardPaymentStrategy(123456789L)).processPayment(999.0))
    expectEquals(PaymentResult.Success(StrategySuccess.GIFT_CARD_PAYMENT_SUCCESS), Checkout(GiftCardPaymentStrategy("0123456789")).processPayment(999.0))
}
