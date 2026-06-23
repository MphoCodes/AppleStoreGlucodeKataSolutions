package com.mphocodes.katas.visitor.solution

import com.mphocodes.katas.testing.expectEquals

fun visitorSolutionTests() {
    val mac = MacBookProProduct("mac-1", 1000.0); val vision = VisionProProduct("vision-1", 10000.0)
    expectEquals(250.0, mac.accept(EducationDiscountVisitor()))
    expectEquals(5000.0, vision.accept(EmployeeDiscountVisitor()))
    expectEquals("Product with ID mac-1 costs 1000.0", mac.accept(DescriptionVisitor()))
}
