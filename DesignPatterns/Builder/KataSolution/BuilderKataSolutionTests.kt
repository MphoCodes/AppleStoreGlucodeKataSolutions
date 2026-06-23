package com.mphocodes.katas.builder.solution

import com.mphocodes.katas.testing.expectEquals

fun builderSolutionTests() {
    val config = MacConfigurationBuilder("MacBook Pro").memory(24).storage(512).withAppleCare().addAccessory("USB-C Adapter").build()
    expectEquals(MacConfiguration("MacBook Pro", 24, 512, true, listOf("USB-C Adapter")), config)
}
