package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.TextStyle;
import java.util.List;
import java.util.Map;

/**
 * A request to measure a text without rendering it.
 */
public final class TextMeasureOptions {
    /**
     * The style.
     */
    public final TextStyle style;
    /**
     * The text.
     */
    public final String text;

    private TextMeasureOptions(Builder builder) {
        this.style = builder.style;
        this.text = builder.text;
    }

    /**
     * Creates options for `TextMeasureOptions` with positional values.
     */
    public TextMeasureOptions(String text) {
        java.util.Objects.requireNonNull(text, "text");
        this.style = null;
        this.text = text;
    }

    /**
     * Creates options for `TextMeasureOptions` with positional values.
     */
    public TextMeasureOptions(String text, TextStyle style) {
        java.util.Objects.requireNonNull(text, "text");
        this.style = style;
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
     * Builder for {@link TextMeasureOptions}.
     */
    public static final class Builder {
        private TextStyle style;
        private String text;

        /**
         * The style.
         */
        public Builder style(TextStyle value) {
            this.style = value;
            return this;
        }

        /**
         * The text.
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
        public TextMeasureOptions build() {
            java.util.Objects.requireNonNull(text, "text");
            return new TextMeasureOptions(this);
        }
    }
}
