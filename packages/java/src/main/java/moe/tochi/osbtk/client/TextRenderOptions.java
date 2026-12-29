package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.TextStyle;
import java.util.List;
import java.util.Map;

/**
 * A request to render a whole text into one image.
 */
public final class TextRenderOptions {
    /**
     * The output image path (its extension selects the format).
     */
    public final String output;
    /**
     * The style.
     */
    public final TextStyle style;
    /**
     * The text.
     */
    public final String text;

    private TextRenderOptions(Builder builder) {
        this.output = builder.output;
        this.style = builder.style;
        this.text = builder.text;
    }

    /**
     * Creates options for `TextRenderOptions` with positional values.
     */
    public TextRenderOptions(String text, String output) {
        java.util.Objects.requireNonNull(text, "text");
        java.util.Objects.requireNonNull(output, "output");
        this.output = output;
        this.style = null;
        this.text = text;
    }

    /**
     * Creates options for `TextRenderOptions` with positional values.
     */
    public TextRenderOptions(String text, String output, TextStyle style) {
        java.util.Objects.requireNonNull(text, "text");
        java.util.Objects.requireNonNull(output, "output");
        this.output = output;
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
     * Builder for {@link TextRenderOptions}.
     */
    public static final class Builder {
        private String output;
        private TextStyle style;
        private String text;

        /**
         * The output image path (its extension selects the format).
         */
        public Builder output(String value) {
            this.output = value;
            return this;
        }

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
        public TextRenderOptions build() {
            java.util.Objects.requireNonNull(output, "output");
            java.util.Objects.requireNonNull(text, "text");
            return new TextRenderOptions(this);
        }
    }
}
