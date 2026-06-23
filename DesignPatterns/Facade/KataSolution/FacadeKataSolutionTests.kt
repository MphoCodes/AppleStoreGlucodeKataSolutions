package com.mphocodes.katas.facade.solution

import com.mphocodes.katas.testing.expectEquals

fun facadeSolutionTests() {
    expectEquals(listOf("Reserved ipad", "Charged 999.0", "Shipment created for ipad"), CheckoutFacade(InventoryService(), PaymentService(), FulfilmentService()).checkout("ipad", 999.0))
}
