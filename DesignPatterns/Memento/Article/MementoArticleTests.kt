package com.mphocodes.katas.memento.article

import com.mphocodes.katas.testing.expectEquals

fun mementoArticleTests() {
    val cart = Cart(); cart.add("iphone"); val saved = cart.save(); cart.add("case"); cart.restore(saved)
    expectEquals(listOf("iphone"), cart.currentItems())
}
