package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.Camera3dKind;
import java.util.List;

/**
 * Create a 3D camera value for a generator runtime.
 */
public final class GeneratorCamera3dCreateOptions {
    /**
     * An optional camera selection index.
     */
    public final Long index;
    /**
     * The 3D projection kind (default perspective).
     */
    public final Camera3dKind kind;
    /**
     * An optional camera name for generator lookups.
     */
    public final String name;

    private GeneratorCamera3dCreateOptions(Builder builder) {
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
     * Builder for {@link GeneratorCamera3dCreateOptions}.
     */
    public static final class Builder {
        private Long index;
        private Camera3dKind kind;
        private String name;

        /**
         * An optional camera selection index.
         */
        public Builder index(Long value) {
            this.index = value;
            return this;
        }

        /**
         * The 3D projection kind (default perspective).
         */
        public Builder kind(Camera3dKind value) {
            this.kind = value;
            return this;
        }

        /**
         * An optional camera name for generator lookups.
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
        public GeneratorCamera3dCreateOptions build() {
            return new GeneratorCamera3dCreateOptions(this);
        }
    }
}
