package com.mphocodes.katas.decorator.solution

import com.mphocodes.katas.testing.expectEquals

fun decoratorSolutionTests() {
    val line = GiftWrapDecorator(AppleCareDecorator(ProductLine("iPad", 799.0)))
    expectEquals("iPad + AppleCare + gift wrap", line.description())
    expectEquals(1007.99, line.total())
}
