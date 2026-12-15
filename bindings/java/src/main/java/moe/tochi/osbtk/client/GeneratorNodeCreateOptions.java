package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.OsbLayer;
import moe.tochi.osbtk.model.SceneKind;
import java.util.List;

/**
 * Create a 2D or 3D scene node value of the requested dimension.
 */
public final class GeneratorNodeCreateOptions {
    /**
     * The scene dimension.
     */
    public final SceneKind dimension;
    /**
     * The osu! layer.
     */
    public final OsbLayer layer;
    /**
     * A label for debugging.
     */
    public final String name;

    private GeneratorNodeCreateOptions(Builder builder) {
        this.dimension = builder.dimension;
        this.layer = builder.layer;
        this.name = builder.name;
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
     * Builder for {@link GeneratorNodeCreateOptions}.
     */
    public static final class Builder {
        private SceneKind dimension;
        private OsbLayer layer;
        private String name;

        /**
         * The scene dimension.
         */
        public Builder dimension(SceneKind value) {
            this.dimension = value;
            return this;
        }

        /**
         * The osu! layer.
         */
        public Builder layer(OsbLayer value) {
            this.layer = value;
            return this;
        }

        /**
         * A label for debugging.
         */
        public Builder name(String value) {
            this.name = value;
            return this;
        }

        /**
         * Builds the options.
         *
         * @return the built options
         */
        public GeneratorNodeCreateOptions build() {
            java.util.Objects.requireNonNull(dimension, "dimension");
            return new GeneratorNodeCreateOptions(this);
        }
    }
}
