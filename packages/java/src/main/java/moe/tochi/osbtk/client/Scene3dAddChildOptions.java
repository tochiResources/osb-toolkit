package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.Node3d;
import moe.tochi.osbtk.model.Node3dChild;
import moe.tochi.osbtk.model.Scene3d;
import moe.tochi.osbtk.model.StoryboardLayer;
import moe.tochi.osbtk.model.StoryboardSprite;
import java.util.List;
import java.util.Map;

/**
 * A `Scene3d.addChild` request: append a child node, sprite or group to a
 * scene's root list.
 */
public final class Scene3dAddChildOptions {
    /**
     * The child node, storyboard sprite or storyboard layer/group to append.
     */
    public final Node3dChild child;
    /**
     * The scene to update.
     */
    public final Scene3d scene;

    private Scene3dAddChildOptions(Builder builder) {
        this.child = builder.child;
        this.scene = builder.scene;
    }

    /**
     * Creates options for `Scene3dAddChildOptions` with positional values.
     */
    public Scene3dAddChildOptions(Node3dChild child, Scene3d scene) {
        java.util.Objects.requireNonNull(child, "child");
        java.util.Objects.requireNonNull(scene, "scene");
        this.child = child;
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
     * Builder for {@link Scene3dAddChildOptions}.
     */
    public static final class Builder {
        private Node3dChild child;
        private Scene3d scene;

        /**
         * The child node, storyboard sprite or storyboard layer/group to append.
         */
        public Builder child(Node3dChild value) {
            this.child = value;
            return this;
        }

        /**
         * The child node, storyboard sprite or storyboard layer/group to append.
         */
        public Builder child(StoryboardSprite value) {
            this.child = new Node3dChild(value);
            return this;
        }

        /**
         * The child node, storyboard sprite or storyboard layer/group to append.
         */
        public Builder child(StoryboardLayer value) {
            this.child = new Node3dChild(value);
            return this;
        }

        /**
         * The child node, storyboard sprite or storyboard layer/group to append.
         */
        public Builder child(Node3d value) {
            this.child = new Node3dChild(value);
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
        public Scene3dAddChildOptions build() {
            java.util.Objects.requireNonNull(child, "child");
            java.util.Objects.requireNonNull(scene, "scene");
            return new Scene3dAddChildOptions(this);
        }
    }
}
