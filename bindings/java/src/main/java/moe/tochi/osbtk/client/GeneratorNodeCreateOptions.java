package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.OsbLayer;
import moe.tochi.osbtk.model.SceneKind;
import java.util.List;

/**
 * A `Generator.createNode` request.
 */
public final class GeneratorNodeCreateOptions {
    /**
     * The scene dimension.
     */
    public final SceneKind dimension;
    /**
     * The `layer` value.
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

    public static Builder builder() {
        return new Builder();
    }

    public static final class Builder {
        private SceneKind dimension;
        private OsbLayer layer;
        private String name;

        public Builder dimension(SceneKind value) {
            this.dimension = value;
            return this;
        }

        public Builder layer(OsbLayer value) {
            this.layer = value;
            return this;
        }

        public Builder name(String value) {
            this.name = value;
            return this;
        }

        public GeneratorNodeCreateOptions build() {
            java.util.Objects.requireNonNull(dimension, "dimension");
            return new GeneratorNodeCreateOptions(this);
        }
    }
}
