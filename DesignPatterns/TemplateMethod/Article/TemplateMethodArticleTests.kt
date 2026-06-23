package com.mphocodes.katas.templatemethod.article

import com.mphocodes.katas.testing.expectEquals

fun templatemethodArticleTests() {
    expectEquals("Happy birthday", Series10AppleWatchMapper().process().engraving)
    expectEquals(null, HermesSeries10AppleWatchMapper().process().engraving)
}
