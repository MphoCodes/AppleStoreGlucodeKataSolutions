package com.mphocodes.katas.mediator

import com.mphocodes.katas.testing.expectEquals

fun mediatorTests() {
    val config = ProductConfigurationViewModel(); val summary = ProductSummaryViewModel(); val delivery = DeliveryEstimatorViewModel()
    config.mediator = MacBookProductMediator(summary, delivery)
    config.userSelected(ProductConfiguration("M4 Pro", 24, 512, 2599.99, 3))
    expectEquals(2599.99, summary.total)
    expectEquals("3-day delivery", delivery.deliveryEstimate)
}
