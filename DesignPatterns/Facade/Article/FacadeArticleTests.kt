package com.mphocodes.katas.facade.article

import com.mphocodes.katas.testing.expectEquals

fun facadeArticleTests() {
    expectEquals(listOf("Reserved ipad", "Charged 999.0", "Shipment created for ipad"), CheckoutFacade(InventoryService(), PaymentService(), FulfilmentService()).checkout("ipad", 999.0))
}
