package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.SceneKind;
import java.util.List;

/**
 * A `Generator.createScene` request: the scene dimension.
 */
public final class SceneCreateOptions {
    /**
     * The dimension of the empty scene.
     */
    public final SceneKind kind;

    private SceneCreateOptions(Builder builder) {
        this.kind = builder.kind;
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
     * Builder for {@link SceneCreateOptions}.
     */
    public static final class Builder {
        private SceneKind kind;

        /**
         * The dimension of the empty scene.
         */
        public Builder kind(SceneKind value) {
            this.kind = value;
            return this;
        }

        /**
         * Builds the options.
         *
         * @return the built options
         */
        public SceneCreateOptions build() {
            java.util.Objects.requireNonNull(kind, "kind");
            return new SceneCreateOptions(this);
        }
    }
}
