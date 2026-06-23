package com.mphocodes.katas.strategy.solution

enum class StrategySuccess { APPLE_PAY_PAYMENT_SUCCESS, CREDIT_CARD_PAYMENT_SUCCESS, GIFT_CARD_PAYMENT_SUCCESS }
enum class StrategyFailure { FAILURE }
sealed class PaymentResult { data class Success(val value: StrategySuccess) : PaymentResult(); data class Failure(val value: StrategyFailure) : PaymentResult() }
interface PaymentStrategy { fun pay(amount: Double): PaymentResult }
class ApplePayPaymentStrategy(private val appleId: String) : PaymentStrategy { override fun pay(amount: Double) = PaymentResult.Success(StrategySuccess.APPLE_PAY_PAYMENT_SUCCESS) }
class CreditCardPaymentStrategy(private val creditCardNumber: Long) : PaymentStrategy { override fun pay(amount: Double) = PaymentResult.Success(StrategySuccess.CREDIT_CARD_PAYMENT_SUCCESS) }
class GiftCardPaymentStrategy(private val giftCard: String) : PaymentStrategy { override fun pay(amount: Double) = PaymentResult.Success(StrategySuccess.GIFT_CARD_PAYMENT_SUCCESS) }
class Checkout(private val paymentStrategy: PaymentStrategy) { fun processPayment(amount: Double): PaymentResult = paymentStrategy.pay(amount) }
