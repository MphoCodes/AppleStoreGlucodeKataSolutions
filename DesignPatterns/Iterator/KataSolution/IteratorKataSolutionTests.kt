package com.mphocodes.katas.iterator.solution

import com.mphocodes.katas.testing.expectEquals

fun iteratorSolutionTests() {
    val catalog = ProductCatalog(listOf(StoreProduct("1", "iPhone"), StoreProduct("2", "MacBook Pro")))
    expectEquals(listOf("iPhone", "MacBook Pro"), catalog.map { it.name })
    expectEquals(listOf("MacBook Pro"), catalog.premiumProducts().map { it.name }.toList())
}
