package moe.tochi.osbtk.client;

import java.util.List;
import java.util.Map;

/**
 * Request to create the `Puppet` Distort effect.
 */
public final class CreatePuppetOptions {
    /**
     * Mesh Rotation Refinement [range 0..100].
     */
    public final Double refinement;

    private CreatePuppetOptions(Builder builder) {
        this.refinement = builder.refinement;
    }

    /**
     * Creates options for `CreatePuppetOptions` with positional values.
     */
    public CreatePuppetOptions() {
        this.refinement = null;
    }

    /**
     * Creates options for `CreatePuppetOptions` with positional values.
     */
    public CreatePuppetOptions(Double refinement) {
        this.refinement = refinement;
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
     * Builder for {@link CreatePuppetOptions}.
     */
    public static final class Builder {
        private Double refinement;

        /**
         * Mesh Rotation Refinement [range 0..100].
         */
        public Builder refinement(Double value) {
            this.refinement = value;
            return this;
        }

        /**
         * Builds the options.
         *
         * @return the built options
         */
        public CreatePuppetOptions build() {
            return new CreatePuppetOptions(this);
        }
    }
}
