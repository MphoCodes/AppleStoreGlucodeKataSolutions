package com.mphocodes.katas.other

interface PromotionBanner { fun message(): String }
object NoPromotionBanner : PromotionBanner { override fun message() = "" }
class TradeInPromotionBanner : PromotionBanner { override fun message() = "Trade in and save" }
