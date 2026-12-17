package moe.tochi.osbtk.client;

import java.util.List;
import java.util.Map;

/**
 * An `.osu` optimization request.
 */
public final class OptimizeOsuOptions {
    /**
     * The `.osu` beatmap text.
     */
    public final String text;

    private OptimizeOsuOptions(Builder builder) {
        this.text = builder.text;
    }

    /**
     * Creates options for `OptimizeOsuOptions` with positional values.
     */
    public OptimizeOsuOptions(String text) {
        java.util.Objects.requireNonNull(text, "text");
        this.text = text;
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
     * Builder for {@link OptimizeOsuOptions}.
     */
    public static final class Builder {
        private String text;

        /**
         * The `.osu` beatmap text.
         */
        public Builder text(String value) {
            this.text = value;
            return this;
        }

        /**
         * Builds the options.
         *
         * @return the built options
         */
        public OptimizeOsuOptions build() {
            java.util.Objects.requireNonNull(text, "text");
            return new OptimizeOsuOptions(this);
        }
    }
}
