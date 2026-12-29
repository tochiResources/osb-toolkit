package moe.tochi.osbtk.client;

import java.util.List;
import java.util.Map;

/**
 * Request to create the `Find Edges` Stylize effect.
 */
public final class CreateFindEdgesOptions {
    /**
     * Blend With Original [range 0..100].
     */
    public final Double blend;
    /**
     * Invert.
     */
    public final Boolean invert;

    private CreateFindEdgesOptions(Builder builder) {
        this.blend = builder.blend;
        this.invert = builder.invert;
    }

    /**
     * Creates options for `CreateFindEdgesOptions` with positional values.
     */
    public CreateFindEdgesOptions() {
        this.blend = null;
        this.invert = null;
    }

    /**
     * Creates options for `CreateFindEdgesOptions` with positional values.
     */
    public CreateFindEdgesOptions(Boolean invert) {
        this.blend = null;
        this.invert = invert;
    }

    /**
     * Creates options for `CreateFindEdgesOptions` with positional values.
     */
    public CreateFindEdgesOptions(Boolean invert, Double blend) {
        this.blend = blend;
        this.invert = invert;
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
     * Builder for {@link CreateFindEdgesOptions}.
     */
    public static final class Builder {
        private Double blend;
        private Boolean invert;

        /**
         * Blend With Original [range 0..100].
         */
        public Builder blend(Double value) {
            this.blend = value;
            return this;
        }

        /**
         * Invert.
         */
        public Builder invert(Boolean value) {
            this.invert = value;
            return this;
        }

        /**
         * Builds the options.
         *
         * @return the built options
         */
        public CreateFindEdgesOptions build() {
            return new CreateFindEdgesOptions(this);
        }
    }
}
