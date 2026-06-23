package com.mphocodes.katas.state

import com.mphocodes.katas.testing.expectEquals

fun stateTests() {
    val order = Order(); expectEquals("Draft", order.status()); order.advance(); expectEquals("Paid", order.status()); order.advance(); expectEquals("Shipped", order.status())
}
