package com.mphocodes.katas.templatemethod.kata

import com.mphocodes.katas.testing.expectEquals

fun templatemethodKataFailingTests() {
    val starter = TemplateMethodKataStarter()
    expectEquals("implemented", starter.solve())
}
