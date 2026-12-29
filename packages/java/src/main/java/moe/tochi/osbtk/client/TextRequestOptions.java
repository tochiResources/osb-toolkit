package moe.tochi.osbtk.client;

import java.util.List;
import java.util.Map;

/**
 * A request carrying a block of text (an effect script, `.osu` or `.osb`).
 */
public final class TextRequestOptions {
    /**
     * The text payload.
     */
    public final String text;

    private TextRequestOptions(Builder builder) {
        this.text = builder.text;
    }

    /**
     * Creates options for `TextRequestOptions` with positional values.
     */
    public TextRequestOptions(String text) {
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
     * Builder for {@link TextRequestOptions}.
     */
    public static final class Builder {
        private String text;

        /**
         * The text payload.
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
        public TextRequestOptions build() {
            java.util.Objects.requireNonNull(text, "text");
            return new TextRequestOptions(this);
        }
    }
}
