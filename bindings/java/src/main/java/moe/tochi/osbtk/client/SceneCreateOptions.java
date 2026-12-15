package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.SceneKind;
import java.util.List;

/**
 * A `Generator.createScene` request: the scene dimension and optional metadata.
 */
public final class SceneCreateOptions {
    /**
     * An optional scene selection index.
     */
    public final Long index;
    /**
     * The dimension of the empty scene.
     */
    public final SceneKind kind;
    /**
     * An optional scene name for generator lookups.
     */
    public final String name;

    private SceneCreateOptions(Builder builder) {
        this.index = builder.index;
        this.kind = builder.kind;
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
     * Builder for {@link SceneCreateOptions}.
     */
    public static final class Builder {
        private Long index;
        private SceneKind kind;
        private String name;

        /**
         * An optional scene selection index.
         */
        public Builder index(Long value) {
            this.index = value;
            return this;
        }

        /**
         * The dimension of the empty scene.
         */
        public Builder kind(SceneKind value) {
            this.kind = value;
            return this;
        }

        /**
         * An optional scene name for generator lookups.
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
        public SceneCreateOptions build() {
            java.util.Objects.requireNonNull(kind, "kind");
            return new SceneCreateOptions(this);
        }
    }
}
