package com.mphocodes.katas.abstractfactory.solution

import com.mphocodes.katas.testing.expectEquals

fun abstractfactorySolutionTests() {
    expectEquals(listOf("Phone card: iPhone 16", "Buy iPhone"), buildStoreScreen(PhoneStoreUiFactory(), "iPhone 16"))
    expectEquals(listOf("Watch card: Series 10", "Buy Apple Watch"), buildStoreScreen(WatchStoreUiFactory(), "Series 10"))
}
