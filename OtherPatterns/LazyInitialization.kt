package com.mphocodes.katas.other

class ProductImageCache {
    val cache: MutableMap<String, ByteArray> by lazy { mutableMapOf() }
}
