package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.Node3dChild;
import moe.tochi.osbtk.model.Scene3d;
import java.util.List;
import java.util.Map;

/**
 * A `Scene3d.addChildren` request: append several children to a scene's root list.
 */
public final class Scene3dAddChildrenOptions {
    /**
     * The child nodes, storyboard sprites and storyboard layers/groups to append.
     */
    public final List<Node3dChild> children;
    /**
     * The scene to update.
     */
    public final Scene3d scene;

    private Scene3dAddChildrenOptions(Builder builder) {
        this.children = builder.children;
        this.scene = builder.scene;
    }

    /**
     * Creates options for `Scene3dAddChildrenOptions` with positional values.
     */
    public Scene3dAddChildrenOptions(List<Node3dChild> children, Scene3d scene) {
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
     * Builder for {@link Scene3dAddChildrenOptions}.
     */
    public static final class Builder {
        private List<Node3dChild> children;
        private Scene3d scene;

        /**
         * The child nodes, storyboard sprites and storyboard layers/groups to append.
         */
        public Builder children(List<Node3dChild> value) {
            this.children = value;
            return this;
        }

        /**
         * The scene to update.
         */
        public Builder scene(Scene3d value) {
            this.scene = value;
            return this;
        }

        /**
         * Builds the options.
         *
         * @return the built options
         */
        public Scene3dAddChildrenOptions build() {
            java.util.Objects.requireNonNull(children, "children");
            java.util.Objects.requireNonNull(scene, "scene");
            return new Scene3dAddChildrenOptions(this);
        }
    }
}
