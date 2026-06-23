package com.mphocodes.katas.command

class CarouselViewModel(private val imagePaths: List<String>) {
    var currentIndex = 0
        private set
    fun navigateToNextItem() { currentIndex = (currentIndex + 1) % imagePaths.size }
    fun navigateToPreviousItem() { currentIndex = (currentIndex - 1 + imagePaths.size) % imagePaths.size }
    fun navigateToItem(index: Int) { if (index in imagePaths.indices) currentIndex = index }
}
fun interface CarouselCommand { fun execute() }
class NavigateToNextItemCommand(private val receiver: CarouselViewModel) : CarouselCommand { override fun execute() = receiver.navigateToNextItem() }
class NavigateToPreviousItemCommand(private val receiver: CarouselViewModel) : CarouselCommand { override fun execute() = receiver.navigateToPreviousItem() }
class NavigateToItemCommand(private val receiver: CarouselViewModel, private val index: Int) : CarouselCommand { override fun execute() = receiver.navigateToItem(index) }
class TapInvoker(private val receiver: CarouselViewModel) { fun next() = NavigateToNextItemCommand(receiver).execute(); fun previous() = NavigateToPreviousItemCommand(receiver).execute(); fun select(index: Int) = NavigateToItemCommand(receiver, index).execute() }
