package com.mphocodes.katas.templatemethod.solution

import com.mphocodes.katas.testing.expectEquals

fun templatemethodSolutionTests() {
    expectEquals("Happy birthday", Series10AppleWatchMapper().process().engraving)
    expectEquals(null, HermesSeries10AppleWatchMapper().process().engraving)
}
