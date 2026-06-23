package com.mphocodes.katas.proxy.solution

import com.mphocodes.katas.testing.expectEquals

fun proxySolutionTests() {
    val successAuth = object : AuthenticationService { override fun checkIfSessionIsValid() = ProxyResult.Success(ProxySuccess.AUTHENTICATION_SUCCESS) }
    val failAuth = object : AuthenticationService { override fun checkIfSessionIsValid() = ProxyResult.Failure(ProxyFailure.AUTHENTICATION_FAILURE) }
    expectEquals(ProxyResult.Success(ProxySuccess.BAG_CLEAR_SUCCESS), AuthenticationProxyForBagService(BagService(), successAuth).clear())
    expectEquals(ProxyResult.Failure(ProxyFailure.AUTHENTICATION_FAILURE), AuthenticationProxyForBagService(BagService(), failAuth).clear())
}
