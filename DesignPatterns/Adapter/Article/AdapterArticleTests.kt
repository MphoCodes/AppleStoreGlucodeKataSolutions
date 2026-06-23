package com.mphocodes.katas.adapter.article

import com.mphocodes.katas.testing.expectEquals

fun adapterArticleTests() {
    expectEquals(2, RecommendationsRepository.recommendations("test@icloud.com", MachineLearningRecommendationEngine()).size)
    expectEquals(3, RecommendationsRepository.recommendations("test@icloud.com", HistoryRecommendationEngine()).size)
}
