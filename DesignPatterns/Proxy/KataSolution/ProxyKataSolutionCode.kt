package com.mphocodes.katas.proxy.solution

enum class ProxySuccess { BAG_CLEAR_SUCCESS, AUTHENTICATION_SUCCESS }
enum class ProxyFailure { BAG_CLEAR_FAILURE, AUTHENTICATION_FAILURE }
sealed class ProxyResult { data class Success(val value: ProxySuccess) : ProxyResult(); data class Failure(val value: ProxyFailure) : ProxyResult() }
interface BaseBagService { fun clear(): ProxyResult }
class BagService : BaseBagService { override fun clear(): ProxyResult = ProxyResult.Success(ProxySuccess.BAG_CLEAR_SUCCESS) }
interface AuthenticationService { fun checkIfSessionIsValid(): ProxyResult }
class AuthenticationProxyForBagService(private val bagService: BaseBagService, private val authenticationService: AuthenticationService) : BaseBagService {
    override fun clear(): ProxyResult = when (val result = authenticationService.checkIfSessionIsValid()) { is ProxyResult.Success -> bagService.clear(); is ProxyResult.Failure -> result }
}
