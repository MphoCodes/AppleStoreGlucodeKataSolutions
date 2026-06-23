package com.mphocodes.katas

import com.mphocodes.katas.abstractfactory.abstractFactoryTests
import com.mphocodes.katas.adapter.adapterTests
import com.mphocodes.katas.bridge.bridgeTests
import com.mphocodes.katas.builder.builderTests
import com.mphocodes.katas.chain.chainTests
import com.mphocodes.katas.command.commandTests
import com.mphocodes.katas.composite.compositeTests
import com.mphocodes.katas.decorator.decoratorTests
import com.mphocodes.katas.facade.facadeTests
import com.mphocodes.katas.factorymethod.factoryMethodTests
import com.mphocodes.katas.iterator.iteratorTests
import com.mphocodes.katas.mediator.mediatorTests
import com.mphocodes.katas.memento.mementoTests
import com.mphocodes.katas.observer.observerTests
import com.mphocodes.katas.prototype.prototypeTests
import com.mphocodes.katas.proxy.proxyTests
import com.mphocodes.katas.singleton.singletonTests
import com.mphocodes.katas.state.stateTests
import com.mphocodes.katas.strategy.strategyTests
import com.mphocodes.katas.templatemethod.templateMethodTests
import com.mphocodes.katas.visitor.visitorTests

fun main() {
    val tests: List<Pair<String, () -> Unit>> = listOf(
        "Abstract Factory" to ::abstractFactoryTests,
        "Adapter" to ::adapterTests,
        "Bridge" to ::bridgeTests,
        "Builder" to ::builderTests,
        "Chain of Responsibility" to ::chainTests,
        "Command" to ::commandTests,
        "Composite" to ::compositeTests,
        "Decorator" to ::decoratorTests,
        "Facade" to ::facadeTests,
        "Factory Method" to ::factoryMethodTests,
        "Iterator" to ::iteratorTests,
        "Mediator" to ::mediatorTests,
        "Memento" to ::mementoTests,
        "Observer" to ::observerTests,
        "Prototype" to ::prototypeTests,
        "Proxy" to ::proxyTests,
        "Singleton" to ::singletonTests,
        "State" to ::stateTests,
        "Strategy" to ::strategyTests,
        "Template Method" to ::templateMethodTests,
        "Visitor" to ::visitorTests,
    )

    var passed = 0
    tests.forEach { (name, test) ->
        test()
        println("PASS: $name")
        passed += 1
    }
    println("$passed/${tests.size} kata checks passed")
}
