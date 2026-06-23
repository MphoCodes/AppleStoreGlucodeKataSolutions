package com.mphocodes.katas.factorymethod.solution

import com.mphocodes.katas.testing.expectEquals

fun factorymethodSolutionTests() {
    expectEquals(0.0, ShippingMethodFactory.create(ShippingType.IN_STORE).shippingCost(5.0))
    expectEquals(25.0, ShippingMethodFactory.create(ShippingType.EXPRESS).shippingCost(5.0))
}
