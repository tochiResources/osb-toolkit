package moe.tochi.osbtk.client;

import java.util.List;
import java.util.Map;

/**
 * Request to create the `Paint` Paint effect.
 */
public final class CreatePaintOptions {
    /**
     * Paint on Transparent.
     */
    public final Boolean onTransparent;

    private CreatePaintOptions(Builder builder) {
        this.onTransparent = builder.onTransparent;
    }

    /**
     * Creates options for `CreatePaintOptions` with positional values.
     */
    public CreatePaintOptions() {
        this.onTransparent = null;
    }

    /**
     * Creates options for `CreatePaintOptions` with positional values.
     */
    public CreatePaintOptions(Boolean onTransparent) {
        this.onTransparent = onTransparent;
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
     * Builder for {@link CreatePaintOptions}.
     */
    public static final class Builder {
        private Boolean onTransparent;

        /**
         * Paint on Transparent.
         */
        public Builder onTransparent(Boolean value) {
            this.onTransparent = value;
            return this;
        }

        /**
         * Builds the options.
         *
         * @return the built options
         */
        public CreatePaintOptions build() {
            return new CreatePaintOptions(this);
        }
    }
}
