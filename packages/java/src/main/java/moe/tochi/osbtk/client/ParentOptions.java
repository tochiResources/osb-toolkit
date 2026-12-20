package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.Scene2d;
import moe.tochi.osbtk.model.Scene3d;
import java.util.List;
import java.util.Map;

/**
 * A request for the current object's parent in a tree.
 */
public final class ParentOptions {
    /**
     * The root scene, when resolving a scene child parent.
     */
    public final Scene2d scene;
    /**
     * The root 3D scene, when resolving a scene child parent.
     */
    public final Scene3d scene3d;

    private ParentOptions(Builder builder) {
        this.scene = builder.scene;
        this.scene3d = builder.scene3d;
    }

    /**
     * Creates options for `ParentOptions` with positional values.
     */
    public ParentOptions() {
        this.scene = null;
        this.scene3d = null;
    }

    /**
     * Creates options for `ParentOptions` with positional values.
     */
    public ParentOptions(Scene2d scene) {
        this.scene = scene;
        this.scene3d = null;
    }

    /**
     * Creates options for `ParentOptions` with positional values.
     */
    public ParentOptions(Scene2d scene, Scene3d scene3d) {
        this.scene = scene;
        this.scene3d = scene3d;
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
     * Builder for {@link ParentOptions}.
     */
    public static final class Builder {
        private Scene2d scene;
        private Scene3d scene3d;

        /**
         * The root scene, when resolving a scene child parent.
         */
        public Builder scene(Scene2d value) {
            this.scene = value;
            return this;
        }

        /**
         * The root 3D scene, when resolving a scene child parent.
         */
        public Builder scene3d(Scene3d value) {
            this.scene3d = value;
            return this;
        }

        /**
         * Builds the options.
         *
         * @return the built options
         */
        public ParentOptions build() {
            return new ParentOptions(this);
        }
    }
}
