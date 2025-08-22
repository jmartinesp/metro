package dev.zacsweers.metro.sample.android

import dev.zacsweers.metro.AppScope
import dev.zacsweers.metro.Assisted
import dev.zacsweers.metro.AssistedFactory
import dev.zacsweers.metro.BindingContainer
import dev.zacsweers.metro.Binds
import dev.zacsweers.metro.ContributesTo
import dev.zacsweers.metro.Inject
import dev.zacsweers.metro.IntoMap
import dev.zacsweers.metro.MapKey
import dev.zacsweers.metro.Multibinds
import kotlin.reflect.KClass

// This should represent a navigation node in the real use case
interface Node

// This node is in AppScope, and can instantiate a ChildScope
@Inject
class NodeA(
    @Assisted text: String,
    val childGraphFactory: PublicChildGraphFactory,
) : Node {
    @AssistedFactory
    interface Factory : NodeFactory<NodeA> {
        override fun create(text: String): NodeA
    }
}

// This node goes into the ChildScope
@Inject
class NodeB(
    @Assisted text: String,
) : Node {
    @AssistedFactory
    interface Factory : NodeFactory<NodeB> {
        override fun create(text: String): NodeB
    }
}

// Factory interface for creating nodes, parameterized by the type of Node - in our real code this
// is used with a helper function to avoid having to inject every node factory everywhere
interface NodeFactory <T:Node> {
    fun create(text: String): T
}

@Retention(AnnotationRetention.RUNTIME)
@Target(AnnotationTarget.FUNCTION, AnnotationTarget.CLASS)
@MapKey
annotation class NodeKey(val value: KClass<out Node>)

// NodeA is added to the multibindings in the AppScope
@BindingContainer
@ContributesTo(AppScope::class)
interface AppNodeModule {
    @Binds
    @IntoMap
    @NodeKey(NodeA::class)
    fun nodeAFactory(factory: NodeA.Factory): NodeFactory<*>
}

// NodeB is added to the multibindings in the ChildScope
@BindingContainer
@ContributesTo(ChildScope::class)
interface ChildNodeModule {
    @Binds
    @IntoMap
    @NodeKey(NodeB::class)
    fun nodeAFactory(factory: NodeB.Factory): NodeFactory<*>
}

// And this is implemented by the `AppGraph` to provide the multibindings for all nodes
interface NodeBindings {
    @Multibinds
    fun nodeFactories(): Map<KClass<out Node>, NodeFactory<*>>
}