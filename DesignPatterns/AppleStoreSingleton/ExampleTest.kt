package com.mphocodes.katas.singleton

import com.mphocodes.katas.testing.expectEquals

fun singletonTests() {
    StoreAnalytics.clear(); StoreAnalytics.track("product_viewed")
    expectEquals(listOf("product_viewed"), StoreAnalytics.recentEvents())
}
