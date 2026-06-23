package com.mphocodes.katas.decorator.article

import com.mphocodes.katas.testing.expectEquals

fun decoratorArticleTests() {
    val line = GiftWrapDecorator(AppleCareDecorator(ProductLine("iPad", 799.0)))
    expectEquals("iPad + AppleCare + gift wrap", line.description())
    expectEquals(1007.99, line.total())
}
