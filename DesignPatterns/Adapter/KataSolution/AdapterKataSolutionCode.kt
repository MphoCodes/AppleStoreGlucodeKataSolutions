package com.mphocodes.katas.adapter.solution

data class Product(val id: String, val name: String)
interface RecommendationEngineAdapter { fun recommendationsForUser(userId: String): List<Product> }
object RecommendationsRepository { fun recommendations(userId: String, engine: RecommendationEngineAdapter) = engine.recommendationsForUser(userId) }
class MachineLearningRecommendationEngine : RecommendationEngineAdapter {
    private data class MachineLearningProduct(val machineLearningId: String, val machineLearningName: String)
    private val products = listOf(MachineLearningProduct("1234", "Apple Watch Ultra"), MachineLearningProduct("4321", "Vision Pro"))
    override fun recommendationsForUser(userId: String): List<Product> = products.map { Product(it.machineLearningId, it.machineLearningName) }
}
class HistoryRecommendationEngine : RecommendationEngineAdapter {
    private data class HistoryProduct(val historyId: String, val historyName: String, val extraField: Boolean)
    private val products = listOf(HistoryProduct("1234", "Apple Watch Ultra", true), HistoryProduct("4321", "Vision Pro", false), HistoryProduct("2314", "iPhone Pro", true))
    override fun recommendationsForUser(userId: String): List<Product> = products.map { Product(it.historyId, it.historyName) }
}
