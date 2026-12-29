package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.Color4;
import java.util.List;
import java.util.Map;

/**
 * Request to create the `Color Control` Expression Controls effect.
 */
public final class CreateColorControlOptions {
    /**
     * Color.
     */
    public final Color4 color;

    private CreateColorControlOptions(Builder builder) {
        this.color = builder.color;
    }

    /**
     * Creates options for `CreateColorControlOptions` with positional values.
     */
    public CreateColorControlOptions() {
        this.color = null;
    }

    /**
     * Creates options for `CreateColorControlOptions` with positional values.
     */
    public CreateColorControlOptions(Color4 color) {
        this.color = color;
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
     * Builder for {@link CreateColorControlOptions}.
     */
    public static final class Builder {
        private Color4 color;

        /**
         * Color.
         */
        public Builder color(Color4 value) {
            this.color = value;
            return this;
        }

        /**
         * Builds the options.
         *
         * @return the built options
         */
        public CreateColorControlOptions build() {
            return new CreateColorControlOptions(this);
        }
    }
}
