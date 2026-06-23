package com.mphocodes.katas.prototype.article

import com.mphocodes.katas.testing.expectEquals

fun prototypeArticleTests() {
    val edu = duplicateForEducationStore(ProductListing("MAC", "MacBook", listOf("New"), true))
    expectEquals("EDU-MAC", edu.sku)
    expectEquals(listOf("New", "Education pricing"), edu.badges)
}
