package com.learn.navigationdemo.navigation.scenes

import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation3.runtime.NavEntry
import androidx.navigation3.scene.Scene
import androidx.navigation3.scene.SceneStrategy
import androidx.navigation3.scene.SceneStrategyScope

class MasterDetailScene<T : Any>(
    override val key: Any,
    override val entries: List<NavEntry<T>>,
    override val previousEntries: List<NavEntry<T>>
) : Scene<T> {

    override val content: @Composable () -> Unit = {

        Row(
            modifier = Modifier.fillMaxSize()
        ) {
            entries.getOrNull(0)?.let {
                androidx.compose.foundation.layout.Box(
                    modifier = Modifier.weight(1f)
                ) {
                    it.Content()
                }
            }

            entries.getOrNull(1)?.let {

                androidx.compose.foundation.layout.Box(
                    modifier = Modifier.weight(2f)
                ) {
                    it.Content()
                }
            }
        }
    }
}

class MyMasterDetailSceneStrategy<T : Any> : SceneStrategy<T> {

    override fun SceneStrategyScope<T>.calculateScene(
        entries: List<NavEntry<T>>
    ): Scene<T>? {

        if (entries.isEmpty()) return null

        val visibleEntries =
            entries.takeLast(2)

        return MasterDetailScene(

            key = visibleEntries.joinToString {
                it.contentKey.toString()
            },

            entries = visibleEntries,

            previousEntries = entries.dropLast(2)

        )
    }
}