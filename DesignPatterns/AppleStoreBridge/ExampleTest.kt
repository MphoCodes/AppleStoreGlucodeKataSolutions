package com.mphocodes.katas.bridge

import com.mphocodes.katas.testing.expectEquals

fun bridgeTests() {
    expectEquals("Guest: Charged 99.0 by card", GuestCheckout(CardProcessor()).pay(99.0))
    expectEquals("Account: Charged 50.0 by wallet", AccountCheckout(WalletProcessor()).pay(50.0))
}
