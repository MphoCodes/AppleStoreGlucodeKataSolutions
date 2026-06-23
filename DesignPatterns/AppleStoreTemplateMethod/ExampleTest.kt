package com.mphocodes.katas.templatemethod

import com.mphocodes.katas.testing.expectEquals

fun templateMethodTests() {
    expectEquals("Happy birthday", Series10AppleWatchMapper().process().engraving)
    expectEquals(null, HermesSeries10AppleWatchMapper().process().engraving)
}
