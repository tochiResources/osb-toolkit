package moe.tochi.osbtk.client;

import java.util.List;
import java.util.Map;

/**
 * Request to create the `Venetian Blinds` Transition effect.
 */
public final class CreateVenetianBlindsOptions {
    /**
     * Transition Completion [range 0..100].
     */
    public final Double completion;
    /**
     * Direction.
     */
    public final Double direction;
    /**
     * Feather [range 0..32000].
     */
    public final Double feather;
    /**
     * Width [range 1..32000].
     */
    public final Double width;

    private CreateVenetianBlindsOptions(Builder builder) {
        this.completion = builder.completion;
        this.direction = builder.direction;
        this.feather = builder.feather;
        this.width = builder.width;
    }

    /**
     * Creates options for `CreateVenetianBlindsOptions` with positional values.
     */
    public CreateVenetianBlindsOptions() {
        this.completion = null;
        this.direction = null;
        this.feather = null;
        this.width = null;
    }

    /**
     * Creates options for `CreateVenetianBlindsOptions` with positional values.
     */
    public CreateVenetianBlindsOptions(Double completion) {
        this.completion = completion;
        this.direction = null;
        this.feather = null;
        this.width = null;
    }

    /**
     * Creates options for `CreateVenetianBlindsOptions` with positional values.
     */
    public CreateVenetianBlindsOptions(Double completion, Double direction) {
        this.completion = completion;
        this.direction = direction;
        this.feather = null;
        this.width = null;
    }

    /**
     * Creates options for `CreateVenetianBlindsOptions` with positional values.
     */
    public CreateVenetianBlindsOptions(Double completion, Double direction, Double width) {
        this.completion = completion;
        this.direction = direction;
        this.feather = null;
        this.width = width;
    }

    /**
     * Creates options for `CreateVenetianBlindsOptions` with positional values.
     */
    public CreateVenetianBlindsOptions(Double completion, Double direction, Double width, Double feather) {
        this.completion = completion;
        this.direction = direction;
        this.feather = feather;
        this.width = width;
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
     * Builder for {@link CreateVenetianBlindsOptions}.
     */
    public static final class Builder {
        private Double completion;
        private Double direction;
        private Double feather;
        private Double width;

        /**
         * Transition Completion [range 0..100].
         */
        public Builder completion(Double value) {
            this.completion = value;
            return this;
        }

        /**
         * Direction.
         */
        public Builder direction(Double value) {
            this.direction = value;
            return this;
        }

        /**
         * Feather [range 0..32000].
         */
        public Builder feather(Double value) {
            this.feather = value;
            return this;
        }

        /**
         * Width [range 1..32000].
         */
        public Builder width(Double value) {
            this.width = value;
            return this;
        }

        /**
         * Builds the options.
         *
         * @return the built options
         */
        public CreateVenetianBlindsOptions build() {
            return new CreateVenetianBlindsOptions(this);
        }
    }
}
