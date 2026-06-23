package com.mphocodes.katas.facade

import com.mphocodes.katas.testing.expectEquals

fun facadeTests() {
    expectEquals(listOf("Reserved ipad", "Charged 999.0", "Shipment created for ipad"), CheckoutFacade(InventoryService(), PaymentService(), FulfilmentService()).checkout("ipad", 999.0))
}
