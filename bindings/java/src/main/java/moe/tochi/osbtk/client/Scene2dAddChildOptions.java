package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.Node2dInput;
import moe.tochi.osbtk.model.Scene2dInput;
import java.util.List;

/**
 * A `Scene2d.addChild` request: append a node to a scene's root.
 */
public final class Scene2dAddChildOptions {
    /**
     * The node to append.
     */
    public final Node2dInput child;
    /**
     * The scene to update.
     */
    public final Scene2dInput scene;

    private Scene2dAddChildOptions(Builder builder) {
        this.child = builder.child;
        this.scene = builder.scene;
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
        private Node2dInput child;
        private Scene2dInput scene;

        /**
         * The node to append.
         */
        public Builder child(Node2dInput value) {
            this.child = value;
            return this;
        }

        /**
         * The scene to update.
         */
        public Builder scene(Scene2dInput value) {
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
