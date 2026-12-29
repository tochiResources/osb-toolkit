package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.Node2d;
import moe.tochi.osbtk.model.Node2dChild;
import moe.tochi.osbtk.model.Scene2d;
import moe.tochi.osbtk.model.StoryboardLayer;
import moe.tochi.osbtk.model.StoryboardSprite;
import java.util.List;
import java.util.Map;

/**
 * A `Scene2d.addChild` request: append a child node, sprite or group to a
 * scene's root.
 */
public final class Scene2dAddChildOptions {
    /**
     * The child node, storyboard sprite or storyboard layer/group to append.
     */
    public final Node2dChild child;
    /**
     * The scene to update.
     */
    public final Scene2d scene;

    private Scene2dAddChildOptions(Builder builder) {
        this.child = builder.child;
        this.scene = builder.scene;
    }

    /**
     * Creates options for `Scene2dAddChildOptions` with positional values.
     */
    public Scene2dAddChildOptions(Scene2d scene, Node2dChild child) {
        java.util.Objects.requireNonNull(scene, "scene");
        java.util.Objects.requireNonNull(child, "child");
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
     * Builder for {@link Scene2dAddChildOptions}.
     */
    public static final class Builder {
        private Node2dChild child;
        private Scene2d scene;

        /**
         * The child node, storyboard sprite or storyboard layer/group to append.
         */
        public Builder child(Node2dChild value) {
            this.child = value;
            return this;
        }

        /**
         * The child node, storyboard sprite or storyboard layer/group to append.
         */
        public Builder child(StoryboardSprite value) {
            this.child = new Node2dChild(value);
            return this;
        }

        /**
         * The child node, storyboard sprite or storyboard layer/group to append.
         */
        public Builder child(StoryboardLayer value) {
            this.child = new Node2dChild(value);
            return this;
        }

        /**
         * The child node, storyboard sprite or storyboard layer/group to append.
         */
        public Builder child(Node2d value) {
            this.child = new Node2dChild(value);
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
        public Scene2dAddChildOptions build() {
            java.util.Objects.requireNonNull(child, "child");
            java.util.Objects.requireNonNull(scene, "scene");
            return new Scene2dAddChildOptions(this);
        }
    }
}
