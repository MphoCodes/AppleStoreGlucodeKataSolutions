package com.mphocodes.katas.proxy.article

import com.mphocodes.katas.testing.expectEquals

fun proxyArticleTests() {
    val successAuth = object : AuthenticationService { override fun checkIfSessionIsValid() = ProxyResult.Success(ProxySuccess.AUTHENTICATION_SUCCESS) }
    val failAuth = object : AuthenticationService { override fun checkIfSessionIsValid() = ProxyResult.Failure(ProxyFailure.AUTHENTICATION_FAILURE) }
    expectEquals(ProxyResult.Success(ProxySuccess.BAG_CLEAR_SUCCESS), AuthenticationProxyForBagService(BagService(), successAuth).clear())
    expectEquals(ProxyResult.Failure(ProxyFailure.AUTHENTICATION_FAILURE), AuthenticationProxyForBagService(BagService(), failAuth).clear())
}
