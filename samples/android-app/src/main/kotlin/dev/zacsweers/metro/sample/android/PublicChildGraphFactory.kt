package dev.zacsweers.metro.sample.android

import dev.zacsweers.metro.AppScope
import dev.zacsweers.metro.ContributesBinding
import dev.zacsweers.metro.Inject

// A wrapper for `ChildGraph.Factory`, in a real example this would be shared with all other modules
interface PublicChildGraphFactory {
    fun createChildGraph(): ChildGraph
}

// ... while this concrete implementation is only used within the app module, which knows about the
// actual graph
@ContributesBinding(AppScope::class)
@Inject
class DefaultPublicChildGraphFactory(private val innerFactory: ChildGraph.Factory) : PublicChildGraphFactory {
    override fun createChildGraph(): ChildGraph {
        return innerFactory.createChildGraph()
    }
}
