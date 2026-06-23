package com.mphocodes.katas.chain.solution

data class BagRequest(val productId: String, val isPreorder: Boolean, val isAuthenticated: Boolean)
interface AuthenticationService { fun isSessionValid(): Boolean }
interface InventoryService { fun isProductInStock(productId: String): Boolean }
interface Handler { var nextHandler: Handler?; fun handle(request: BagRequest): Boolean }
class AuthenticationHandler(private val authenticationService: AuthenticationService, override var nextHandler: Handler? = null) : Handler {
    override fun handle(request: BagRequest): Boolean = authenticationService.isSessionValid() && (nextHandler?.handle(request) ?: true)
}
class InventoryCheckHandler(private val inventoryService: InventoryService, override var nextHandler: Handler? = null) : Handler {
    override fun handle(request: BagRequest): Boolean = if (request.isPreorder || inventoryService.isProductInStock(request.productId)) nextHandler?.handle(request) ?: true else false
}
class BagService(private val handler: Handler) { fun addProductToBag(productId: String, isPreorder: Boolean, isAuthenticated: Boolean) = handler.handle(BagRequest(productId, isPreorder, isAuthenticated)) }
