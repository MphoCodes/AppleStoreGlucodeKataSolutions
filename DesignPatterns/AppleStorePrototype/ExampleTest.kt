package com.mphocodes.katas.prototype

import com.mphocodes.katas.testing.expectEquals

fun prototypeTests() {
    val edu = duplicateForEducationStore(ProductListing("MAC", "MacBook", listOf("New"), true))
    expectEquals("EDU-MAC", edu.sku)
    expectEquals(listOf("New", "Education pricing"), edu.badges)
}
