package com.mphocodes.katas.observer.solution

import com.mphocodes.katas.testing.expectEquals

fun observerSolutionTests() {
    val notifier = WebSocketBagNotifier(); val list = BagListViewModel(notifier); val icon = BagIconViewModel(notifier)
    notifier.addProduct(Product("iPad Pro", 999.99))
    expectEquals(1, list.products.size)
    expectEquals(1, icon.badgeCount)
}
