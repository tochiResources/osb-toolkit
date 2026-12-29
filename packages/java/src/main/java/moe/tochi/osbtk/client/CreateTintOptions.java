package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.Color4;
import java.util.List;
import java.util.Map;

/**
 * Request to create the `Tint` Color Correction effect.
 */
public final class CreateTintOptions {
    /**
     * Amount to Tint [range 0..100].
     */
    public final Double amount;
    /**
     * Map Black To.
     */
    public final Color4 black;
    /**
     * Map White To.
     */
    public final Color4 white;

    private CreateTintOptions(Builder builder) {
        this.amount = builder.amount;
        this.black = builder.black;
        this.white = builder.white;
    }

    /**
     * Creates options for `CreateTintOptions` with positional values.
     */
    public CreateTintOptions() {
        this.amount = null;
        this.black = null;
        this.white = null;
    }

    /**
     * Creates options for `CreateTintOptions` with positional values.
     */
    public CreateTintOptions(Color4 black) {
        this.amount = null;
        this.black = black;
        this.white = null;
    }

    /**
     * Creates options for `CreateTintOptions` with positional values.
     */
    public CreateTintOptions(Color4 black, Color4 white) {
        this.amount = null;
        this.black = black;
        this.white = white;
    }

    /**
     * Creates options for `CreateTintOptions` with positional values.
     */
    public CreateTintOptions(Color4 black, Color4 white, Double amount) {
        this.amount = amount;
        this.black = black;
        this.white = white;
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
     * Builder for {@link CreateTintOptions}.
     */
    public static final class Builder {
        private Double amount;
        private Color4 black;
        private Color4 white;

        /**
         * Amount to Tint [range 0..100].
         */
        public Builder amount(Double value) {
            this.amount = value;
            return this;
        }

        /**
         * Map Black To.
         */
        public Builder black(Color4 value) {
            this.black = value;
            return this;
        }

        /**
         * Map White To.
         */
        public Builder white(Color4 value) {
            this.white = value;
            return this;
        }

        /**
         * Builds the options.
         *
         * @return the built options
         */
        public CreateTintOptions build() {
            return new CreateTintOptions(this);
        }
    }
}
