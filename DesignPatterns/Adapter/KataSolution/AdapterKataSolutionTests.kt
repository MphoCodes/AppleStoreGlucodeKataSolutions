package com.mphocodes.katas.adapter.solution

import com.mphocodes.katas.testing.expectEquals

fun adapterSolutionTests() {
    expectEquals(2, RecommendationsRepository.recommendations("test@icloud.com", MachineLearningRecommendationEngine()).size)
    expectEquals(3, RecommendationsRepository.recommendations("test@icloud.com", HistoryRecommendationEngine()).size)
}
