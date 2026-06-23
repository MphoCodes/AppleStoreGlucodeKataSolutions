package com.mphocodes.katas.adapter

import com.mphocodes.katas.testing.expectEquals

fun adapterTests() {
    expectEquals(2, RecommendationsRepository.recommendations("test@icloud.com", MachineLearningRecommendationEngine()).size)
    expectEquals(3, RecommendationsRepository.recommendations("test@icloud.com", HistoryRecommendationEngine()).size)
}
