package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.OsbLayer;
import moe.tochi.osbtk.model.Scene2d;
import moe.tochi.osbtk.model.Scene3d;
import java.util.List;
import java.util.Map;

/**
 * A scene object factory request with a target scene.
 */
public final class SceneTargetOptions {
    /**
     * An optional layer.
     */
    public final OsbLayer layer;
    /**
     * An optional object name.
     */
    public final String name;
    /**
     * The target scene.
     */
    public final Scene2d scene;
    /**
     * The target 3D scene.
     */
    public final Scene3d scene3d;

    private SceneTargetOptions(Builder builder) {
        this.layer = builder.layer;
        this.name = builder.name;
        this.scene = builder.scene;
        this.scene3d = builder.scene3d;
    }

    /**
     * Creates options for `SceneTargetOptions` with positional values.
     */
    public SceneTargetOptions() {
        this.layer = null;
        this.name = null;
        this.scene = null;
        this.scene3d = null;
    }

    /**
     * Creates options for `SceneTargetOptions` with positional values.
     */
    public SceneTargetOptions(OsbLayer layer) {
        this.layer = layer;
        this.name = null;
        this.scene = null;
        this.scene3d = null;
    }

    /**
     * Creates options for `SceneTargetOptions` with positional values.
     */
    public SceneTargetOptions(OsbLayer layer, String name) {
        this.layer = layer;
        this.name = name;
        this.scene = null;
        this.scene3d = null;
    }

    /**
     * Creates options for `SceneTargetOptions` with positional values.
     */
    public SceneTargetOptions(OsbLayer layer, String name, Scene2d scene) {
        this.layer = layer;
        this.name = name;
        this.scene = scene;
        this.scene3d = null;
    }

    /**
     * Creates options for `SceneTargetOptions` with positional values.
     */
    public SceneTargetOptions(OsbLayer layer, String name, Scene2d scene, Scene3d scene3d) {
        this.layer = layer;
        this.name = name;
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
     * Builder for {@link SceneTargetOptions}.
     */
    public static final class Builder {
        private OsbLayer layer;
        private String name;
        private Scene2d scene;
        private Scene3d scene3d;

        /**
         * An optional layer.
         */
        public Builder layer(OsbLayer value) {
            this.layer = value;
            return this;
        }

        /**
         * An optional object name.
         */
        public Builder name(String value) {
            this.name = value;
            return this;
        }

        /**
         * The target scene.
         */
        public Builder scene(Scene2d value) {
            this.scene = value;
            return this;
        }

        /**
         * The target 3D scene.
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
        public SceneTargetOptions build() {
            return new SceneTargetOptions(this);
        }
    }
}
