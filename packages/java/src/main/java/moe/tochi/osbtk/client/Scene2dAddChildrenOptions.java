package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.Node2dChild;
import moe.tochi.osbtk.model.Scene2d;
import java.util.List;
import java.util.Map;

/**
 * A `Scene2d.addChildren` request: append several children to a scene's root.
 */
public final class Scene2dAddChildrenOptions {
    /**
     * The child nodes, storyboard sprites and storyboard layers/groups to append.
     */
    public final List<Node2dChild> children;
    /**
     * The scene to update.
     */
    public final Scene2d scene;

    private Scene2dAddChildrenOptions(Builder builder) {
        this.children = builder.children;
        this.scene = builder.scene;
    }

    /**
     * Creates options for `Scene2dAddChildrenOptions` with positional values.
     */
    public Scene2dAddChildrenOptions(List<Node2dChild> children, Scene2d scene) {
        java.util.Objects.requireNonNull(children, "children");
        java.util.Objects.requireNonNull(scene, "scene");
        this.children = children;
        this.scene = scene;
    }

    /**
     * Creates a new builder for these options.
     *
     * @return a new builder
     */
    public static Builder builder() {
        return new Builder();
    }

    /**
     * Builder for {@link Scene2dAddChildrenOptions}.
     */
    public static final class Builder {
        private List<Node2dChild> children;
        private Scene2d scene;

        /**
         * The child nodes, storyboard sprites and storyboard layers/groups to append.
         */
        public Builder children(List<Node2dChild> value) {
            this.children = value;
            return this;
        }

        /**
         * The scene to update.
         */
        public Builder scene(Scene2d value) {
            this.scene = value;
            return this;
        }

        /**
         * Builds the options.
         *
         * @return the built options
         */
        public Scene2dAddChildrenOptions build() {
            java.util.Objects.requireNonNull(children, "children");
            java.util.Objects.requireNonNull(scene, "scene");
            return new Scene2dAddChildrenOptions(this);
        }
    }
}
