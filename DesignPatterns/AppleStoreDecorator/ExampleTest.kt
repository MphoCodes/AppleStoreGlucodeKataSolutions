package com.mphocodes.katas.decorator

import com.mphocodes.katas.testing.expectEquals

fun decoratorTests() {
    val line = GiftWrapDecorator(AppleCareDecorator(ProductLine("iPad", 799.0)))
    expectEquals("iPad + AppleCare + gift wrap", line.description())
    expectEquals(1007.99, line.total())
}
