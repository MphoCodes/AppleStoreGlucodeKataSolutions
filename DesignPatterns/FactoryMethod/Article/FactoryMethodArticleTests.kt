package com.mphocodes.katas.factorymethod.article

import com.mphocodes.katas.testing.expectEquals

fun factorymethodArticleTests() {
    expectEquals(0.0, ShippingMethodFactory.create(ShippingType.IN_STORE).shippingCost(5.0))
    expectEquals(25.0, ShippingMethodFactory.create(ShippingType.EXPRESS).shippingCost(5.0))
}
