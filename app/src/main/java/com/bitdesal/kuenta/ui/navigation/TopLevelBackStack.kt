package com.bitdesal.kuenta.ui.navigation

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.compose.runtime.snapshots.SnapshotStateList
import androidx.navigation3.runtime.NavKey

/**
 * Maintains a separate back stack per top-level destination and exposes a
 * flattened [backStack] for [androidx.navigation3.ui.NavDisplay].
 */
class TopLevelBackStack(startKey: NavKey) {

    private var topLevelStacks: LinkedHashMap<NavKey, SnapshotStateList<NavKey>> = linkedMapOf(
        startKey to mutableStateListOf(startKey)
    )

    var topLevelKey by mutableStateOf(startKey)
        private set

    val backStack = mutableStateListOf(startKey)

    private fun updateBackStack() {
        backStack.apply {
            clear()
            addAll(topLevelStacks.flatMap { it.value })
        }
    }

    fun addTopLevel(key: NavKey) {
        if (topLevelStacks[key] == null) {
            topLevelStacks[key] = mutableStateListOf(key)
        } else {
            topLevelStacks.apply {
                remove(key)?.let { put(key, it) }
            }
        }
        topLevelKey = key
        updateBackStack()
    }

    fun add(key: NavKey) {
        topLevelStacks[topLevelKey]?.add(key)
        updateBackStack()
    }

    fun removeLast() {
        val removedKey = topLevelStacks[topLevelKey]?.removeLastOrNull()
        topLevelStacks.remove(removedKey)
        topLevelKey = topLevelStacks.keys.last()
        updateBackStack()
    }

    fun popToRoot() {
        val stack = topLevelStacks[topLevelKey] ?: return
        val root = stack.firstOrNull() ?: return
        stack.clear()
        stack.add(root)
        updateBackStack()
    }

    fun clearAndSwitchTo(key: NavKey) {
        // Drop nested destinations on the current tab before switching.
        val currentStack = topLevelStacks[topLevelKey]
        if (currentStack != null && currentStack.size > 1) {
            val root = currentStack.first()
            currentStack.clear()
            currentStack.add(root)
        }
        addTopLevel(key)
        popToRoot()
    }
}
