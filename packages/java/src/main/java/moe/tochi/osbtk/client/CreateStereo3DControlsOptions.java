package moe.tochi.osbtk.client;

import java.util.List;
import java.util.Map;

/**
 * Request to create the `Stereo 3D Controls` Expression Controls effect.
 */
public final class CreateStereo3DControlsOptions {
    /**
     * Configuration (0: Stereo Pair (Left & Right), 1: Center & Right, 2: Center & Left).
     */
    public final Long configuration;
    /**
     * Enable Convergence.
     */
    public final Boolean convergence;
    /**
     * Convergence Of (0: Camera Point of Interest, 1: Camera Zoom Plane).
     */
    public final Long convergenceOf;
    /**
     * Stereo Scene Depth [range 0..100].
     */
    public final Double sceneDepth;
    /**
     * Convergence Z Offset [range -100000..100000].
     */
    public final Double zOffset;

    private CreateStereo3DControlsOptions(Builder builder) {
        this.configuration = builder.configuration;
        this.convergence = builder.convergence;
        this.convergenceOf = builder.convergenceOf;
        this.sceneDepth = builder.sceneDepth;
        this.zOffset = builder.zOffset;
    }

    /**
     * Creates options for `CreateStereo3DControlsOptions` with positional values.
     */
    public CreateStereo3DControlsOptions() {
        this.configuration = null;
        this.convergence = null;
        this.convergenceOf = null;
        this.sceneDepth = null;
        this.zOffset = null;
    }

    /**
     * Creates options for `CreateStereo3DControlsOptions` with positional values.
     */
    public CreateStereo3DControlsOptions(Long configuration) {
        this.configuration = configuration;
        this.convergence = null;
        this.convergenceOf = null;
        this.sceneDepth = null;
        this.zOffset = null;
    }

    /**
     * Creates options for `CreateStereo3DControlsOptions` with positional values.
     */
    public CreateStereo3DControlsOptions(Long configuration, Double sceneDepth) {
        this.configuration = configuration;
        this.convergence = null;
        this.convergenceOf = null;
        this.sceneDepth = sceneDepth;
        this.zOffset = null;
    }

    /**
     * Creates options for `CreateStereo3DControlsOptions` with positional values.
     */
    public CreateStereo3DControlsOptions(Long configuration, Double sceneDepth, Boolean convergence) {
        this.configuration = configuration;
        this.convergence = convergence;
        this.convergenceOf = null;
        this.sceneDepth = sceneDepth;
        this.zOffset = null;
    }

    /**
     * Creates options for `CreateStereo3DControlsOptions` with positional values.
     */
    public CreateStereo3DControlsOptions(Long configuration, Double sceneDepth, Boolean convergence, Long convergenceOf) {
        this.configuration = configuration;
        this.convergence = convergence;
        this.convergenceOf = convergenceOf;
        this.sceneDepth = sceneDepth;
        this.zOffset = null;
    }

    /**
     * Creates options for `CreateStereo3DControlsOptions` with positional values.
     */
    public CreateStereo3DControlsOptions(Long configuration, Double sceneDepth, Boolean convergence, Long convergenceOf, Double zOffset) {
        this.configuration = configuration;
        this.convergence = convergence;
        this.convergenceOf = convergenceOf;
        this.sceneDepth = sceneDepth;
        this.zOffset = zOffset;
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
     * Builder for {@link CreateStereo3DControlsOptions}.
     */
    public static final class Builder {
        private Long configuration;
        private Boolean convergence;
        private Long convergenceOf;
        private Double sceneDepth;
        private Double zOffset;

        /**
         * Configuration (0: Stereo Pair (Left & Right), 1: Center & Right, 2: Center & Left).
         */
        public Builder configuration(Long value) {
            this.configuration = value;
            return this;
        }

        /**
         * Enable Convergence.
         */
        public Builder convergence(Boolean value) {
            this.convergence = value;
            return this;
        }

        /**
         * Convergence Of (0: Camera Point of Interest, 1: Camera Zoom Plane).
         */
        public Builder convergenceOf(Long value) {
            this.convergenceOf = value;
            return this;
        }

        /**
         * Stereo Scene Depth [range 0..100].
         */
        public Builder sceneDepth(Double value) {
            this.sceneDepth = value;
            return this;
        }

        /**
         * Convergence Z Offset [range -100000..100000].
         */
        public Builder zOffset(Double value) {
            this.zOffset = value;
            return this;
        }

        /**
         * Builds the options.
         *
         * @return the built options
         */
        public CreateStereo3DControlsOptions build() {
            return new CreateStereo3DControlsOptions(this);
        }
    }
}
