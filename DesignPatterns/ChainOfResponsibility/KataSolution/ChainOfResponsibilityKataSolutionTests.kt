package com.mphocodes.katas.chain.solution

import com.mphocodes.katas.testing.expectFalse
import com.mphocodes.katas.testing.expectTrue

fun chainSolutionTests() {
    val auth = object : AuthenticationService { override fun isSessionValid() = true }
    val inventory = object : InventoryService { override fun isProductInStock(productId: String) = true }
    val service = BagService(AuthenticationHandler(auth, InventoryCheckHandler(inventory)))
    expectTrue(service.addProductToBag("ipad", isPreorder = false, isAuthenticated = true))
    val noInventory = object : InventoryService { override fun isProductInStock(productId: String) = false }
    val blocked = BagService(AuthenticationHandler(auth, InventoryCheckHandler(noInventory)))
    expectFalse(blocked.addProductToBag("ipad", isPreorder = false, isAuthenticated = true))
}
