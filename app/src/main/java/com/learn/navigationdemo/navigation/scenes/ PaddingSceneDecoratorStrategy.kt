package com.learn.navigationdemo.navigation.scenes

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation3.scene.Scene
import androidx.navigation3.scene.SceneDecoratorStrategy
import androidx.navigation3.scene.SceneDecoratorStrategyScope

class PaddingSceneDecoratorStrategy<T : Any> :
    SceneDecoratorStrategy<T> {

    override fun SceneDecoratorStrategyScope<T>.decorateScene(
        scene: Scene<T>
    ): Scene<T> {

        return PaddingScene(scene)
    }
}

class PaddingScene<T : Any>(
    private val scene: Scene<T>
) : Scene<T> {

    override val key = scene::class to scene.key

    override val entries = scene.entries

    override val previousEntries = scene.previousEntries

    override val metadata = scene.metadata

    override val content: @Composable () -> Unit = {

        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(24.dp)
        ) {

            scene.content()

        }
    }
}