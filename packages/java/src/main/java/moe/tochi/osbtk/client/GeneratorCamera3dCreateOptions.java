package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.Camera3dKind;
import moe.tochi.osbtk.model.OcclusionOptions;
import java.util.List;
import java.util.Map;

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
    /**
     * Occlusion culling / hidden-surface removal options.
     */
    public final OcclusionOptions occlusion;

    private GeneratorCamera3dCreateOptions(Builder builder) {
        this.index = builder.index;
        this.kind = builder.kind;
        this.name = builder.name;
        this.occlusion = builder.occlusion;
    }

    /**
     * Creates options for `GeneratorCamera3dCreateOptions` with positional values.
     */
    public GeneratorCamera3dCreateOptions() {
        this.index = null;
        this.kind = null;
        this.name = null;
        this.occlusion = null;
    }

    /**
     * Creates options for `GeneratorCamera3dCreateOptions` with positional values.
     */
    public GeneratorCamera3dCreateOptions(Long index) {
        this.index = index;
        this.kind = null;
        this.name = null;
        this.occlusion = null;
    }

    /**
     * Creates options for `GeneratorCamera3dCreateOptions` with positional values.
     */
    public GeneratorCamera3dCreateOptions(Long index, Camera3dKind kind) {
        this.index = index;
        this.kind = kind;
        this.name = null;
        this.occlusion = null;
    }

    /**
     * Creates options for `GeneratorCamera3dCreateOptions` with positional values.
     */
    public GeneratorCamera3dCreateOptions(Long index, Camera3dKind kind, String name) {
        this.index = index;
        this.kind = kind;
        this.name = name;
        this.occlusion = null;
    }

    /**
     * Creates options for `GeneratorCamera3dCreateOptions` with positional values.
     */
    public GeneratorCamera3dCreateOptions(Long index, Camera3dKind kind, String name, OcclusionOptions occlusion) {
        this.index = index;
        this.kind = kind;
        this.name = name;
        this.occlusion = occlusion;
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
        private OcclusionOptions occlusion;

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
         * Occlusion culling / hidden-surface removal options.
         */
        public Builder occlusion(OcclusionOptions value) {
            this.occlusion = value;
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
