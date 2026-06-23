package com.mphocodes.katas.prototype.solution

import com.mphocodes.katas.testing.expectEquals

fun prototypeSolutionTests() {
    val edu = duplicateForEducationStore(ProductListing("MAC", "MacBook", listOf("New"), true))
    expectEquals("EDU-MAC", edu.sku)
    expectEquals(listOf("New", "Education pricing"), edu.badges)
}
