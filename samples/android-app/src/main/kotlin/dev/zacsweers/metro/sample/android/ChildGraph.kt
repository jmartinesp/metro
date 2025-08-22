package dev.zacsweers.metro.sample.android

import dev.zacsweers.metro.AppScope
import dev.zacsweers.metro.ContributesTo
import dev.zacsweers.metro.GraphExtension

// This is a simple example of a child graph that can be used to scope navigation nodes
@GraphExtension(ChildScope::class)
interface ChildGraph {
    @GraphExtension.Factory
    @ContributesTo(AppScope::class)
    interface Factory {
        fun createChildGraph(): ChildGraph
    }
}

