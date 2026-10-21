package com.danish.navigation

import androidx.compose.runtime.mutableStateListOf
import androidx.navigation3.runtime.NavKey

class Navigator(navKey: NavKey) {
    val backStack = mutableStateListOf(navKey)

    fun navigateTo(key: NavKey) {
        backStack.add(key)
    }

    fun navigateBack(key: NavKey?) {
        if (backStack.size <= 1) return

        if (key == null) {
            backStack.removeAt(backStack.lastIndex)
        } else {
            val index = backStack.indexOfLast { it == key }
            if (index >= 0) {
                while (backStack.lastIndex > index) {
                    backStack.removeAt(backStack.lastIndex)
                }
            }
        }
    }

    fun navigateAndPopStack(key: NavKey) {
        backStack.clear()
        backStack.add(key)
    }
}