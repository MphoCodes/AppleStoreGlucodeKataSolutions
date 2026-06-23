package com.mphocodes.katas.command

import com.mphocodes.katas.testing.expectEquals

fun commandTests() {
    val viewModel = CarouselViewModel(listOf("front", "side", "back"))
    val invoker = TapInvoker(viewModel)
    invoker.next(); expectEquals(1, viewModel.currentIndex)
    invoker.previous(); expectEquals(0, viewModel.currentIndex)
    invoker.select(2); expectEquals(2, viewModel.currentIndex)
}
